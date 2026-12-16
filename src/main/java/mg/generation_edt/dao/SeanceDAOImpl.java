package mg.generation_edt.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import mg.generation_edt.model.Seance;
import mg.generation_edt.model.JourSemaine;
import mg.generation_edt.util.DBConnection;

public class SeanceDAOImpl implements ISeanceDAO {

    @Override
    public List<Seance> findByProf(String idProf) throws SQLException {

        List<Seance> seances = new ArrayList<>();

        String sql = """
            SELECT
                se.id_seance,
                cr.jour,
                cr.heure_debut,
                cr.heure_fin,
                CONCAT(c.nom, ' ', c.niveau) AS classe,
                m.nom AS matiere,
                sa.nom AS salle,
                se.statut_prof
            FROM SEANCE se
            JOIN CRENEAU cr ON cr.id_creneau = se.id_creneau
            JOIN CLASSE c ON c.id_classe = se.id_classe
            JOIN MATIERE m ON m.id_matiere = se.id_matiere
            JOIN SALLE sa ON sa.id_salle = se.id_salle
            WHERE se.id_prof = ?
            ORDER BY
             FIELD(cr.jour, 'LUNDI', 'MARDI', 'MERCREDI','JEUDI', 'VENDREDI'), cr.heure_debut
            """;

        try (Connection connexion = DBConnection.getConnection();
             PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setString(1, idProf);

            try (ResultSet resultat = statement.executeQuery()) {

                while (resultat.next()) {

                    Seance seance = new Seance();

                    seance.setIdSeance(resultat.getInt("id_seance"));

                    seance.setJour(
                        JourSemaine.valueOf(resultat.getString("jour"))
                    );

                    seance.setHeureDebut(
                        resultat.getTime("heure_debut").toLocalTime()
                    );

                    seance.setHeureFin(
                        resultat.getTime("heure_fin").toLocalTime()
                    );

                    seance.setClasse(resultat.getString("classe"));
                    seance.setMatiere(resultat.getString("matiere"));
                    seance.setSalle(resultat.getString("salle"));
                    seance.setStatutProf(resultat.getString("statut_prof"));

                    seances.add(seance);
                }
            }
        }

        return seances;
    }

    @Override
    public boolean updateStatutProf(
            int idSeance, String idProf, String statut
    ) throws SQLException {

        if (!"ACCEPTEE".equals(statut) && !"REFUSEE".equals(statut)) {
            throw new IllegalArgumentException(
                "Statut professeur invalide."
            );
        }

        String sql = """
            UPDATE SEANCE
            SET statut_prof = ?
            WHERE id_seance = ?
              AND id_prof = ?
              AND statut_prof = 'A_PROPOSER'
            """;

        try (Connection connexion = DBConnection.getConnection();
             PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setString(1, statut);
            statement.setInt(2, idSeance);
            statement.setString(3, idProf);

            return statement.executeUpdate() == 1;
        }
    }

    /**
     * Refuse une séance et crée automatiquement une séance de remplacement.
     *
     * Toutes les opérations sont réalisées dans une seule transaction.
     */
    @Override
    public boolean refuserEtCreerRemplacement(
            int idSeance, String idProf
    ) throws SQLException {

        try (Connection connexion = DBConnection.getConnection()) {

            boolean ancienAutoCommit = connexion.getAutoCommit();

            connexion.setAutoCommit(false);

            try {

                int idEdt;
                int idClasse;
                int idMatiere;
                int ancienIdCreneau;
                /*
                 * 1. Verrouiller et vérifier la séance initiale.
                 */
                String sqlAncienneSeance = """
                    SELECT
                        id_edt,
                        id_classe,
                        id_matiere,
                        id_creneau,
                        statut_prof
                    FROM SEANCE
                    WHERE id_seance = ?
                      AND id_prof = ?
                    FOR UPDATE
                    """;

                try (PreparedStatement statement =
                        connexion.prepareStatement(sqlAncienneSeance)) {

                    statement.setInt(1, idSeance);
                    statement.setString(2, idProf);

                    try (ResultSet resultat = statement.executeQuery()) {

                        if (!resultat.next()) {
                            connexion.rollback();
                            return false;
                        }

                        if (!"A_PROPOSER".equals(
                                resultat.getString("statut_prof"))) {

                            connexion.rollback();
                            return false;
                        }

                        idEdt = resultat.getInt("id_edt");
                        idClasse = resultat.getInt("id_classe");
                        idMatiere = resultat.getInt("id_matiere");
                        ancienIdCreneau = resultat.getInt("id_creneau");
                    }
                }

                /*
                 * 2. Refuser l'ancienne séance.
                 *
                 * Le changement reste provisoire jusqu'au COMMIT.
                 */
                String sqlRefus = """
                    UPDATE SEANCE
                    SET statut_prof = 'REFUSEE'
                    WHERE id_seance = ?
                      AND id_prof = ?
                      AND statut_prof = 'A_PROPOSER'
                    """;

                try (PreparedStatement statement =
                        connexion.prepareStatement(sqlRefus)) {

                    statement.setInt(1, idSeance);
                    statement.setString(2, idProf);

                    if (statement.executeUpdate() != 1) {
                        connexion.rollback();
                        return false;
                    }
                }

                /*
                 * 3. Rechercher un créneau et une salle disponibles.
                 *
                 * Les séances refusées ne bloquent pas les ressources.
                 * Les séances proposées et acceptées sont prises en compte.
                 */
                String sqlRecherche = """
                    SELECT
                        cr.id_creneau,
                        sa.id_salle
                    FROM CRENEAU cr
                    JOIN CLASSE_MATIERE cm
                      ON cm.id_classe = ?
                     AND cm.id_matiere = ?
                    CROSS JOIN SALLE sa
                    WHERE sa.statut = 'DISPONIBLE'
                    AND cr.id_creneau <> ?

                      AND TIMESTAMPDIFF(
                            MINUTE,
                            cr.heure_debut,
                            cr.heure_fin
                          ) = cm.duree_seance_minutes

                      /* Vérifier la disponibilité de la classe */
                      AND NOT EXISTS (
                          SELECT 1
                          FROM SEANCE s
                          JOIN CRENEAU cr2
                            ON cr2.id_creneau = s.id_creneau
                          WHERE s.id_edt = ?
                            AND s.id_classe = ?
                            AND s.statut_prof IN (
                                'A_PROPOSER', 'ACCEPTEE'
                            )
                            AND cr2.jour = cr.jour
                            AND cr.heure_debut < cr2.heure_fin
                            AND cr.heure_fin > cr2.heure_debut
                      )

                      /* Vérifier la disponibilité globale du professeur */
                      AND NOT EXISTS (
                          SELECT 1
                          FROM SEANCE s
                          JOIN CRENEAU cr2
                            ON cr2.id_creneau = s.id_creneau
                          WHERE s.id_prof = ?
                            AND s.statut_prof IN (
                                'A_PROPOSER', 'ACCEPTEE'
                            )
                            AND cr2.jour = cr.jour
                            AND cr.heure_debut < cr2.heure_fin
                            AND cr.heure_fin > cr2.heure_debut
                      )

                      /* Vérifier la disponibilité globale de la salle */
                      AND NOT EXISTS (
                          SELECT 1
                          FROM SEANCE s
                          JOIN CRENEAU cr2
                            ON cr2.id_creneau = s.id_creneau
                          WHERE s.id_salle = sa.id_salle
                            AND s.statut_prof IN (
                                'A_PROPOSER', 'ACCEPTEE'
                            )
                            AND cr2.jour = cr.jour
                            AND cr.heure_debut < cr2.heure_fin
                            AND cr.heure_fin > cr2.heure_debut
                      )

                    ORDER BY
                        FIELD(
                            cr.jour,
                            'LUNDI', 'MARDI', 'MERCREDI',
                            'JEUDI', 'VENDREDI'
                        ),
                        cr.heure_debut,
                        sa.id_salle

                    LIMIT 1
                    FOR UPDATE
                    """;

                int idNouveauCreneau;
                int idNouvelleSalle;

                try (PreparedStatement statement =
                        connexion.prepareStatement(sqlRecherche)) {

                    statement.setInt(1, idClasse);
                    statement.setInt(2, idMatiere);
                    statement.setInt(3, ancienIdCreneau);
                    statement.setInt(4, idEdt);
                    statement.setInt(5, idClasse);
                    statement.setString(6, idProf);

                    try (ResultSet resultat = statement.executeQuery()) {

                        if (!resultat.next()) {

                            // Aucun remplacement disponible.
                            connexion.rollback();
                            return false;
                        }

                        idNouveauCreneau =
                                resultat.getInt("id_creneau");

                        idNouvelleSalle =
                                resultat.getInt("id_salle");
                    }
                }

                /*
                 * 4. Créer la nouvelle séance.
                 */
                String sqlInsertion = """
                    INSERT INTO SEANCE (
                        id_edt,
                        id_classe,
                        id_matiere,
                        id_prof,
                        id_salle,
                        id_creneau,
                        statut_prof
                    )
                    VALUES (?, ?, ?, ?, ?, ?, 'A_PROPOSER')
                    """;

                int idNouvelleSeance;

                try (PreparedStatement statement =
                        connexion.prepareStatement(
                            sqlInsertion,
                            PreparedStatement.RETURN_GENERATED_KEYS
                        )) {

                    statement.setInt(1, idEdt);
                    statement.setInt(2, idClasse);
                    statement.setInt(3, idMatiere);
                    statement.setString(4, idProf);
                    statement.setInt(5, idNouvelleSalle);
                    statement.setInt(6, idNouveauCreneau);

                    statement.executeUpdate();

                    try (ResultSet resultat =
                            statement.getGeneratedKeys()) {

                        if (!resultat.next()) {
                            throw new SQLException(
                                "Impossible de récupérer l'identifiant "
                                + "de la séance de remplacement."
                            );
                        }

                        idNouvelleSeance = resultat.getInt(1);
                    }
                }

                /*
                 * 5. Enregistrer l'historique du remplacement.
                 */
                String sqlHistorique = """
                    INSERT INTO HISTORIQUE_REMPLACEMENT (
                        id_seance_refusee,
                        id_seance_remplacement
                    )
                    VALUES (?, ?)
                    """;

                try (PreparedStatement statement =
                        connexion.prepareStatement(sqlHistorique)) {

                    statement.setInt(1, idSeance);
                    statement.setInt(2, idNouvelleSeance);

                    statement.executeUpdate();
                }

                /*
                 * 6. Valider toutes les opérations.
                 */
                connexion.commit();

                return true;

            } catch (SQLException | RuntimeException e) {

                connexion.rollback();
                throw e;

            } finally {

                connexion.setAutoCommit(ancienAutoCommit);
            }
        }
    }
}
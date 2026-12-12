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
                FIELD(cr.jour, 'LUNDI', 'MARDI', 'MERCREDI',
                      'JEUDI', 'VENDREDI'),
                cr.heure_debut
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
    public boolean updateStatutProf(int idSeance, String idProf, String statut)
            throws SQLException {

        // Vérifier que le statut demandé est autorisé
        if (!"ACCEPTEE".equals(statut) && !"REFUSEE".equals(statut)) {
            throw new IllegalArgumentException("Statut professeur invalide.");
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
    
}
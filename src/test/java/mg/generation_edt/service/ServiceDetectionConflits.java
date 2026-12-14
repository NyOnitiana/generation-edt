package mg.generation_edt.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import mg.generation_edt.model.ConflitHoraire;
import mg.generation_edt.model.JourSemaine;
import mg.generation_edt.model.Seance;
import mg.generation_edt.model.TypeSemestre;
import mg.generation_edt.util.TestDBConnection;


public class ServiceDetectionConflits {

        // Ce détecteur ne garde pas d'état, on peut le réutiliser.
        private final DetectionDeCheveauchementHoraire detection =
                new DetectionDeCheveauchementHoraire();

        // On garde les derniers résultats.
        // volatile pour que les autres threads voient le changement.
        private volatile Map<String, Map<String, Map<JourSemaine,
                List<ConflitHoraire>>>> resultats = Map.of();

        // Cette méthode relit la base, relance la détection et remplace les résultats.
        public Map<String, Map<String, Map<JourSemaine, List<ConflitHoraire>>>>
                relancer() throws SQLException {

                // La connexion se ferme toute seule à la fin du try.
                try (Connection connexion = TestDBConnection.getConnection()) {

                        // On met la connexion en lecture seule pour ne pas modifier la base.
                        connexion.setReadOnly(true);

                        // On charge les séances depuis la base.
                        Map<String, List<Seance>> seancesParSemestre =
                                chargerSeancesParSemestre(connexion);

                        // On remplace les anciens résultats par les nouveaux.
                        resultats = detection.detecter(seancesParSemestre);

                        return resultats;
                }
        }

        // Cette méthode renvoie les derniers résultats.
        public Map<String, Map<String, Map<JourSemaine, List<ConflitHoraire>>>>
        
        getResultats() {
                return resultats;
        }

        // Cette méthode charge toutes les séances et les range par semestre.
        // S'il y a plusieurs années, on met l'année dans la clé pour ne pas les mélanger.
        private Map<String, List<Seance>> chargerSeancesParSemestre(
                Connection connexion) throws SQLException {

                // On regarde combien d'années scolaires il y a.
                Set<String> annees = new LinkedHashSet<>();

                String sqlAnnees =
                        "SELECT DISTINCT annee_scolaire FROM EMPLOI_DU_TEMPS";

                try (PreparedStatement statement =
                                connexion.prepareStatement(sqlAnnees);
                        ResultSet resultat = statement.executeQuery()) {

                        while (resultat.next()) {
                        annees.add(resultat.getString("annee_scolaire"));
                        }
                }

                // S'il n'y a qu'une année, on garde une clé simple "pair" / "impair".
                boolean inclureAnnee = annees.size() > 1;

                String sql = """
                        SELECT se.id_seance,
                                c.niveau AS classe,
                                cr.jour,
                                cr.heure_debut,
                                cr.heure_fin,
                                sem.nom AS semestre,
                                edt.annee_scolaire
                        FROM SEANCE se
                        JOIN CRENEAU cr ON cr.id_creneau = se.id_creneau
                        JOIN EMPLOI_DU_TEMPS edt ON edt.id_edt = se.id_edt
                        JOIN CLASSE c ON c.id_classe = se.id_classe
                        JOIN SEMESTRE sem ON sem.id_semestre = edt.id_semestre
                        ORDER BY sem.nom, edt.annee_scolaire, c.niveau,
                                        cr.jour, cr.heure_debut
                        """;

                Map<String, List<Seance>> seancesParSemestre = new LinkedHashMap<>();

                try (PreparedStatement statement =
                                connexion.prepareStatement(sql);
                        ResultSet resultat = statement.executeQuery()) {

                        while (resultat.next()) {

                        // Le semestre est stocké avec TypeSemestre, donc on
                        // convertit le texte en enum.
                        TypeSemestre typeSemestre = TypeSemestre.valueOf(
                                resultat.getString("semestre").toUpperCase()
                        );

                        // Construction de la clé pour le rangement
                        String semestre = typeSemestre.name().toLowerCase();
                        String annee = resultat.getString("annee_scolaire");
                        String cle = inclureAnnee
                                ? semestre + "|" + annee
                                : semestre;

                        // On crée une séance avec les informations de la ligne.
                        Seance seance = new Seance();
                        seance.setIdSeance(resultat.getInt("id_seance"));
                        seance.setClasse(resultat.getString("classe"));
                        seance.setJour(
                                JourSemaine.valueOf(resultat.getString("jour"))
                        );
                        seance.setHeureDebut(
                                resultat.getTime("heure_debut").toLocalTime()
                        );
                        seance.setHeureFin(
                                resultat.getTime("heure_fin").toLocalTime()
                        );

                        // On ajoute la séance dans la liste du bon semestre.
                        seancesParSemestre
                                .computeIfAbsent(cle, k -> new ArrayList<>())
                                .add(seance);
                        }
                }

                return seancesParSemestre;
        }
}

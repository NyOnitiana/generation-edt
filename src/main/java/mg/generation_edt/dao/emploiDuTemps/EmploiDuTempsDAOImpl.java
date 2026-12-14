package mg.generation_edt.dao.emploiDuTemps;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import mg.generation_edt.model.EmploiDuTemps;
import mg.generation_edt.model.JourSemaine;
import mg.generation_edt.model.Seance;
import mg.generation_edt.util.DBConnection;

public class EmploiDuTempsDAOImpl implements IEmploiDuTempsDAO
{
    @Override
    public List<EmploiDuTemps> findValidesParClasse(int idClasse) throws SQLException
    {
        Map<Integer, EmploiDuTemps> emplois = new LinkedHashMap<>();

        String sql = """
            SELECT
                edt.id_edt,
                edt.id_classe,
                edt.id_semestre,
                sem.nom AS nom_semestre,
                edt.annee_scolaire,
                edt.date_generation,
                edt.statut,
                se.id_seance,
                cr.jour,
                cr.heure_debut,
                cr.heure_fin,
                m.nom AS matiere,
                p.nom AS nom_professeur,
                p.prenom AS prenom_professeur,
                sa.nom AS salle,
                se.statut_prof
            FROM EMPLOI_DU_TEMPS edt
            JOIN SEMESTRE sem ON sem.id_semestre = edt.id_semestre
            LEFT JOIN SEANCE se ON se.id_edt = edt.id_edt
                AND se.id_classe = edt.id_classe
            LEFT JOIN CRENEAU cr ON cr.id_creneau = se.id_creneau
            LEFT JOIN MATIERE m ON m.id_matiere = se.id_matiere
            LEFT JOIN PROF p ON p.id_prof = se.id_prof
            LEFT JOIN SALLE sa ON sa.id_salle = se.id_salle
            WHERE edt.id_classe = ?
                AND edt.statut = 'VALIDE'
            ORDER BY
                edt.annee_scolaire DESC,
                sem.date_debut DESC,
                FIELD(cr.jour, 'LUNDI', 'MARDI', 'MERCREDI', 'JEUDI', 'VENDREDI'),
                cr.heure_debut
            """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql))
        {
            statement.setInt(1, idClasse);

            try (ResultSet result = statement.executeQuery())
            {
                while (result.next())
                {
                    int idEdt = result.getInt("id_edt");
                    EmploiDuTemps emploi = emplois.get(idEdt);

                    if (emploi == null)
                    {
                        emploi = new EmploiDuTemps();
                        emploi.setIdEdt(idEdt);
                        emploi.setIdClasse(result.getInt("id_classe"));
                        emploi.setIdSemestre(result.getInt("id_semestre"));
                        emploi.setNomSemestre(result.getString("nom_semestre"));
                        emploi.setAnneeScolaire(result.getString("annee_scolaire"));
                        emploi.setDateGeneration(result.getTimestamp("date_generation").toLocalDateTime());
                        emploi.setStatut(result.getString("statut"));
                        emplois.put(idEdt, emploi);
                    }

                    int idSeance = result.getInt("id_seance");
                    if (!result.wasNull())
                    {
                        Seance seance = new Seance();
                        seance.setIdSeance(idSeance);
                        seance.setJour(JourSemaine.valueOf(result.getString("jour")));
                        seance.setHeureDebut(result.getTime("heure_debut").toLocalTime());
                        seance.setHeureFin(result.getTime("heure_fin").toLocalTime());
                        seance.setMatiere(result.getString("matiere"));
                        seance.setSalle(result.getString("salle"));
                        seance.setStatutProf(result.getString("statut_prof"));
                        seance.setNomProfesseur(result.getString("nom_professeur"));
                        seance.setPrenomProfesseur(result.getString("prenom_professeur"));
                        emploi.getSeances().add(seance);
                    }
                }
            }
        }

        return new ArrayList<>(emplois.values());
    }
}

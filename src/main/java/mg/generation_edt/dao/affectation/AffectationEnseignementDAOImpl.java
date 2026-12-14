package mg.generation_edt.dao.affectation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import mg.generation_edt.exception.MatiereException;
import mg.generation_edt.model.AffectationEnseignement;
import mg.generation_edt.model.IProfesseur;
import mg.generation_edt.model.ProfeseurImpl;
import mg.generation_edt.model.matiere.MatiereImpl;
import mg.generation_edt.util.DBConnection;

public class AffectationEnseignementDAOImpl
        implements IAffectationEnseignementDAO {

    @Override
    public List<AffectationEnseignement> findByClasse(Integer idClasse)
            throws SQLException, MatiereException {

        if (idClasse == null) {
            throw new IllegalArgumentException(
                    "L'identifiant de la classe est obligatoire");
        }

        String sql = """
                SELECT
                    c.nom AS nom_classe,
                    c.niveau,
                    cm.duree_seance_minutes,
                    cm.heure_par_semaine,
                    cm.nb_seances_max_semaines,
                    m.id_matiere,
                    m.nom AS nom_matiere,
                    m.credit,
                    p.id_prof,
                    p.nom AS nom_professeur,
                    p.prenom AS prenom_professeur
                FROM CLASSE_MATIERE cm
                JOIN CLASSE c ON c.id_classe = cm.id_classe
                JOIN MATIERE m ON m.id_matiere = cm.id_matiere
                JOIN PROF p ON p.id_prof = (
                    SELECT MIN(pm.id_prof)
                    FROM PROF_MATIERE pm
                    WHERE pm.id_matiere = cm.id_matiere
                )
                WHERE cm.id_classe = ?
                ORDER BY m.nom
                """;

        List<AffectationEnseignement> affectations = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, idClasse);

            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    int duree = result.getInt("duree_seance_minutes");
                    float heures = result.getFloat("heure_par_semaine");
                    int maximum = result.getInt("nb_seances_max_semaines");

                    MatiereImpl matiere = new MatiereImpl(
                            result.getString("nom_matiere"),
                            result.getInt("credit"),
                            result.getString("niveau"),
                            result.getString("nom_classe"));

                    matiere.setId(result.getInt("id_matiere"));
                    matiere.setHeure_par_semaine(heures);
                    matiere.setNb_seance_par_semaine(maximum);

                    IProfesseur professeur = new ProfeseurImpl(
                            result.getString("id_prof"),
                            result.getString("nom_professeur"),
                            result.getString("prenom_professeur"),
                            null,
                            null);

                    AffectationEnseignement affectation = new AffectationEnseignement(
                            null,
                            professeur,
                            matiere,
                            result.getString("niveau"),
                            maximum,
                            duree);

                    affectation.setHeureParSemaine(heures);
                    affectation.setNombreSeancesMaxParSemaine(maximum);
                    affectations.add(affectation);
                }
            }
        }

        return affectations;
    }
}
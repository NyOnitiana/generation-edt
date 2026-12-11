package mg.generation_edt.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import mg.generation_edt.model.Proposition;
import mg.generation_edt.model.JourSemaine;
import mg.generation_edt.util.DBConnection;

public class PropositionDAO {

    // Récupérer les propositions d'un professeur
    public List<Proposition> RecuperationProposition(Long idProf)
            throws SQLException {
	if (idProf == null || idProf <= 0) {
    		throw new IllegalArgumentException( "Identifiant du professeur invalide.");
	}
        List<Proposition> propositions = new ArrayList<>();

        String sql = """
                SELECT
                    s.id_seance,
                    m.nom AS matiere,
                    c.nom AS classe,
                    sa.nom AS salle,
                    cr.jour,
                    cr.heure_debut,
                    cr.heure_fin,
                    s.statut_prof

                FROM SEANCE s

                INNER JOIN MATIERE m
                    ON s.id_matiere = m.id_matiere

                INNER JOIN CLASSE c
                    ON s.id_classe = c.id_classe

                INNER JOIN SALLE sa
                    ON s.id_salle = sa.id_salle

                INNER JOIN CRENEAU cr
                    ON s.id_creneau = cr.id_creneau

                WHERE s.id_prof = ?

                ORDER BY
                    cr.jour,
                    cr.heure_debut
                """;

        try (
            Connection connection = DBConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql)
        ) {

            statement.setLong(1, idProf);

            try (ResultSet result = statement.executeQuery()) {

                while (result.next()) {

                    Proposition proposition = new Proposition();

                    proposition.setIdSeance( result.getLong("id_seance") );
                    proposition.setMatiere( result.getString("matiere") );
                    proposition.setClasse( result.getString("classe") );
                    proposition.setSalle( result.getString("salle") );
                    proposition.setJour( JourSemaine.valueOf( result.getString("jour") ) );
                    proposition.setHeureDebut( result.getTime("heure_debut").toLocalTime() );
                    proposition.setHeureFin( result.getTime("heure_fin").toLocalTime() );
                    proposition.setStatut( result.getString("statut_prof") );
                    
                    propositions.add(proposition);
                }
            }
        }

        return propositions;
    }
}

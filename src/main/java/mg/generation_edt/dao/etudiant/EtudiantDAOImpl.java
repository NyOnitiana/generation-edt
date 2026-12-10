
package mg.generation_edt.dao.etudiant;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

import mg.generation_edt.model.Etudiant;
import mg.generation_edt.util.DBConnection;

public class EtudiantDAOImpl implements IEtudiantDAO
{
    @Override
    public Optional<Etudiant> findDetailsById(String idEtudiant) throws SQLException
    {
        // Le modèle attend l'identifiant numérique de classe, pas son nom.
        String sql = "SELECT "
                + "e.id_etudiant, "
                + "e.nom, "
                + "e.prenom, "
                + "e.email, "
                + "e.id_classe "
                + "FROM ETUDIANT e "
                + "WHERE e.id_etudiant = ?";

        try (Connection connection = DBConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql))
        {
            statement.setString(1, idEtudiant);

            try (ResultSet resultSet = statement.executeQuery()) 
            {

                if (resultSet.next()) 
                {
                    Etudiant etudiant = new Etudiant();

                    etudiant.setIdEtudiant(resultSet.getString("id_etudiant"));
                    etudiant.setNom(resultSet.getString("nom"));
                    etudiant.setPrenom(resultSet.getString("prenom"));
                    etudiant.setEmail(resultSet.getString("email"));
                    etudiant.setIdClasse(resultSet.getInt("id_classe"));

                    return Optional.of(etudiant);
                }

                return Optional.empty();
            }
        }
    }
}
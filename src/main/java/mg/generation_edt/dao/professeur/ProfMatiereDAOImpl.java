package mg.generation_edt.dao.professeur;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import mg.generation_edt.util.DBConnection;

public class ProfMatiereDAOImpl implements IProfMatiereDAO
{
    @Override
    public boolean associer(String idProf, int idMatiere) throws SQLException
    {
        String sql = "INSERT INTO PROF_MATIERE (id_prof, id_matiere) VALUES (?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql))
        {
            statement.setString(1, idProf);
            statement.setInt(2, idMatiere);
            return statement.executeUpdate() > 0;
        }
    }

    @Override
    public List<Map<String, Object>> listerMatieres() throws SQLException
    {
        String sql = "SELECT id_matiere, nom FROM MATIERE ORDER BY nom";
        List<Map<String, Object>> matieres = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery())
        {
            while (resultSet.next())
            {
                Map<String, Object> matiere = new HashMap<>();
                matiere.put("id_matiere", resultSet.getInt("id_matiere"));
                matiere.put("nom", resultSet.getString("nom"));
                matieres.add(matiere);
            }
        }

        return matieres;
    }

    @Override
    public List<Map<String, Object>> listerAssociations() throws SQLException
    {
        String sql = "SELECT CONCAT(p.nom, ' ', p.prenom) AS nomProf, m.nom AS nomMatiere "
                + "FROM PROF_MATIERE pm "
                + "INNER JOIN PROF p ON p.id_prof = pm.id_prof "
                + "INNER JOIN MATIERE m ON m.id_matiere = pm.id_matiere "
                + "ORDER BY p.nom, p.prenom, m.nom";
        List<Map<String, Object>> associations = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery())
        {
            while (resultSet.next())
            {
                Map<String, Object> association = new HashMap<>();
                association.put("nomProf", resultSet.getString("nomProf"));
                association.put("nomMatiere", resultSet.getString("nomMatiere"));
                associations.add(association);
            }
        }

        return associations;
    }
}
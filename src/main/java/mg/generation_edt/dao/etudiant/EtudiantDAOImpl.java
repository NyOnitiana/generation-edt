
package mg.generation_edt.dao.etudiant;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import mg.generation_edt.model.Etudiant;
import mg.generation_edt.util.DBConnection;

public class EtudiantDAOImpl implements IEtudiantDAO
{
    @Override
    public Optional<Etudiant> findDetailsById(String idEtudiant) throws SQLException
    {
        String sql = "SELECT "
                + "e.id_etudiant, "
                + "e.nom, "
                + "e.prenom, "
                + "e.email, "
                + "c.id_classe AS id_classe, "
                + "c.nom AS classe "
                + "FROM ETUDIANT e "
                + "INNER JOIN CLASSE c "
                + "ON e.id_classe = c.id_classe "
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


    
    // Lister les étudiants d'une classe
    public List<Etudiant> findStudentsByClass(Integer idClasse) throws SQLException
    {
        List<Etudiant> etudiants = new ArrayList<>();
        String sql;
        Etudiant etudiant ;
        
        sql = "SELECT "
                + "id_etudiant, nom, prenom, email, id_classe "
                + "FROM ETUDIANT "
                + "WHERE id_classe = ? "
                + "ORDER BY nom, prenom";

        try (Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql))
        {
            statement.setInt(1, idClasse);

            try (ResultSet resultSet = statement.executeQuery())
            {
                while (resultSet.next())
                {
                    etudiant = new Etudiant();

                    etudiant.setIdEtudiant(resultSet.getString("id_etudiant"));
                    etudiant.setNom(resultSet.getString("nom"));
                    etudiant.setPrenom(resultSet.getString("prenom"));
                    etudiant.setEmail(resultSet.getString("email"));
                    etudiant.setIdClasse(resultSet.getInt("id_classe"));

                    etudiants.add(etudiant);
                }
            }
        }

        return (etudiants);
    }

    //ajouter un etudiant 
    public boolean addStudent(Etudiant etudiant) throws SQLException
    {
        int rows;
        String sql;
        sql = "INSERT INTO ETUDIANT "
        + "(id_etudiant, nom, prenom, email, id_classe) "
        + "VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql))
        {
            statement.setString(1, etudiant.getIdEtudiant());
            statement.setString(2, etudiant.getNom());
            statement.setString(3, etudiant.getPrenom());
            statement.setString(4, etudiant.getEmail());
            statement.setInt(5, etudiant.getIdClasse());

            rows = statement.executeUpdate();

            return (rows > 0);
        }
    }

    // modifier un étudiant
    public boolean updateStudent(Etudiant etudiant) throws SQLException
    {
        int rows;
        String sql;
        sql = "UPDATE ETUDIANT SET "
                + "nom = ?, prenom = ?, email = ?, id_classe = ? "
                + "WHERE id_etudiant = ?";

        try (Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql))
        {
            statement.setString(1, etudiant.getNom());
            statement.setString(2, etudiant.getPrenom());
            statement.setString(3, etudiant.getEmail());
            statement.setInt(4, etudiant.getIdClasse());
            statement.setString(5, etudiant.getIdEtudiant());

            rows = statement.executeUpdate();

            return (rows > 0);
        }
    }

    // Supprimer un étudiant
    public boolean deleteStudent(String idEtudiant) throws SQLException
    {
        int rows;
        String sql;
        sql = "DELETE FROM ETUDIANT WHERE id_etudiant = ?";

        try (Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql))
        {
            statement.setString(1, idEtudiant);

            rows = statement.executeUpdate();

            return (rows > 0);
        }
    }
}
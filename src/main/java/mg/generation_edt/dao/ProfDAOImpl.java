package mg.generation_edt.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import mg.generation_edt.model.IProfesseur;
import mg.generation_edt.model.ProfeseurImpl;
import mg.generation_edt.util.DBConnection;

//Utilisez la fonction de hashage de mdp amle parametre string mdp zalah ah

public class ProfDAOImpl implements IProfDAO
{
    @Override

    public void insert(IProfesseur prof, String mdp) throws SQLException
    {
        String sql = "INSERT INTO PROF (id_prof, nom, prenom, email, mot_de_passe_hash)"
        + " VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql))
        {
            statement.setString(1, prof.getId());
            statement.setString(2, prof.getNom());
            statement.setString(3, prof.getPrenom());
            statement.setString(4, prof.getEmail());
            statement.setString(5, mdp);
            
            statement.executeUpdate();
        }
    }

    @Override
    public Optional<IProfesseur> findById(String idProf) throws SQLException 
    {

        // L'alias correspond au nom attendu par mapProfesseur.
        String sql = "SELECT id_prof, nom, prenom, email, mot_de_passe_hash AS password FROM PROF WHERE id_prof = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) 
        {

            statement.setString(1, idProf);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {
                    return Optional.of(mapProfesseur(result));
                }
            }
        }

        return Optional.empty();
    }

    @Override
    public List<IProfesseur> findAll() throws SQLException 
    {

        List<IProfesseur> professeurs = new ArrayList<>();

        // Le même alias est nécessaire au mapper utilisé par findAll.
        String sql = "SELECT id_prof, nom, prenom, email, mot_de_passe_hash AS password FROM PROF";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) 
        {

            while (result.next()) {
                professeurs.add(mapProfesseur(result));
            }
        }

        return professeurs;
    }

    @Override
    public boolean update(IProfesseur professeur) throws SQLException 
    {

        String sql = "UPDATE PROF SET nom = ?, prenom = ?, email = ? WHERE id_prof = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) 
        {

            statement.setString(1, professeur.getNom());
            statement.setString(2, professeur.getPrenom());
            statement.setString(3, professeur.getEmail());
            statement.setString(4, professeur.getId());

            return statement.executeUpdate() > 0;
        }
    }

    @Override
    public boolean delete(String idProf) throws SQLException {

        String sql = "DELETE FROM PROF WHERE id_prof = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) 
        {

            statement.setString(1, idProf);

            return statement.executeUpdate() > 0;
        }
    }

    private IProfesseur mapProfesseur(ResultSet result) throws SQLException
    {
        return new ProfeseurImpl(
            result.getString("id_prof"),
            result.getString("nom"),
            result.getString("prenom"),
            result.getString("email"),
            result.getString("password")
    );
}
}
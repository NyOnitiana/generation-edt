package mg.generation_edt.dao.creneau;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Time;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import mg.generation_edt.model.Creneau;
import mg.generation_edt.model.JourSemaine;
import mg.generation_edt.util.DBConnection;

public class CreneauDAOImpl implements ICreneauDAO {

    // Ajouter un créneau
    @Override
    public Long insert(Creneau creneau) throws SQLException 
    {
        String sql = "INSERT INTO CRENEAU (jour, heure_debut, heure_fin) " +
                     "VALUES (?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) 
        {

            statement.setString(1, creneau.getJour().name());
            statement.setTime(2, Time.valueOf(creneau.getHeureDebut()));
            statement.setTime(3, Time.valueOf(creneau.getHeureFin()));

            int lignes = statement.executeUpdate();

            if (lignes == 0) 
            {
                throw new SQLException("Échec de l'ajout du créneau");
            }

            try (ResultSet result = statement.getGeneratedKeys()) 
            {
                if (result.next()) 
                {
                    return result.getLong(1);
                }

                throw new SQLException("Aucun identifiant généré");
            }
        }
    }

    // Rechercher un créneau par son identifiant
    @Override
    public Optional<Creneau> findById(Long id) throws SQLException
    {

        String sql = "SELECT * FROM CRENEAU WHERE id_creneau = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql))
        {

            statement.setLong(1, id);

            try (ResultSet result = statement.executeQuery()) 
            {
                if (result.next()) 
                {
                    return Optional.of(mapCreneau(result));
                }
            }
        }

        return Optional.empty();
    }

    // Récupérer tous les créneaux
    @Override
    public List<Creneau> findAll() throws SQLException 
    {

        List<Creneau> creneaux = new ArrayList<>();

        String sql = "SELECT * FROM CRENEAU " +
                     "ORDER BY jour, heure_debut";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) 
        {

            while (result.next()) 
            {
                creneaux.add(mapCreneau(result));
            }
        }

        return creneaux;
    }

    // Rechercher les créneaux d'un jour précis
    @Override
    public List<Creneau> findByJour(JourSemaine jour) throws SQLException 
    {

        List<Creneau> creneaux = new ArrayList<>();

        String sql = "SELECT * FROM CRENEAU " +
                     "WHERE jour = ? " +
                     "ORDER BY heure_debut";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) 
        {

            statement.setString(1, jour.name());

            try (ResultSet result = statement.executeQuery()) 
            {
                while (result.next()) 
                {
                    creneaux.add(mapCreneau(result));
                }
            }
        }

        return creneaux;
    }

    // Modifier un créneau
    @Override
    public boolean update(Creneau creneau) throws SQLException 
    {

        String sql = "UPDATE CRENEAU " +
                     "SET jour = ?, heure_debut = ?, heure_fin = ? " +
                     "WHERE id_creneau = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) 
        {

            statement.setString(1, creneau.getJour().name());
            statement.setTime(2, Time.valueOf(creneau.getHeureDebut()));
            statement.setTime(3, Time.valueOf(creneau.getHeureFin()));
            statement.setLong(4, creneau.getId());

            return statement.executeUpdate() > 0;
        }
    }

    // Supprimer un créneau
    @Override
    public boolean delete(Long id) throws SQLException 
    {

        String sql = "DELETE FROM CRENEAU WHERE id_creneau = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql))
        {

            statement.setLong(1, id);

            return statement.executeUpdate() > 0;
        }
    }

    // Convertir une ligne SQL en objet Creneau
    private Creneau mapCreneau(ResultSet result) throws SQLException 
    {

        Long id = result.getLong("id_creneau");

        JourSemaine jour = JourSemaine.valueOf(
                result.getString("jour")
        );

        Time heureDebutSQL = result.getTime("heure_debut");
        Time heureFinSQL = result.getTime("heure_fin");

        return new Creneau(
                id,
                jour,
                heureDebutSQL.toLocalTime(),
                heureFinSQL.toLocalTime()
        );
    }
}

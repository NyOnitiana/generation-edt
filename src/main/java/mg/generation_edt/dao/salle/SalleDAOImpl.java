package mg.generation_edt.dao.salle;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import mg.generation_edt.model.Salle;
import mg.generation_edt.util.DBConnection;

public class SalleDAOImpl implements ISalleDAO
{
    private final ConnectionProvider connectionProvider;

    // Connexion normale de l'application
    public SalleDAOImpl() {
        this(DBConnection::getConnection);
    }

    // Connexion personnalisée (notamment pour les tests)
    public SalleDAOImpl(ConnectionProvider connectionProvider) {
        this.connectionProvider = connectionProvider;
    }

    @Override
    public Long insert(Salle salle) throws SQLException
    {
        String sql = "INSERT INTO SALLE (nom, capacite, statut) VALUES (?, ?, ?)";

        try (Connection connection = connectionProvider.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS))
        {
            statement.setString(1, salle.getNom());
            statement.setInt(2, salle.getCapacite());
            statement.setString(3, salle.getStatut());

            statement.executeUpdate();

            try(ResultSet resultSet = statement.getGeneratedKeys())
            {
                if(resultSet.next())
                {
                    return resultSet.getLong(1);
                }

                throw new SQLException("Impossible recuperer l'identifiant de la salle");
            } 
        }
    }

    @Override
    public Optional<Salle> findById(Long id) throws SQLException
    {
        String sql = "SELECT * FROM SALLE WHERE id_salle = ?";
        
        try(Connection connection = connectionProvider.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql))
        {
            statement.setLong(1, id);

            try(ResultSet resultSet = statement.executeQuery())
            {
                if(resultSet.next())
                {
                    return Optional.of(mapSalle(resultSet));
                }

                return Optional.empty();
            }
        }
    }

    @Override
    public List<Salle> findAll() throws SQLException 
    {

        List<Salle> salles = new ArrayList<>();

        String sql = "SELECT * FROM SALLE ORDER BY id_salle";

        try (Connection connection = connectionProvider.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) 
        {

            while (resultSet.next()) 
            {
                salles.add(mapSalle(resultSet));
            }
        }

        return salles;
    }

     @Override
    public boolean update(Salle salle) throws SQLException 
    {

        String sql = "UPDATE SALLE SET nom = ?, capacite = ?, statut = ? WHERE id_salle = ?";

        try (Connection connection = connectionProvider.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) 
        {

            statement.setString(1, salle.getNom());
            statement.setInt(2, salle.getCapacite());
            statement.setString(3, salle.getStatut());
            statement.setLong(4, salle.getId());

            return statement.executeUpdate() > 0;
        }
    }

    @Override
    public boolean delete(Long id) throws SQLException 
    {

        String sql = "DELETE FROM SALLE WHERE id_salle = ?";

        try (Connection connection = connectionProvider.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) 
        {

            statement.setLong(1, id);

            return statement.executeUpdate() > 0;
        }
    }

    private Salle mapSalle(ResultSet resultSet) throws SQLException 
    {

        Long id = resultSet.getLong("id_salle");
        String nom = resultSet.getString("nom");
        int capacite = resultSet.getInt("capacite");
        String statut = resultSet.getString("statut");

        Salle salle = new Salle(id, nom, capacite,
        "DISPONIBLE".equalsIgnoreCase(statut));

        return salle;
    }
        @Override
    public List<Salle> findAllDisponibles() throws SQLException {

        List<Salle> salles = new ArrayList<>();

        String sql = "SELECT * FROM SALLE WHERE statut = 'DISPONIBLE' ORDER BY id_salle";

        try (Connection connection = connectionProvider.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                salles.add(mapSalle(resultSet));
            }
        }

        return salles;
    }

        @Override
    public boolean estDisponiblePourCreneau(Long idSalle, Long idCreneau) throws SQLException {

        String sql = """
            SELECT COUNT(*)
            FROM SEANCE s
            JOIN CRENEAU c_existant
                ON s.id_creneau = c_existant.id_creneau
            JOIN CRENEAU c_demande
                ON c_demande.id_creneau = ?
            WHERE s.id_salle = ?
              AND c_existant.jour = c_demande.jour
              AND c_existant.heure_debut < c_demande.heure_fin
              AND c_existant.heure_fin > c_demande.heure_debut
            """;

        try (Connection connection = connectionProvider.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, idCreneau);
            statement.setLong(2, idSalle);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getInt(1) == 0;
                }
            }
        }

        return false;
    }

}
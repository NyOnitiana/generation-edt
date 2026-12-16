package mg.generation_edt.dao.semestre;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import mg.generation_edt.model.Semestre;
import mg.generation_edt.model.TypeSemestre;
import mg.generation_edt.util.DBConnection;

public class SemestreDAOImpl implements ISemestreDAO 
{
    // Ajouter un semestre
    @Override
    public Long insert(Semestre semestre) throws SQLException 
    {
        String sql = "INSERT INTO SEMESTRE (nom, date_debut, date_fin) " +
                     "VALUES (?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) 
        {
            statement.setString(1, semestre.getNom().name().toLowerCase());
            statement.setDate(2, Date.valueOf(semestre.getDateDebut()));
            statement.setDate(3, Date.valueOf(semestre.getDateFin()));

            int lignes = statement.executeUpdate();

            if (lignes == 0) {
                throw new SQLException("Échec de l'ajout du semestre");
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

    // Rechercher un semestre par son identifiant
    @Override
    public Optional<Semestre> findById(Long idSemestre) throws SQLException
    {
        String sql = "SELECT * FROM SEMESTRE WHERE id_semestre = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) 
        {
            statement.setLong(1, idSemestre);

            try (ResultSet result = statement.executeQuery()) 
            {
                if (result.next())
                {
                    return Optional.of(mapSemestre(result));
                }
            }
        }

        return Optional.empty();
    }

    // Récupérer tous les semestres
    @Override
    public List<Semestre> findAll() throws SQLException 
    {

        List<Semestre> semestres = new ArrayList<>();

        String sql = "SELECT * FROM SEMESTRE ORDER BY date_debut";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) 
        {

            while (result.next()) 
            {
                semestres.add(mapSemestre(result));
            }
        }

        return semestres;
    }

    // Rechercher les semestres par type
    @Override
    public List<Semestre> findByType(TypeSemestre type) throws SQLException 
    {

        List<Semestre> semestres = new ArrayList<>();

        String sql = "SELECT * FROM SEMESTRE WHERE nom = ? ORDER BY date_debut";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, type.name().toLowerCase());

            try (ResultSet result = statement.executeQuery()) 
            {
                while (result.next()) 
                {
                    semestres.add(mapSemestre(result));
                }
            }
        }

        return semestres;
    }

    // Modifier un semestre
    @Override
    public boolean update(Semestre semestre) throws SQLException 
    {

        String sql = "UPDATE SEMESTRE " +
                     "SET nom = ?, date_debut = ?, date_fin = ? " +
                     "WHERE id_semestre = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) 
        {

            statement.setString(1, semestre.getNom().name().toLowerCase());
            statement.setDate(2, Date.valueOf(semestre.getDateDebut()));
            statement.setDate(3, Date.valueOf(semestre.getDateFin()));
            statement.setLong(4, semestre.getIdSemestre());

            return statement.executeUpdate() > 0;
        }
    }

    // Supprimer un semestre
    @Override
    public boolean delete(Long idSemestre) throws SQLException 
    {

        String sql = "DELETE FROM SEMESTRE WHERE id_semestre = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) 
        {

            statement.setLong(1, idSemestre);

            return statement.executeUpdate() > 0;
        }
    }

    // Convertir une ligne SQL en objet Semestre
    private Semestre mapSemestre(ResultSet result) throws SQLException 
    {

        Long id = result.getLong("id_semestre");

        TypeSemestre nom = TypeSemestre.valueOf(
                result.getString("nom").toUpperCase()
        );

        Date dateDebutSQL = result.getDate("date_debut");
        Date dateFinSQL = result.getDate("date_fin");

        return new Semestre(
                id,
                nom,
                dateDebutSQL.toLocalDate(),
                dateFinSQL.toLocalDate()
        );
    }
}

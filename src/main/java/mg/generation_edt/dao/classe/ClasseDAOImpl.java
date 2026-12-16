package mg.generation_edt.dao.classe;

import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.Statement;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.eclipse.tags.shaded.org.apache.regexp.recompile;

import mg.generation_edt.model.Classe;
import mg.generation_edt.util.DBConnection;

public class ClasseDAOImpl implements IClasseDAO {
    // Requete commune pour recuperer une classe avec son effectif

    private static final String SELECT_BASE = "SELECT c.id_classe, c.nom, c.niveau, " +
            "COUNT(e.id_etudiant) AS effectif " +
            "FROM CLASSE c " +
            "LEFT JOIN ETUDIANT e ON c.id_classe = e.id_classe";

    // Ajouter une classe
    @Override

    public Integer insert(Classe classe) throws SQLException
    {
        String sql = "INSERT INTO CLASSE (nom, niveau) VALUES (?, ?)";

        try(Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS))
        {
            statement.setString(1, classe.getNom());
            statement.setString(2, classe.getNiveau());

            int lignes = statement.executeUpdate();

            if (lignes == 0) 
            {
                throw new SQLException("Echec ajout de classe");    
            }

            try (ResultSet result = statement.getGeneratedKeys())
            {
                if (result.next()) 
                {
                    return result.getInt(1);    
                }

                throw new SQLException("Aucun id généré");
            }
        }
    }

    // Recherche d'une classe par son id
    @Override
    public Optional<Classe> findById(Integer idClasse) throws SQLException {
        String sql = SELECT_BASE +
                " " +
                "WHERE c.id_classe = ? " +
                "GROUP BY c.id_classe, c.nom, c.niveau";

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, idClasse);

            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return Optional.of(mapClasse(result));
                }
            }
        }
        return Optional.empty();
    }

    // Recuperer toutes les classes
    @Override
    public List<Classe> findAll() throws SQLException {
        List<Classe> classes = new ArrayList<>();

        String sql = SELECT_BASE +
                "GROUP BY c.id_classe, c.nom, c.niveau " +
                "ORDER BY c.niveau, c.nom";

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                classes.add(mapClasse(result));
            }
        }

        return classes;
    }

    // Rechercher les classes par niveau
    @Override
    public List<Classe> findByNiveau(String niveau) throws SQLException {
        List<Classe> classes = new ArrayList<>();

        String sql = SELECT_BASE +
                "WHERE c.niveau = ? " +
                "GROUP BY c.id_classe, c.nom, c.niveau " +
                "ORDER BY c.nom";

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, niveau);

            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    classes.add(mapClasse(result));
                }
            }
        }

        return classes;
    }

    // Modifier une classe
    public boolean update(Classe classe) throws SQLException {
        String sql = "UPDATE CLASSE SET nom = ?, niveau = ? " +
                "WHERE id_classe = ?";

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, classe.getNom());
            statement.setString(2, classe.getNiveau());
            statement.setInt(3, classe.getIdClasse());

            return statement.executeUpdate() > 0;
        }

    }

    // Supprimer une classe
    @Override
    public boolean delete(Integer idClasse) throws SQLException {
        String sql = "DELETE FROM CLASSE WHERE id_classe = ?";

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, idClasse);

            return statement.executeUpdate() > 0;
        }
    }

    // Transformer une ligne SQL en objet Classe
    private Classe mapClasse(ResultSet result) throws SQLException {
        return new Classe(
                result.getInt("id_classe"),
                result.getString("nom"),
                result.getString("niveau"),
                result.getInt("effectif"));
    }
}

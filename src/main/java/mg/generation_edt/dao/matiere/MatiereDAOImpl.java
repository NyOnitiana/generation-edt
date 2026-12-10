package mg.generation_edt.dao.matiere;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import mg.generation_edt.exception.MatiereException;
import mg.generation_edt.model.matiere.*;
import mg.generation_edt.util.DBConnection;

public class MatiereDAOImpl implements IMatiereDAO
{
    private static final String SELECT_MATIERES =
            "SELECT m.id_matiere, m.nom, m.credit, c.nom AS classe, c.niveau AS niveau, "
                    + "cm.heure_par_semaine, cm.nb_seances_max_semaines "
                    + "FROM MATIERE m "
                    + "INNER JOIN CLASSE_MATIERE cm ON cm.id_matiere = m.id_matiere "
                    + "INNER JOIN CLASSE c ON c.id_classe = cm.id_classe ";

    @Override
    public boolean ajouter(IMatiere matiere) throws SQLException
    {
        String sqlMatiere = "INSERT INTO MATIERE (nom, credit) VALUES (?, ?)";
        String sqlLien = "INSERT INTO CLASSE_MATIERE "
        + "(id_classe, id_matiere, duree_seance_minutes, heure_par_semaine, nb_seances_max_semaines) "
        + "VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection())
        {
            connection.setAutoCommit(false);
            try
            {
                int idMatiere;
                try (PreparedStatement statement = connection.prepareStatement(sqlMatiere, Statement.RETURN_GENERATED_KEYS))
                {
                    statement.setString(1, matiere.getNom());
                    statement.setInt(2, matiere.getCredit());
                    statement.executeUpdate();

                    try (ResultSet keys = statement.getGeneratedKeys())
                    {
                        if (!keys.next())
                        {
                            throw new SQLException("Impossible de recuperer l'identifiant de la matiere");
                        }
                        idMatiere = keys.getInt(1);
                    }
                }

                int idClasse = trouverIdClasse(connection, matiere.getClasse(), matiere.getNiveau());

                try (PreparedStatement statement = connection.prepareStatement(sqlLien))
                {
                   
                    statement.setInt(1, idClasse);
                    statement.setInt(2, idMatiere);
                    statement.setInt(3, matiere.getDuree_seance_minutes());
                    statement.setFloat(4, matiere.getHeure_par_semaine());
                    statement.setInt(5, matiere.getNb_seance_par_semaine());
                    statement.executeUpdate();
                    
                }

                connection.commit();
                return true;
            }
            catch (SQLException exception)
            {
                connection.rollback();
                throw exception;
            }
        }
    }

    @Override
    public boolean modifier(IMatiere matiere) throws SQLException
    {
        String sqlMatiere = "UPDATE MATIERE SET nom = ?, credit = ? WHERE id_matiere = ?";
        String sqlLien = "UPDATE CLASSE_MATIERE "
                + "SET id_classe = ?, duree_seance_minutes = ?, heure_par_semaine = ?, nb_seances_max_semaines = ? "
                + "WHERE id_matiere = ?";

        try (Connection connection = DBConnection.getConnection())
        {
            connection.setAutoCommit(false);
            try
            {
                boolean matiereModifiee;
                try (PreparedStatement statement = connection.prepareStatement(sqlMatiere))
                {
                    statement.setString(1, matiere.getNom());
                    statement.setInt(2, matiere.getCredit());
                    statement.setInt(3, matiere.getId());
                    matiereModifiee = statement.executeUpdate() > 0;
                }

                int idClasse = trouverIdClasse(connection, matiere.getClasse(), matiere.getNiveau());
                boolean lienModifie;
                try (PreparedStatement statement = connection.prepareStatement(sqlLien))
                {
                    statement.setInt(1, idClasse);
                    statement.setInt(2, matiere.getDuree_seance_minutes());
                    statement.setFloat(3, matiere.getHeure_par_semaine());
                    statement.setInt(4, matiere.getNb_seance_par_semaine());
                    statement.setInt(5, matiere.getId());
                    if(statement.executeUpdate() > 0)
                    lienModifie = true;
                    else
                    lienModifie = false;
                }

                connection.commit();
                if(matiereModifiee && lienModifie)
                {
                    return true;
                }
                else
                {
                    return false;
                }
            }
            catch (SQLException exception)
            {
                connection.rollback();
                throw exception;
            }
        }
    }

    @Override
    public boolean supprimer(int idMatiere) throws SQLException
    {
        String sqlLien = "DELETE FROM CLASSE_MATIERE WHERE id_matiere = ?";
        String sqlMatiere = "DELETE FROM MATIERE WHERE id_matiere = ?";

        try (Connection connection = DBConnection.getConnection())
        {
            connection.setAutoCommit(false);
            try
            {
                try (PreparedStatement statement = connection.prepareStatement(sqlLien))
                {
                    statement.setInt(1, idMatiere);
                    statement.executeUpdate();
                }

                boolean supprimee;
                try (PreparedStatement statement = connection.prepareStatement(sqlMatiere))
                {
                    statement.setInt(1, idMatiere);
                    if(statement.executeUpdate() > 0)
                    supprimee = true;
                    else
                    supprimee = false;
                }

                connection.commit();
                return supprimee;
            }
            catch (SQLException exception)
            {
                connection.rollback();
                throw exception;
            }
        }
    }

    @Override
    public List<IMatiere> afficher() throws SQLException, MatiereException
    {
        return lister(SELECT_MATIERES + "ORDER BY c.niveau, c.nom, m.nom", null);
    }

    @Override
    public List<IMatiere> rechercher(String texte) throws SQLException, MatiereException
    {
        if (texte == null || texte.isBlank())
        {
            return afficher();
        }

        String sql = SELECT_MATIERES
                + "WHERE m.nom LIKE ? OR c.nom LIKE ? OR c.niveau LIKE ? "
                + "ORDER BY c.niveau, c.nom, m.nom";
        return lister(sql, "%" + texte.trim() + "%");
    }

    private List<IMatiere> lister(String sql, String motif) throws SQLException, MatiereException
    {
        List<IMatiere> matieres = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql))
        {
            if (motif != null)
            {
                statement.setString(1, motif);
                statement.setString(2, motif);
                statement.setString(3, motif);
            }

            try (ResultSet resultSet = statement.executeQuery())
            {
                while (resultSet.next())
                {
                    matieres.add(mapper(resultSet));
                }
            }
        }

        return matieres;
    }

    private int trouverIdClasse(Connection connection, String classe, String niveau) throws SQLException
    {
        String sql = "SELECT id_classe FROM CLASSE WHERE nom = ? AND niveau = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql))
        {
            statement.setString(1, classe);
            statement.setString(2, niveau);

            try (ResultSet resultSet = statement.executeQuery())
            {
                if (!resultSet.next())
                {
                    throw new SQLException("Classe introuvable : " + classe + " " + niveau);
                }

                int idClasse = resultSet.getInt("id_classe");

                if (resultSet.next())
                {
                    throw new SQLException("Plusieurs classes pour " + classe + " " + niveau);
                }

                return idClasse;
            }
        }
    }

    private IMatiere mapper(ResultSet resultSet) throws SQLException, MatiereException
    {
        MatiereImpl matiere = new MatiereImpl(
                resultSet.getString("nom"),
                resultSet.getInt("credit"),
                resultSet.getString("niveau"),
                resultSet.getString("classe"));

        matiere.setId(resultSet.getInt("id_matiere"));
        matiere.setHeure_par_semaine(resultSet.getFloat("heure_par_semaine"));
        matiere.setNb_seance_par_semaine(resultSet.getInt("nb_seances_max_semaines"));
        return matiere;
    }
}
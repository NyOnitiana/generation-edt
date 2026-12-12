package mg.generation_edt.dao.classe;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import mg.generation_edt.model.Classe;
import mg.generation_edt.util.DBConnection;
import java.util.List;
import java.util.ArrayList;

public class ClasseDAO 
{
    // Ajouter une classe
    public boolean ajouter(Classe classe) throws SQLException 
    {
        int lignes;
        String sql;
        sql = "INSERT INTO CLASSE (nom, niveau) VALUES (?, ?)";

        try (Connection connexion = DBConnection.getConnection();
             PreparedStatement ps = connexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) 
        {
            ps.setString(1, classe.getNom());
            ps.setString(2, classe.getNiveau());

             lignes = ps.executeUpdate();

            if (lignes > 0) 
            {
                try (ResultSet rs = ps.getGeneratedKeys()) 
                {
                    if (rs.next()) 
                    {
                        classe.setIdClasse(rs.getInt(1));
                    }
                }
                return (true);
            }

            return (false);
        }
    }

    // supprimer une claasse
    public boolean supprimerParNom(Classe classe) throws SQLException 
    {
        int lignes;
        String sql;
        sql = "DELETE FROM CLASSE WHERE nom = ?";

        try (Connection connexion = DBConnection.getConnection();
            PreparedStatement ps = connexion.prepareStatement(sql)) 
        {
            ps.setString(1, classe.getNom());

            lignes = ps.executeUpdate();

            return (lignes > 0);
        }
    }

    // modifier un class
    public boolean modifier(Classe classe) throws SQLException
    {
        int lignes;
        String sql ;
        sql = "UPDATE CLASSE SET nom = ?, niveau = ? WHERE id_classe = ?";

        try (Connection connexion = DBConnection.getConnection();
            PreparedStatement ps = connexion.prepareStatement(sql))
        {
            ps.setString(1, classe.getNom());
            ps.setString(2, classe.getNiveau());
            ps.setInt(3, classe.getIdClasse());

            lignes = ps.executeUpdate();

            return (lignes > 0);
        }
    }

    //liste des classe
    public List<Classe> lister() throws SQLException
    {
        List<Classe> classes = new ArrayList<>();
        String sql;
        sql = "SELECT id_classe, nom, niveau FROM CLASSE";
        try (Connection connexion = DBConnection.getConnection();
            PreparedStatement ps = connexion.prepareStatement(sql);
            ResultSet rs = ps.executeQuery())
        {
            Classe classe = new Classe();
            classe.setIdClasse(rs.getInt("id_classe"));
            classe.setNom(rs.getString("nom"));
            classe.setNiveau(rs.getString("niveau"));

            classes.add(classe);
        }
        return (classes);

    }     
}



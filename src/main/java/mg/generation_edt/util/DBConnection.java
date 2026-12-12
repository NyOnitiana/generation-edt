package mg.generation_edt.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import mg.generation_edt.config.DatabaseConfig;

public class DBConnection
{
    //Point d'entée de la classe
    public static Connection getConnection() throws SQLException
    {
        try
        {
            Class.forName("org.mariadb.jdbc.Driver");
        }
        catch (ClassNotFoundException e)
        {
            throw new SQLException("Driver MariaDB introuvable", e);
        }
        //Recuperation des parametres
        String url = DatabaseConfig.getDatabaseUrl();
        String username = DatabaseConfig.getUsername();
        String password = DatabaseConfig.getPassword();

        // Rend le pilote visible à DriverManager sous Tomcat.
        try
        {
            Class.forName("org.mariadb.jdbc.Driver");
        }
        catch (ClassNotFoundException e)
        {
            throw new SQLException("Pilote JDBC MariaDB introuvable", e);
        }

        //Ouverture de la connection
        return DriverManager.getConnection(url, username, password);
    }
}
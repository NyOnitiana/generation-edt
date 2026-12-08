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
        //Recuperation des parametres
        String url = DatabaseConfig.getDatabaseUrl();
        String username = DatabaseConfig.getUsername();
        String password = DatabaseConfig.getPassword();

        //Ouverture de la connection
        return DriverManager.getConnection(url, username, password);
    }
}
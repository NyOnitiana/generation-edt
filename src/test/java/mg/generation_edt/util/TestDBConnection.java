package mg.generation_edt.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import io.github.cdimascio.dotenv.Dotenv;

public class TestDBConnection {

    private static final Dotenv dotenv =
        Dotenv.configure().ignoreIfMissing().load();

    private static final String URL =
        "jdbc:mariadb://localhost:3306/gestion_edt_test?sslMode=disable";

    public static Connection getConnection() throws SQLException {

        String username = dotenv.get("DB_USER");
        String password = dotenv.get("DB_PASSWORD");

        if (username == null || username.isBlank()
                || password == null || password.isBlank()) {
            throw new SQLException("Paramètres de connexion absents du fichier .env");
        }

        return DriverManager.getConnection(URL, username, password);
    }
}


package mg.generation_edt.util;

import java.sql.Connection;
import java.sql.SQLException;

import org.junit.Test;

import static org.junit.Assert.assertTrue;

public class DBConnectionTest 
{

    @Test
    public void testConnection() throws SQLException 
    {

        Connection connection = TestDBConnection.getConnection();

        System.out.println("Connexion ouverte : " + !connection.isClosed());

        try (connection) 
        {

            assertTrue("La connexion doit être valide",connection.isValid(2) );

            System.out.println("Connexion MariaDB réussie !");
        }

        System.out.println("Connexion fermée : " + connection.isClosed());

        assertTrue("La connexion devrait être fermée automatiquement", connection.isClosed()
        );
    }
}

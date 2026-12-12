package mg.generation_edt.dao;

import java.sql.SQLException;

public class AuthentificationDAO {
    public boolean existeEtudiant(String uid) throws SQLException
    {
        return true;
    }

    public boolean existeAdmin(String uid) throws SQLException
    {
        return true;
    }

    public boolean existeProf(String uid) throws SQLException
    {
        return true;
    }

    public boolean verifyPass(String identifiant, String password, String role) throws SQLException
    {
        return true;
    }
}
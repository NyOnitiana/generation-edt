package mg.generation_edt.dao.admin;
import java.util.Optional;
import mg.generation_edt.model.admin.*;
import mg.generation_edt.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.sql.SQLException;

public class AdminDAOImpl implements IAdminDAO
{
    public Optional<IAdmin> findById(String idAdmin) throws SQLException
    {

        String sql = "SELECT id_admin, identifiant, mot_de_passe_hash as mdpHashe FROM ADMIN WHERE id_admin = ? ";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql))
        {
            ps.setString(1, idAdmin);
            try(ResultSet rs = ps.executeQuery())
            {
                if(rs.next())
                {
                    return Optional.of(mapAdmin(rs));
                }
            }
        }
        return Optional.empty();
    }
    private IAdmin mapAdmin(ResultSet rs) throws SQLException
    {
        return new AdminImpl(rs.getString("id_admin"), rs.getString("identifiant"), rs.getString("mdpHashe"));
    }
}
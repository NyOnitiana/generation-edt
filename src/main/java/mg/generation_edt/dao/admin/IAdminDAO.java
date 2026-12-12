package mg.generation_edt.dao.admin;
import java.util.Optional;
import java.sql.SQLException;


import mg.generation_edt.model.admin.*;

public interface IAdminDAO 
{
    Optional<IAdmin> findById(String idAdmin) throws SQLException;
}

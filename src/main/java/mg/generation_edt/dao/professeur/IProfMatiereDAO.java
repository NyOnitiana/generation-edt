package mg.generation_edt.dao.professeur;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public interface IProfMatiereDAO
{
    boolean associer(String idProf, int idMatiere) throws SQLException;
    List<Map<String, Object>> listerMatieres() throws SQLException;
    List<Map<String, Object>> listerAssociations() throws SQLException;
}
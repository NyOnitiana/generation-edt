package mg.generation_edt.dao.emploiDuTemps;

import java.sql.SQLException;
import java.util.List;

import mg.generation_edt.model.EmploiDuTemps;

public interface IEmploiDuTempsDAO
{
    List<EmploiDuTemps> findValidesParClasse(int idClasse) throws SQLException;
}

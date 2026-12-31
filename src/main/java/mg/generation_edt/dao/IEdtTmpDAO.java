package mg.generation_edt.dao;

import java.sql.SQLException;
import java.util.List;

import mg.generation_edt.model.Seance;

public interface IEdtTmpDAO 
{
    void ajoute(List<Seance> seances) throws SQLException;
    void vider() throws SQLException;
    void changeStatut(Seance seance, String statut) throws SQLException;
}

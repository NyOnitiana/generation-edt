package mg.generation_edt.dao;

import java.sql.SQLException;
import java.util.List;

import mg.generation_edt.model.Seance;

public interface ISeanceDAO {

    // Récupérer les séances d'un professeur
    List<Seance> findByProf(String idProf) throws SQLException;
    boolean updateStatutProf(int idSeance, String idProf, String statut) throws SQLException;
}
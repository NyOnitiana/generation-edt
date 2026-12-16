package mg.generation_edt.dao;

import java.sql.SQLException;
import java.util.List;

import mg.generation_edt.model.Seance;

public interface ISeanceDAO {

    // Récupérer les séances d'un professeur
    List<Seance> findByProf(String idProf) throws SQLException;

    // Modifier le statut d'une séance
    boolean updateStatutProf(
            int idSeance, String idProf, String statut
    ) throws SQLException;

    // Refuser une séance et créer automatiquement son remplacement
    boolean refuserEtCreerRemplacement(
            int idSeance, String idProf
    ) throws SQLException;
}
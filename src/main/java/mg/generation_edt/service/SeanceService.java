package mg.generation_edt.service;

import java.sql.SQLException;
import java.util.List;

import mg.generation_edt.dao.ISeanceDAO;
import mg.generation_edt.dao.SeanceDAOImpl;
import mg.generation_edt.model.Seance;

public class SeanceService {

    private final ISeanceDAO seanceDAO;

    public SeanceService() {
        this.seanceDAO = new SeanceDAOImpl();
    }

    // Récupérer les séances d'un professeur
    public List<Seance> obtenirSeancesProf(String idProf) throws SQLException {

        if (idProf == null || idProf.isBlank()) {
            throw new IllegalArgumentException(
                "Identifiant du professeur invalide."
            );
        }

        return seanceDAO.findByProf(idProf);
    }

    // Accepter ou refuser une séance
    public boolean validerSeance(
            int idSeance, String idProf, String action
    ) throws SQLException {

        if (idSeance <= 0) {
            throw new IllegalArgumentException(
                "Identifiant de séance invalide."
            );
        }

        if (idProf == null || idProf.isBlank()) {
            throw new IllegalArgumentException(
                "Identifiant du professeur invalide."
            );
        }

        if ("accepter".equals(action)) {

            return seanceDAO.updateStatutProf(
                    idSeance, idProf, "ACCEPTEE"
            );

        } else if ("refuser".equals(action)) {

            return seanceDAO.refuserEtCreerRemplacement(
                    idSeance, idProf
            );

        } else {
            throw new IllegalArgumentException(
                "Action de validation invalide."
            );
        }
    }
}
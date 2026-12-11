package mg.generation_edt.service;

import java.sql.SQLException;
import java.util.List;

import mg.generation_edt.dao.PropositionDAO;
import mg.generation_edt.model.Proposition;

public class PropositionService {

    private final PropositionDAO propositionDAO;

    public PropositionService() {
        this.propositionDAO = new PropositionDAO();
    }

    public List<Proposition> RecuperationProposition(Long idProf)
            throws SQLException {

        if (idProf == null || idProf <= 0) {
            throw new IllegalArgumentException(
                "Identifiant du professeur invalide."
            );
        }

        return propositionDAO.RecuperationProposition(idProf);
    }
}
package mg.generation_edt.dao.affectation;

import java.sql.SQLException;
import java.util.List;

import mg.generation_edt.exception.MatiereException;
import mg.generation_edt.model.AffectationEnseignement;

public interface IAffectationEnseignementDAO {

    List<AffectationEnseignement> findByClasse(Integer idClasse)
            throws SQLException, MatiereException;
}
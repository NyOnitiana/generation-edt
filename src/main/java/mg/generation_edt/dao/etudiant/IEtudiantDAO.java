package mg.generation_edt.dao.etudiant;

import java.sql.SQLException;
import java.util.Optional;

import mg.generation_edt.model.Etudiant;

public interface IEtudiantDAO 
{
    Optional<Etudiant> findDetailsById(String idEtudiant) throws SQLException;
}
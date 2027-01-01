package mg.generation_edt.dao.etudiant;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import mg.generation_edt.model.Etudiant;

public interface IEtudiantDAO
{
    boolean addStudent(Etudiant etudiant) throws SQLException;

    boolean updateStudent(Etudiant etudiant) throws SQLException;

    boolean deleteStudent(String idEtudiant) throws SQLException;

    Optional<Etudiant> findDetailsById(String idEtudiant) throws SQLException;

    List<Etudiant> findStudentsByClass(Integer idClasse) throws SQLException;
}
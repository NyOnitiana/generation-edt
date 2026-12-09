package mg.generation_edt.dao.matiere;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import mb.generation_edt.model.ClasseMatiere;

public interface IClasseMatiereDAO
{
    void insert(ClasseMatiere classeMatiere) throws SQLException
    
    Optional<ClasseMatiere> findById(Long idClasse, Long idMatiere) throws SQLException;

    List<ClasseMatiere> findAll() throws SQLException;

    boolean update(ClasseMatiere classeMatiere) throws SQLException;

    boolean delete(Long idClasse, Long idMatiere) throws SQLException;

}
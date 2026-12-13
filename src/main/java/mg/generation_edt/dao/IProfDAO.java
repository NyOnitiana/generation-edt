package mg.generation_edt.dao;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import mg.generation_edt.model.IProfesseur;

public interface IProfDAO {

    void insert(IProfesseur prof, String mdp) throws SQLException;

    Optional<IProfesseur> findById(String idProf) throws SQLException;

    List<IProfesseur> findAll() throws SQLException;

    boolean update(IProfesseur prof) throws SQLException;

    boolean delete(String idProf) throws SQLException;

}
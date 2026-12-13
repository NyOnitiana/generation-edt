package mg.generation_edt.dao.classe;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import mg.generation_edt.model.Classe;

public interface  IClasseDAO
{
    Integer insert(Classe classe) throws SQLException;

    Optional<Classe> findById(Integer idClasse) throws SQLException;

    List<Classe> findAll() throws SQLException;

    List<Classe> findByNiveau(String niveau) throws SQLException;

    boolean update(Classe classe) throws SQLException;

    boolean delete(Integer idClasse) throws SQLException;

}

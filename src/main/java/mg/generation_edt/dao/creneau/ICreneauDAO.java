package mg.generation_edt.dao.creneau;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import mg.generation_edt.model.Creneau;
import mg.generation_edt.model.JourSemaine;

public interface ICreneauDAO
{
    Long insert(Creneau creneau) throws SQLException;

    Optional<Creneau> findById(Long id) throws SQLException;

    List<Creneau> findAll() throws SQLException;

    List<Creneau> findByJour(JourSemaine jour) throws SQLException;

    boolean update(Creneau creneau) throws SQLException;

    boolean delete(Long id) throws SQLException;
}

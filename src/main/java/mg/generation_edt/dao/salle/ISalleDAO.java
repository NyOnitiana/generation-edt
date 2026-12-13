package mg.generation_edt.dao.salle;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import mg.generation_edt.model.Salle;

public interface ISalleDAO
{
    Long insert(Salle salle) throws SQLException;

    Optional<Salle> findById(Long id) throws SQLException;

    List<Salle> findAll() throws SQLException;

    List<Salle> findAllDisponibles() throws SQLException;

    boolean estDisponiblePourCreneau(Long idSalle, Long idCreneau) throws SQLException;

    boolean update(Salle salle) throws SQLException;

    boolean delete(Long id) throws SQLException;
}

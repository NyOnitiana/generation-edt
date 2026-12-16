
package mg.generation_edt.dao.semestre;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import mg.generation_edt.model.Semestre;
import mg.generation_edt.model.TypeSemestre;

public interface ISemestreDAO {

    // Ajouter un semestre
    Long insert(Semestre semestre) throws SQLException;

    // Rechercher un semestre par son identifiant
    Optional<Semestre> findById(Long idSemestre) throws SQLException;

    // Récupérer tous les semestres
    List<Semestre> findAll() throws SQLException;

    // Rechercher les semestres par leur type
    List<Semestre> findByType(TypeSemestre type) throws SQLException;

    // Modifier un semestre
    boolean update(Semestre semestre) throws SQLException;

    // Supprimer un semestre
    boolean delete(Long idSemestre) throws SQLException;
}

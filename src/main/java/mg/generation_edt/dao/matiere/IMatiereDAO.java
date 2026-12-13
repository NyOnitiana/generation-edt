package mg.generation_edt.dao.matiere;

import java.sql.SQLException;
import java.util.List;

import mg.generation_edt.exception.MatiereException;
import mg.generation_edt.model.matiere.*;

public interface IMatiereDAO
{
    boolean ajouter(IMatiere matiere) throws SQLException;
    boolean modifier(IMatiere matiere) throws SQLException;
    boolean supprimer(int idMatiere) throws SQLException;
    List<IMatiere> afficher() throws SQLException, MatiereException;
    List<IMatiere> rechercher(String texte) throws SQLException, MatiereException;
}
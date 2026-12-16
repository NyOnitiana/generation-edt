package mg.generation_edt.model;

import java.util.List;
import java.util.Map;

// Cette classe garde les résultats de toutes les détections.
public class ResultatsDetections {

    // Ici on range les conflits par semestre, puis par classe, puis par jour.
    private final Map<String, Map<String, Map<JourSemaine,
            List<ConflitHoraire>>>> chevauchementsHoraires;

    public ResultatsDetections(
            Map<String, Map<String, Map<JourSemaine,
                    List<ConflitHoraire>>>> chevauchementsHoraires) {

        // Si on n'a pas de résultats, on met une map vide au lieu de null.
        this.chevauchementsHoraires = (chevauchementsHoraires == null)
                ? Map.of()
                : chevauchementsHoraires;
    }

    // Cette méthode sert à créer des résultats vides au début.
    public static ResultatsDetections vide() {
        return new ResultatsDetections(Map.of());
    }

    // Cette méthode renvoie les conflits trouvés.
    public Map<String, Map<String, Map<JourSemaine,
            List<ConflitHoraire>>>> getChevauchementsHoraires() {
        return chevauchementsHoraires;
    }

    // Ici on regarde s'il n'y a aucun conflit.
    public boolean estVide() {
        return chevauchementsHoraires.isEmpty();
    }

    // Ici on regarde s'il y a au moins un conflit.
    public boolean aDesConflits() {
        return !estVide();
    }
}

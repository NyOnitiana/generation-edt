package mg.generation_edt.service;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import mg.generation_edt.model.ConflitHoraire;
import mg.generation_edt.model.JourSemaine;
import mg.generation_edt.model.ResultatsDetections;


// Le coéquipier appelle relancerToutesLesDetections(), puis getResultats().
public class DetectionDesChevauchementService {

    // Ce service lit la base et cherche les chevauchements horaires.
    private final ServiceDetectionConflits serviceConflits =
            new ServiceDetectionConflits();

    // On garde les derniers résultats.
    // volatile pour que les autres threads voient le changement.
    private volatile ResultatsDetections resultats = ResultatsDetections.vide();


    public ResultatsDetections relancerToutesLesDetections()
            throws SQLException {

        // On lance la détection pour récupérer les chevauchements.
        Map<String, Map<String, Map<JourSemaine, List<ConflitHoraire>>>>
                chevauchementsHoraires = serviceConflits.relancer();

        // On remplace les anciens résultats par les nouveaux.
        resultats = new ResultatsDetections(chevauchementsHoraires);

        return resultats;
    }

    // Cette méthode renvoie les derniers résultats sans relancer.
    public ResultatsDetections getResultats() {
        return resultats;
    }
}

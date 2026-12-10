
package mg.generation_edt.service;

import java.util.ArrayList;
import java.util.List;

import mg.generation_edt.model.EmploiDuTemps;
import mg.generation_edt.model.Seance;
import mg.generation_edt.model.Creneau;

public class DetectionDesChevauchementService {

    public List<String> verifierChevauchement(
            List<EmploiDuTemps> emploisDuTemps) {

        List<String> conflits = new ArrayList<>();

        // Parcourir tous les emplois du temps
        for (EmploiDuTemps emploiDuTemps : emploisDuTemps) {

            List<Seance> seances = emploiDuTemps.getSeances();

            // Comparer les séances de chaque emploi du temps
            for (int i = 0; i < seances.size(); i++) {

                for (int j = i + 1; j < seances.size(); j++) {

                    Seance seance1 = seances.get(i);
                    Seance seance2 = seances.get(j);

                    if (seancesChevauchent(seance1, seance2)) {

                        conflits.add(
                            "Conflit entre la séance "
                            + seance1.getId()
                            + " et la séance "
                            + seance2.getId()
                        );
                    }
                }
            }
        }

        return conflits;
    }

    // Comparer les créneaux de deux séances
    private boolean seancesChevauchent(
            Seance seance1, Seance seance2) {

        Creneau c1 = seance1.getCreneau();
        Creneau c2 = seance2.getCreneau();

        if (c1 == null || c2 == null) {
            return false;
        }

        return c1.chevauche(c2);
    }
}

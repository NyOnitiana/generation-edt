
package mg.generation_edt.service;

import mg.generation_edt.model.Creneau;
import mg.generation_edt.model.JourSemaine;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class GenerateurCreneaux {

    private static final int UNITE_MINUTES = 30;

    private static final LocalTime DEBUT_MATIN =
            LocalTime.of(8, 0);

    private static final LocalTime FIN_MATIN =
            LocalTime.of(12, 0);

    private static final LocalTime DEBUT_APRES_MIDI =
            LocalTime.of(13, 0);

    private static final LocalTime FIN_APRES_MIDI =
            LocalTime.of(17, 0);

    public List<Creneau> generer(
            JourSemaine jour,
            int dureeMinutes) {

        if (jour == null) {
            throw new IllegalArgumentException("Jour obligatoire");
        }

        if (dureeMinutes <= 0
                || dureeMinutes % UNITE_MINUTES != 0) {
            throw new IllegalArgumentException(
                    "La durée doit être un multiple de 30 minutes"
            );
        }

        List<Creneau> creneaux = new ArrayList<>();

        ajouterCreneaux(
                creneaux,
                jour,
                DEBUT_MATIN,
                FIN_MATIN,
                dureeMinutes
        );

        ajouterCreneaux(
                creneaux,
                jour,
                DEBUT_APRES_MIDI,
                FIN_APRES_MIDI,
                dureeMinutes
        );

        return creneaux;
    }

    private void ajouterCreneaux(
            List<Creneau> resultat,
            JourSemaine jour,
            LocalTime debutPeriode,
            LocalTime finPeriode,
            int dureeMinutes) {

        LocalTime heure = debutPeriode;

        while (!heure.plusMinutes(dureeMinutes)
                .isAfter(finPeriode)) {

            LocalTime fin = heure.plusMinutes(dureeMinutes);

            resultat.add(
                    new Creneau(jour, heure, fin)
            );

            heure = heure.plusMinutes(UNITE_MINUTES);
        }
    }
}

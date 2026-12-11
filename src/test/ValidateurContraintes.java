
package mg.generation_edt.service;

import mg.generation_edt.model.Creneau;
import mg.generation_edt.model.Salle;
import mg.generation_edt.model.Seance;
import java.util.Objects;
import mg.generation_edt.model.matiere.*;

import java.util.List;

public class ValidateurContraintes {

    public boolean estValide(
            Seance nouvelleSeance,
            Creneau nouveauCreneau,
            Salle nouvelleSalle,
            List<Seance> seancesProgrammees) {

        if (nouvelleSeance == null
                || nouveauCreneau == null
                || nouvelleSalle == null
                || seancesProgrammees == null) {

            throw new IllegalArgumentException(
                    "Les paramètres sont obligatoires");
        }

        // 1. Vérifier la disponibilité et la capacité de la salle
        if (!nouvelleSalle.isDisponible()
                || nouvelleSalle.getCapacite() < nouvelleSeance.getClasse().getEffectif()) {

            return false;
        }

        for (Seance existante : seancesProgrammees) {

            if (existante == null
                    || existante.getCreneau() == null
                    || existante.getSalle() == null) {
                continue;
            }

            // 2. Une même matière ne doit pas être répétée
            // le même jour pour le même groupe
            boolean memeClasse = memeRessource(
                    nouvelleSeance.getClasse().getIdClasse().longValue(),
                    existante.getClasse().getIdClasse().longValue(),
                    nouvelleSeance.getClasse(),
                    existante.getClasse());

            boolean memeMatiere = memeRessource(
                    Long.valueOf(nouvelleSeance.getMatiere().getId()),
                    Long.valueOf(existante.getMatiere().getId()),
                    nouvelleSeance.getMatiere(),
                    existante.getMatiere());

            boolean memeJour = nouveauCreneau.getJour() == existante.getCreneau().getJour();

            if (memeClasse && memeMatiere && memeJour) {
                return false;
            }

            // 3. Vérifier les conflits horaires
            if (!nouveauCreneau.chevauche(
                    existante.getCreneau())) {
                continue;
            }

            // 4. Un professeur ne peut pas enseigner
            // deux séances simultanément
            if (memeRessource(
                    Long.parseLong(nouvelleSeance.getProfesseur().getId()),
                    Long.parseLong(existante.getProfesseur().getId()),
                    nouvelleSeance.getProfesseur(),
                    existante.getProfesseur())) {

                return false;
            }

            // 5. Un classe ne peut pas suivre
            // deux séances simultanément
            if (memeClasse) {
                return false;
            }

            // 6. Une salle ne peut pas accueillir
            // deux séances simultanément
            if (memeRessource(
                    nouvelleSalle.getId(),
                    existante.getSalle().getId(),
                    nouvelleSalle,
                    existante.getSalle())) {

                return false;
            }
        }

        return true;
    }

    private boolean memeRessource(
            Object id1,
            Object id2,
            Object objet1,
            Object objet2) {

        if (objet1 == objet2) {
            return true;
        }

        return id1 != null
                && id2 != null
                && Objects.equals(id1, id2);
    }
}


package mg.generation_edt.service;

import mg.generation_edt.model.Creneau;
import mg.generation_edt.model.Salle;
import mg.generation_edt.model.Seance;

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
                || nouvelleSalle.getCapacite()
                < nouvelleSeance.getGroupe().getEffectif()) {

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
            boolean memeGroupe = memeRessource(
                    nouvelleSeance.getGroupe().getId(),
                    existante.getGroupe().getId(),
                    nouvelleSeance.getGroupe(),
                    existante.getGroupe()
            );

            boolean memeMatiere = memeRessource(
                    nouvelleSeance.getMatiere().getId(),
                    existante.getMatiere().getId(),
                    nouvelleSeance.getMatiere(),
                    existante.getMatiere()
            );

            boolean memeJour =
                    nouveauCreneau.getJour()
                            == existante.getCreneau().getJour();

            if (memeGroupe && memeMatiere && memeJour) {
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
                    nouvelleSeance.getProfesseur().getId(),
                    existante.getProfesseur().getId(),
                    nouvelleSeance.getProfesseur(),
                    existante.getProfesseur())) {

                return false;
            }

            // 5. Un groupe ne peut pas suivre
            // deux séances simultanément
            if (memeGroupe) {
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
            Long id1,
            Long id2,
            Object objet1,
            Object objet2) {

        if (objet1 == objet2) {
            return true;
        }

        return id1 != null
                && id2 != null
                && id1.equals(id2);
    }
}

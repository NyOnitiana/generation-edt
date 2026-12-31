package mg.generation_edt.service;

import java.time.Duration;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import mg.generation_edt.model.Classe;
import mg.generation_edt.model.Creneau;
import mg.generation_edt.model.EmploiDuTemps;
import mg.generation_edt.model.IProfesseur;
import mg.generation_edt.model.Salle;
import mg.generation_edt.model.Seance;

public class VerificationGenerationEdt {

    /* 
    si on veut juste verifier des listes de chevauchement sans generer d'edt,
    on peut appeler directement detecter() sur les 3 classes DetectionDeChevauchement
    */
    //---------- pour horaire ------ Debut --- 
    // sans liste de seances, on ne verifie pas les conflits
    public Creneau choisirCreneau(
            Seance seance,
            List<Creneau> creneaux,
            int index) {

        Creneau creneau = choisirCreneau(seance, creneaux, null, index);

        if (creneau == null) {
            throw new IllegalStateException(
                    "Aucun créneau assez long pour la séance");
        }

        return creneau;
    }

    // on verifie duree, heure limite et conflits
    public Creneau choisirCreneau(
            Seance seance,
            List<Creneau> creneaux,
            List<Seance> dejaProgrammees,
            int index) {

        DetectionDeChevauchementHoraire detection =
                new DetectionDeChevauchementHoraire();

        for (int decalage = 0; decalage < creneaux.size(); decalage++) {
            int position = (index + decalage) % creneaux.size();
            Creneau creneau = creneaux.get(position);

            long dureeCreneau = Duration.between(
                    creneau.getHeureDebut(),
                    creneau.getHeureFin()).toMinutes();

            // le creneau est trop court on passe au suivant
            if (seance.getDureeMinutes() > dureeCreneau) {
                continue;
            }

            // seulement quand on doit eviter les chevauchements
            if (dejaProgrammees != null) {
                // on ne traverse pas midi et on ne finit pas apres 17h
                if (depasseHeureLimite(creneau)) {
                    continue;
                }

                // re-verification en appelant "conflitDetecter"
                boolean conflit = detection.conflitDetecter(creneau, null, dejaProgrammees);

                if (conflit) {
                    continue;
                }
            }

            return creneau;
        }

        return null;
    }

    // on verifie si le creneau traverse midi ou finit apres 17h
    private boolean depasseHeureLimite(Creneau creneau) {
        if (creneau == null) {
            return false;
        }

        LocalTime debut = creneau.getHeureDebut();
        LocalTime fin = creneau.getHeureFin();

        boolean depasseMidi = debut.isBefore(LocalTime.of(12, 0))
                && fin.isAfter(LocalTime.of(12, 0));
        boolean depasseFin = fin.isAfter(LocalTime.of(17, 0));

        return depasseMidi || depasseFin;
    }

    // ------------------------ pour salle ------ Debut --- 
    // on place la seance, sinon on cherche une salle puis un autre jour
    public void placerSeance(
            Seance seance,
            Creneau creneau,
            Classe classe,
            List<Creneau> creneaux,
            List<Salle> salles,
            List<Seance> programmees,
            int index,
            EmploiDuTemps emploi,
            String semestre) {

        // une salle sert juste au test du prof, la detection ne la regarde pas
        Salle salleTest = (salles == null || salles.isEmpty())
                ? null
                : salles.get(index % salles.size());

        // on regarde d'abord si le prof a deja 2 classes au meme moment
        boolean conflitProf = salleTest != null
                && profOccupe(seance, creneau, salleTest, programmees, semestre);

        // on essaie les salles une par une sur ce creneau
        Salle salle = choisirSalle(
                seance, classe, salles, index, creneau, programmees, semestre);

        if (salle != null) {
            seance.programmer(creneau, salle);
            emploi.getSeances().add(seance);
            programmees.add(seance);
            return;
        }

        // pas de salle libre ou prof deja pris : on tente un autre jour
        deplacerVersAutreJour(
                seance, classe, creneau, creneaux, salles, programmees,
                index, emploi, semestre, conflitProf);
    }

    // on cherche un autre jour avec une salle libre et une place vide pour la classe
    private void deplacerVersAutreJour(
            Seance seance,
            Classe classe,
            Creneau creneauActuel,
            List<Creneau> creneaux,
            List<Salle> salles,
            List<Seance> programmees,
            int index,
            EmploiDuTemps emploi,
            String semestre,
            boolean conflitProf) {

        for (int c = 0; c < creneaux.size(); c++) {
            Creneau autre = creneaux.get(c);

            // on garde seulement les autres jours
            if (autre.getJour() == creneauActuel.getJour()) {
                continue;
            }

            long dureeAutre = Duration.between(
                    autre.getHeureDebut(),
                    autre.getHeureFin()).toMinutes();

            if (seance.getDureeMinutes() > dureeAutre) {
                continue;
            }

            // on ne se deplace que si la classe n'a pas deja de seance la
            if (existeSeanceSurCreneau(autre, emploi.getSeances())) {
                continue;
            }

            Salle libre = choisirSalle(
                    seance, classe, salles, index + c, autre, programmees, semestre);

            if (libre != null) {
                seance.programmer(autre, libre);
                emploi.getSeances().add(seance);
                programmees.add(seance);
                return;
            }
        }

        // si c'est le prof qui bloque on affiche juste un message d'erreur
        if (conflitProf) {
            throw new IllegalStateException(
                    "Aucune place pour changer la seance du professeur "
                            + identifiantProf(seance.getProfesseurObjet()));
        }

        throw new IllegalStateException("Il n'y a plus de salle libre");
    }

    // on verifie si la classe a deja une seance sur ce creneau
    private boolean existeSeanceSurCreneau(
            Creneau creneau,
            List<Seance> seancesDeLaClasse) {

        for (int i = 0; i < seancesDeLaClasse.size(); i++) {
            Creneau existant = seancesDeLaClasse.get(i).getCreneauObjet();
            if (existant != null && creneau.chevauche(existant)) {
                return true;
            }
        }

        return false;
    }

    // on cherche une salle disponible avec assez de place
    private Salle choisirSalle(
            Seance seance,
            Classe classe,
            List<Salle> salles,
            int index,
            Creneau creneau,
            List<Seance> programmees,
            String semestre) {

        for (int decalage = 0; decalage < salles.size(); decalage++) {
            int position = (index + decalage) % salles.size();
            Salle salle = salles.get(position);

            if (salle.isDisponible()
                    && salle.getCapacite() >= classe.getEffectif()
                    && salleEstLibre(salle, creneau, programmees)
                    && !profOccupe(seance, creneau, salle, programmees, semestre)) {
                return salle;
            }
        }

        return null;
    }

    // on verifie que la salle n'est pas deja utilisee sur ce creneau
    private boolean salleEstLibre(
            Salle salle,
            Creneau creneau,
            List<Seance> programmees) {

        if (creneau == null || programmees == null) {
            return true;
        }

        DetectionDeChevauchementSalle detection =
                new DetectionDeChevauchementSalle();

        // on appelle la detection de salle avec le creneau et la salle directement
        return !detection.aConflit(creneau, salle, programmees);
    }

    // ---------------------- pour prof ------ Debut --- 
    // on verifie si le prof a deja une autre classe au meme moment
    private boolean profOccupe(
            Seance seance,
            Creneau creneau,
            Salle salle,
            List<Seance> programmees,
            String semestre) {

        if (creneau == null || programmees == null) {
            return false;
        }

        Seance candidat = creerCandidat(seance, creneau, salle);

        List<Seance> liste = new ArrayList<Seance>(programmees);
        liste.add(candidat);

        DetectionDeChevauchementProfesseur detection =
                new DetectionDeChevauchementProfesseur();

        // la detection rend une ligne si 2 classes du meme semestre
        // ont le meme prof sur le meme jour et la meme heure
        return !detection.detecter(liste, semestre).isEmpty();
    }

    // on fabrique une seance temporaire pour la detection prof
    private Seance creerCandidat(Seance seance, Creneau creneau, Salle salle) {
        Seance candidat = new Seance(
                seance.getMatiereObjet(),
                seance.getProfesseurObjet(),
                seance.getClasseObjet(),
                seance.getDureeMinutes());
        candidat.programmer(creneau, salle);
        return candidat;
    }

    // on affiche l'identifiant du prof dans le message d'erreur
    private String identifiantProf(IProfesseur professeur) {
        if (professeur == null) {
            return "?";
        }
        if (professeur.getId() != null) {
            return professeur.getId();
        }
        return professeur.getNom() + " " + professeur.getPrenom();
    }

    // ---------------- fin prof ------------
}

package mg.generation_edt.service;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import mg.generation_edt.model.Creneau;
import mg.generation_edt.model.EmploiDuTemps;
import mg.generation_edt.model.IProfesseur;
import mg.generation_edt.model.Salle;
import mg.generation_edt.model.Seance;

public class DetectionDeChevauchementHoraire {

    private List<Creneau> creneaux;

    public DetectionDeChevauchementHoraire() {
    }

    public DetectionDeChevauchementHoraire(List<Creneau> creneaux) {
        this.creneaux = creneaux;
    }

    public List<Creneau> getCreneau() {
        return creneaux;
    }

    // on passe le creneau directement, pas besoin de fausse salle
    public boolean conflitDetecter(Creneau c1, List<Seance> seances) {
        if (c1 == null || seances == null) {
            return false;
        }

        // on compare juste les horaires, la salle sert a rien ici
        for (int i = 0; i < seances.size(); i++) {
            Seance s = seances.get(i);
            Creneau c2 = s.getCreneauObjet();

            if (c2 == null) {
                continue;
            }

            if (c1.chevauche(c2)) {
                return true;
            }
        }

        return false;
    }

    // on prend le creneau directement dans la seance
    public boolean conflitDetecter(Seance candidat, List<Seance> seances) {
        if (candidat == null) {
            return false;
        }
        return conflitDetecter(candidat.getCreneauObjet(), seances);
    }

    // meme appel avec une salle, la salle ne sert pas pour l'horaire
    public boolean conflitDetecter(Creneau c1, Salle salle, List<Seance> seances) {
        return conflitDetecter(c1, seances);
    }

    public List<String> detecterTous(List<EmploiDuTemps> emplois) {
        List<String> conflits = new ArrayList<String>();

        if (emplois == null) {
            return conflits;
        }

        for (int e = 0; e < emplois.size(); e++) {
            EmploiDuTemps emploi = emplois.get(e);
            if (emploi == null) {
                continue;
            }
            conflits.addAll(detecter(emploi));
        }

        return conflits;
    }

    public List<String> detecter(EmploiDuTemps emploi) {
        if (emploi == null) {
            return List.of();
        }
        return detecter(emploi.getSeances(), emploi.getNomSemestre());
    }

    public List<String> detecter(List<Seance> seances) {
        return detecter(seances, null);
    }

    public List<String> detecter(List<Seance> seances, String semestre) {
        List<String> conflitsHoraire = new ArrayList<String>();

        if (seances == null) {
            return conflitsHoraire;
        }

        // on compare les seances deux par deux
        for (int i = 0; i < seances.size(); i++) {
            Seance s1 = seances.get(i);
            Creneau c1 = s1.getCreneauObjet();

            for (int j = i + 1; j < seances.size(); j++) {
                Seance s2 = seances.get(j);
                Creneau c2 = s2.getCreneauObjet();

                if (c1 == null || c2 == null || !c1.chevauche(c2)) {
                    continue;
                }

                // on prend l'heure ou ca se chevauche

                LocalTime debut = max(c1.getHeureDebut(), c2.getHeureDebut());
                LocalTime fin = min(c1.getHeureFin(), c2.getHeureFin());

                String classe = s1.getClasseObjet() == null
                        ? s1.getClasse()
                        : s1.getClasseObjet().getNiveau();

                Set<String> profs = new LinkedHashSet<String>();
                ajouterProf(profs, s1.getProfesseurObjet());
                ajouterProf(profs, s2.getProfesseurObjet());

                conflitsHoraire.add(semestre + " : " + classe + " : " + c1.getJour()
                        + " : " + debut + "-" + fin
                        + " : " + String.join("|", profs));
            }
        }

        return conflitsHoraire;
    }

    private LocalTime max(LocalTime a, LocalTime b) {
        return a.isAfter(b) ? a : b;
    }

    private LocalTime min(LocalTime a, LocalTime b) {
        return a.isBefore(b) ? a : b;
    }

    private void ajouterProf(Set<String> profs, IProfesseur professeur) {
        if (professeur == null) {
            return;
        }
        if (professeur.getId() != null) {
            profs.add(professeur.getId());
        } else {
            profs.add(professeur.getNom() + " " + professeur.getPrenom());
        }
    }
}

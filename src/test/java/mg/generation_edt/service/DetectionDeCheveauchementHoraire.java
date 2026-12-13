package mg.generation_edt.service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import mg.generation_edt.model.ConflitHoraire;
import mg.generation_edt.model.JourSemaine;
import mg.generation_edt.model.Seance;


public class DetectionDeCheveauchementHoraire {

    public Map<String, Map<String, Map<JourSemaine, List<ConflitHoraire>>>>
            detecter(Map<String, List<Seance>> seancesParSemestre) {

        // On utilise une LinkedHashMap pour garder l'ordre des semestres.
        Map<String, Map<String, Map<JourSemaine, List<ConflitHoraire>>>>
                conflitsParSemestre = new LinkedHashMap<>();

        // S'il n'y a pas de semestre, on renvoie une map vide.
        if (seancesParSemestre == null || seancesParSemestre.isEmpty()) {
            return conflitsParSemestre;
        }

        for (Map.Entry<String, List<Seance>> entree
                : seancesParSemestre.entrySet()) {

            String semestre = normaliserSemestre(entree.getKey());

            // On cherche les conflits pour ce semestre.
            Map<String, Map<JourSemaine, List<ConflitHoraire>>> conflits =
                    detecterPourSemestre(semestre, entree.getValue());

            // On garde le semestre seulement s'il y a un conflit.
            if (!conflits.isEmpty()) {
                conflitsParSemestre.put(semestre, conflits);
            }
        }

        return conflitsParSemestre;
    }

    private Map<String, Map<JourSemaine, List<ConflitHoraire>>>
            detecterPourSemestre(String semestre, List<Seance> seances) {

        // On utilise une LinkedHashMap pour garder l'ordre des classes.
        Map<String, Map<JourSemaine, List<ConflitHoraire>>> conflitsParClasse =
                new LinkedHashMap<>();

       
        if (seances == null || seances.isEmpty()) {
            return conflitsParClasse;
        }

        for (int i = 0; i < seances.size(); i++) {

            Seance seance1 = seances.get(i);

            // Si la séance n'est pas complète, on la saute.
            if (!estComparable(seance1)) {
                continue;
            }

            String classe = normaliserClasse(seance1.getClasse());

            // On compare seulement avec les séances d'après pour ne pas
            // faire deux fois la même paire.
            for (int j = i + 1; j < seances.size(); j++) {

                Seance seance2 = seances.get(j);

                // Si la deuxième séance n'est pas complète, on la saute.
                if (!estComparable(seance2)) {
                    continue;
                }

                // On compare seulement les séances de la même classe.
                if (!classe.equals(normaliserClasse(seance2.getClasse()))) {
                    continue;
                }

                // On ajoute le conflit seulement si les heures se chevauchent.
                if (chevauche(seance1, seance2)) {

                    // On crée un conflit avec les infos des deux séances.
                    ConflitHoraire conflit = new ConflitHoraire(
                            semestre,
                            classe,
                            seance1.getJour(),
                            seance1.getHeureDebut(),
                            seance1.getHeureFin(),
                            seance2.getHeureDebut(),
                            seance2.getHeureFin(),
                            seance1.getIdSeance(),
                            seance2.getIdSeance()
                    );

                    // On range le conflit par classe, puis par jour.
                    conflitsParClasse
                            .computeIfAbsent(classe, cle -> new LinkedHashMap<>())
                            .computeIfAbsent(seance1.getJour(),
                                    jour -> new ArrayList<>())
                            .add(conflit);
                }
            }
        }

        return conflitsParClasse;
    }

    private boolean estComparable(Seance seance) {
        return seance != null
                && seance.getJour() != null
                && seance.getHeureDebut() != null
                && seance.getHeureFin() != null
                && seance.getHeureDebut().isBefore(seance.getHeureFin());
    }

    // Cette méthode regarde si les deux séances se chevauchent.
    private boolean chevauche(Seance seance1, Seance seance2) {
        return seance1.getJour() == seance2.getJour()
                && seance1.getHeureDebut().isBefore(seance2.getHeureFin())
                && seance2.getHeureDebut().isBefore(seance1.getHeureFin());
    }

    // Si la classe est vide, on met "INCONNUE".
    private String normaliserClasse(String classe) {
        if (classe == null || classe.isBlank()) {
            return "INCONNUE";
        }

        return classe.trim().toUpperCase();
    }

   // Si le semestre est vide, on met "INCONNU".
   private String normaliserSemestre(String semestre) {
        if (semestre == null || semestre.isBlank()) {
            return "INCONNU";
        }

        return semestre.trim();
    }
}

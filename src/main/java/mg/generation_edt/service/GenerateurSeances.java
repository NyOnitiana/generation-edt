
package mg.generation_edt.service;

import mg.generation_edt.model.AffectationEnseignement;
import mg.generation_edt.model.Classe;
import mg.generation_edt.model.Seance;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class GenerateurSeances {

    public Map<Long, List<Seance>> genererParMatiere(
            List<AffectationEnseignement> affectations,
            Classe classe) {

        if (affectations == null || affectations.isEmpty()) {
            throw new IllegalArgumentException(
                    "Aucune affectation disponible");
        }

        if (classe == null) {
            throw new IllegalArgumentException(
                    "La classe est obligatoire");
        }

        Map<Long, List<Seance>> seancesParMatiere = new LinkedHashMap<>();

        long id = 1;

        for (AffectationEnseignement affectation : affectations) {

            if (affectation == null) {
                throw new IllegalArgumentException(
                        "Une affectation est invalide");
            }

            Long matiereId = Long.valueOf(affectation.getMatiere().getId());

            if (matiereId == null) {
                throw new IllegalArgumentException(
                        "L'identifiant de la matière est obligatoire");
            }
            if (affectation.getHeureParSemaine() <= 0
                    || affectation.getNombreSeancesMaxParSemaine() <= 0) {
                throw new IllegalArgumentException(
                        "Les heures et le nombre maximal de séances doivent être positifs");
            }

            int nombreSelonVolume = (int) (affectation.getHeureParSemaine() * 60
                    / affectation.getDureeSeanceMinutes());

            int nombreAGenerer = Math.min(
                    nombreSelonVolume,
                    affectation.getNombreSeancesMaxParSemaine());

            if (nombreAGenerer <= 0) {
                throw new IllegalArgumentException(
                        "Le volume horaire ne permet aucune séance");
            }
            List<Seance> seances = seancesParMatiere.computeIfAbsent(
                    matiereId,
                    cle -> new ArrayList<>());

            for (int i = 0; i < nombreAGenerer; i++) {

                Seance seance = new Seance(
                        id++,
                        affectation.getMatiere(),
                        affectation.getProfesseur(),
                        classe,
                        affectation.getDureeSeanceMinutes());

                seances.add(seance);
            }
        }

        return seancesParMatiere;
    }

    // Méthode conservée pour la compatibilité
    public List<Seance> generer(
            List<AffectationEnseignement> affectations,
            Classe classe) {

        List<Seance> resultat = new ArrayList<>();

        for (List<Seance> groupeSeances : genererParMatiere(affectations, classe).values()) {

            resultat.addAll(groupeSeances);
        }

        return resultat;
    }
}

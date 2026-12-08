
package mg.generation_edt.service;

import mg.generation_edt.model.AffectationEnseignement;
import mg.generation_edt.model.Groupe;
import mg.generation_edt.model.Seance;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class GenerateurSeances {

    public Map<Long, List<Seance>> genererParMatiere(
            List<AffectationEnseignement> affectations,
            Groupe groupe) {

        if (affectations == null || affectations.isEmpty()) {
            throw new IllegalArgumentException(
                    "Aucune affectation disponible");
        }

        if (groupe == null) {
            throw new IllegalArgumentException(
                    "Le groupe est obligatoire");
        }

        Map<Long, List<Seance>> seancesParMatiere =
                new LinkedHashMap<>();

        long id = 1;

        for (AffectationEnseignement affectation : affectations) {

            if (affectation == null) {
                throw new IllegalArgumentException(
                        "Une affectation est invalide");
            }

            Long matiereId = affectation.getMatiere().getId();

            if (matiereId == null) {
                throw new IllegalArgumentException(
                        "L'identifiant de la matière est obligatoire");
            }

            List<Seance> seances =
                    seancesParMatiere.computeIfAbsent(
                            matiereId,
                            cle -> new ArrayList<>()
                    );

            for (int i = 0;
                 i < affectation.getNombreSeancesParSemaine();
                 i++) {

                Seance seance = new Seance(
                        id++,
                        affectation.getMatiere(),
                        affectation.getProfesseur(),
                        groupe,
                        affectation.getDureeSeanceMinutes()
                );

                seances.add(seance);
            }
        }

        return seancesParMatiere;
    }

    // Méthode conservée pour la compatibilité
    public List<Seance> generer(
            List<AffectationEnseignement> affectations,
            Groupe groupe) {

        List<Seance> resultat = new ArrayList<>();

        for (List<Seance> groupeSeances :
                genererParMatiere(affectations, groupe).values()) {

            resultat.addAll(groupeSeances);
        }

        return resultat;
    }
}

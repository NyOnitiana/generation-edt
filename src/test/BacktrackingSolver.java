
package mg.generation_edt.service;

import mg.generation_edt.model.Creneau;
import mg.generation_edt.model.JourSemaine;
import mg.generation_edt.model.Salle;
import mg.generation_edt.model.Seance;
import java.util.IdentityHashMap;
import java.util.Set;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class BacktrackingSolver {

    private final GenerateurCreneaux generateur;
    private final ValidateurContraintes validateur;
    private final Random random;

    public BacktrackingSolver() {
        this.generateur = new GenerateurCreneaux();
        this.validateur = new ValidateurContraintes();
        this.random = new Random();
    }

    public boolean resoudre(
            List<Seance> seances,
            List<Salle> salles) {

        if (seances == null || salles == null) {
            throw new IllegalArgumentException(
                    "Les listes sont obligatoires");
        }

        for (Seance seance : seances) {
            seance.deprogrammer();
        }

        Map<Long, List<Seance>> groupes =
                regrouperParMatiere(seances);

        List<List<Seance>> matieres =
                new ArrayList<>(groupes.values());

        return programmerMatiere(0, matieres, salles, seances);
    }
    
    public boolean resoudreAvecSeancesFixes(
            List<Seance> seancesAReprogrammer,
            List<Seance> seancesFixes,
            List<Salle> salles) {

        if (seancesAReprogrammer == null
                || seancesFixes == null
                || salles == null) {

            throw new IllegalArgumentException(
                    "Les listes sont obligatoires");
        }

        if (seancesAReprogrammer.isEmpty()) {
            throw new IllegalArgumentException(
                    "Aucune séance à reprogrammer");
        }

        if (salles.isEmpty()) {
            throw new IllegalArgumentException(
                    "Aucune salle disponible");
        }

        // Vérifier les séances fixes
        for (Seance seance : seancesFixes) {

            if (seance == null
                    || seance.getCreneau() == null
                    || seance.getSalle() == null) {

                throw new IllegalArgumentException(
                        "Une séance fixe possède un placement invalide");
            }
        }

        // Vérifier que les listes ne contiennent pas
        // les mêmes objets Seance
        Set<Seance> seancesVerifiees =
                Collections.newSetFromMap(new IdentityHashMap<>());

        for (Seance seance : seancesFixes) {

            if (!seancesVerifiees.add(seance)) {
                throw new IllegalArgumentException(
                        "Séance fixe présente plusieurs fois");
            }
        }

        for (Seance seance : seancesAReprogrammer) {

            if (seance == null || !seancesVerifiees.add(seance)) {
                throw new IllegalArgumentException(
                        "Séance à reprogrammer invalide ou dupliquée");
            }
        }

        // 1. Sauvegarder les anciens placements
        Map<Seance, Placement> anciensPlacements =
                new IdentityHashMap<>();

        for (Seance seance : seancesAReprogrammer) {

            anciensPlacements.put(
                    seance,
                    new Placement(
                            seance.getCreneau(),
                            seance.getSalle()
                    )
            );
        }

        boolean solutionTrouvee = false;

        try {

            // 2. Déprogrammer uniquement les séances concernées
            for (Seance seance : seancesAReprogrammer) {
                seance.deprogrammer();
            }

            // 3. Construire la liste de toutes les séances
            List<Seance> toutesLesSeances = new ArrayList<>();

            toutesLesSeances.addAll(seancesFixes);
            toutesLesSeances.addAll(seancesAReprogrammer);

            // 4. Regrouper uniquement les séances à déplacer
            Map<Long, List<Seance>> groupes =
                    regrouperParMatiere(seancesAReprogrammer);

            List<List<Seance>> matieres =
                    new ArrayList<>(groupes.values());

            // 5. Lancer le backtracking
            solutionTrouvee = programmerMatiere(
                    0,
                    matieres,
                    salles,
                    toutesLesSeances
            );

            return solutionTrouvee;

        } finally {

            // 6. Si aucune solution n'est trouvée,
            // restaurer les anciens placements
            if (!solutionTrouvee) {

                for (Map.Entry<Seance, Placement> entree
                        : anciensPlacements.entrySet()) {

                    Seance seance = entree.getKey();
                    Placement ancien = entree.getValue();

                    if (ancien.creneau != null
                            && ancien.salle != null) {

                        seance.programmer(
                                ancien.creneau,
                                ancien.salle
                        );

                    } else {
                        seance.deprogrammer();
                    }
                }
            }
        }
    }

    private Map<Long, List<Seance>> regrouperParMatiere(
            List<Seance> seances) {

        java.util.LinkedHashMap<Long, List<Seance>> groupes =
                new java.util.LinkedHashMap<>();

        for (Seance seance : seances) {

            if (seance == null
                    || seance.getMatiere() == null
                    || seance.getMatiere().getId() == null) {

                throw new IllegalArgumentException(
                        "Une séance ou sa matière est invalide");
            }

            groupes.computeIfAbsent(
                    seance.getMatiere().getId(),
                    id -> new ArrayList<>()
            ).add(seance);
        }

        return groupes;
    }

    private boolean programmerMatiere(
            int index,
            List<List<Seance>> matieres,
            List<Salle> salles,
            List<Seance> toutesLesSeances) {

        if (index >= matieres.size()) {
            return true;
        }

        List<Seance> seancesMatiere = matieres.get(index);

        return programmerSeancesMatiere(
                0,
                seancesMatiere,
                index,
                matieres,
                salles,
                toutesLesSeances
        );
    }

    private boolean programmerSeancesMatiere(
            int position,
            List<Seance> seancesMatiere,
            int indexMatiere,
            List<List<Seance>> matieres,
            List<Salle> salles,
            List<Seance> toutesLesSeances) {

        if (position >= seancesMatiere.size()) {

            return programmerMatiere(
                    indexMatiere + 1,
                    matieres,
                    salles,
                    toutesLesSeances
            );
        }

        Seance seance = seancesMatiere.get(position);

        List<Placement> placements =
                obtenirPlacements(
                        seance,
                        salles,
                        toutesLesSeances
                );

        // Mélanger les placements pour varier les générations
        Collections.shuffle(placements, random);

        for (Placement placement : placements) {

            seance.programmer(
                    placement.creneau,
                    placement.salle
            );

            if (programmerSeancesMatiere(
                    position + 1,
                    seancesMatiere,
                    indexMatiere,
                    matieres,
                    salles,
                    toutesLesSeances)) {

                return true;
            }

            seance.deprogrammer();
        }

        return false;
    }

    private List<Placement> obtenirPlacements(
            Seance seance,
            List<Salle> salles,
            List<Seance> toutesLesSeances) {

        List<Placement> resultat = new ArrayList<>();

        for (JourSemaine jour : JourSemaine.values()) {

            List<Creneau> creneaux =
                    generateur.generer(
                            jour,
                            seance.getDureeMinutes()
                    );

            for (Creneau creneau : creneaux) {

                for (Salle salle : salles) {

                    if (validateur.estValide(
                            seance,
                            creneau,
                            salle,
                            toutesLesSeances)) {

                        resultat.add(
                                new Placement(creneau, salle)
                        );
                    }
                }
            }
        }

        return resultat;
    }

    private static class Placement {

        private final Creneau creneau;
        private final Salle salle;

        private Placement(
                Creneau creneau,
                Salle salle) {

            this.creneau = creneau;
            this.salle = salle;
        }
    }
}

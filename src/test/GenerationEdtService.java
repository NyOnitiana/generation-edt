
package mg.generation_edt.service;

import mg.generation_edt.model.*;

import java.util.List;

public class GenerationEdtService {

    private final BacktrackingSolver solver;
    private final GenerateurSeances generateurSeances;

    public GenerationEdtService() {
        this.solver = new BacktrackingSolver();
        this.generateurSeances = new GenerateurSeances();
    }

    public boolean generer(
            List<AffectationEnseignement> affectations,
            Groupe groupe,
            List<Salle> salles) {

        List<Seance> seances =
                generateurSeances.generer(affectations, groupe);

        return generer(seances, salles);
    }

    public boolean generer(
            List<Seance> seances,
            List<Salle> salles) {

        if (seances == null || seances.isEmpty()) {
            throw new IllegalArgumentException(
                    "Aucune séance à programmer");
        }

        if (salles == null || salles.isEmpty()) {
            throw new IllegalArgumentException(
                    "Aucune salle disponible");
        }

        return solver.resoudre(seances, salles);
    }

    public List<Seance> genererEtRetourner(
            List<AffectationEnseignement> affectations,
            Groupe groupe,
            List<Salle> salles) {

        List<Seance> seances =
                generateurSeances.generer(affectations, groupe);

        if (salles == null || salles.isEmpty()) {
            throw new IllegalArgumentException(
                    "Aucune salle disponible");
        }

        if (!solver.resoudre(seances, salles)) {
            return List.of();
        }

        return seances;
    }
}

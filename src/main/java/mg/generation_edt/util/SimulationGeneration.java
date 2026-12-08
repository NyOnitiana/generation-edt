
package mg.generation_edt.util;

import mg.generation_edt.model.*;
import mg.generation_edt.service.GenerationEdtService;

import java.util.List;

public class SimulationGeneration {

    public static void main(String[] args) {

        Professeur p1 = new Professeur(1L, "Rakoto", "Jean");
        Professeur p2 = new Professeur(2L, "Rabe", "Marie");
        Professeur p3 = new Professeur(3L, "Andry", "Paul");

        Matiere m1 = new Matiere(1L, "Algorithmique", 120, 2);
        Matiere m2 = new Matiere(2L, "Mathematiques", 90, 2);
        Matiere m3 = new Matiere(3L, "Programmation C", 120, 2);

        Groupe groupe = new Groupe(1L, "L1", 35);

        List<AffectationEnseignement> affectations = List.of(
                new AffectationEnseignement(1L, p1, m1, "L1", 2, 120),
                new AffectationEnseignement(2L, p2, m2, "L1", 2, 90),
                new AffectationEnseignement(3L, p3, m3, "L1", 2, 120)
        );

        List<Salle> salles = List.of(
                new Salle(1L, "A101", 40, TypeSalle.CLASSROOM, true),
                new Salle(2L, "A102", 30, TypeSalle.CLASSROOM, true),
                new Salle(3L, "B201", 50, TypeSalle.CLASSROOM, true),
                new Salle(4L, "LAB01", 25, TypeSalle.COMPUTER_LAB, true),
                new Salle(5L, "LAB02", 30, TypeSalle.COMPUTER_LAB, true),
                new Salle(6L, "AMP01", 100, TypeSalle.AMPHITHEATER, true)
        );

        GenerationEdtService service = new GenerationEdtService();

        List<Seance> seances = service.genererEtRetourner(
                affectations,
                groupe,
                salles
        );

        if (seances.isEmpty()) {
            System.out.println("AUCUNE SOLUTION TROUVEE");
            return;
        }

        System.out.println("\n===== EMPLOI DU TEMPS L1 =====");

        for (Seance seance : seances) {
            System.out.println(
                    seance.getMatiere().getNom()
                            + " | " + seance.getProfesseur().getNomComplet()
                            + " | " + seance.getCreneau().getJour()
                            + " | " + seance.getCreneau().getHeureDebut()
                            + " - " + seance.getCreneau().getHeureFin()
                            + " | Salle : " + seance.getSalle().getNom()
            );
        }
    }
}

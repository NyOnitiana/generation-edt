package mg.generation_edt.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertSame;

import java.time.LocalTime;
import java.util.List;
import java.util.Map;

import org.junit.Test;

import mg.generation_edt.model.AffectationEnseignement;
import mg.generation_edt.model.Classe;
import mg.generation_edt.model.Creneau;
import mg.generation_edt.model.EmploiDuTemps;
import mg.generation_edt.model.JourSemaine;
import mg.generation_edt.model.Matiere;
import mg.generation_edt.model.Professeur;
import mg.generation_edt.model.Salle;
import mg.generation_edt.model.Seance;

public class GenerationEdtServiceTest {

    @Test
    public void genereUnEmploiDuTempsDistinctPourChaqueClasse() {
        Classe classe1 = new Classe(1, "L1MIT", "L1", 30);
        Classe classe2 = new Classe(2, "L2MIT", "L2", 25);

        Professeur professeur1 = new Professeur(1L, "Rakoto", "Jean");
        Professeur professeur2 = new Professeur(2L, "Rabe", "Marie");

        Matiere matiere1 = new Matiere(1L, "Algorithmique", 120, 2);
        Matiere matiere2 = new Matiere(2L, "Programmation", 120, 2);

        List<AffectationEnseignement> affectationsClasse1 = List.of(
                new AffectationEnseignement(
                        1L, professeur1, matiere1, "L1", 2, 120));

        List<AffectationEnseignement> affectationsClasse2 = List.of(
                new AffectationEnseignement(
                        2L, professeur2, matiere2, "L2", 2, 120));

        Map<Integer, List<AffectationEnseignement>> affectationsParClasse = Map.of(
                1, affectationsClasse1,
                2, affectationsClasse2);

        List<Creneau> creneaux = List.of(
                new Creneau(
                        1L, JourSemaine.LUNDI,
                        LocalTime.of(8, 0), LocalTime.of(10, 0)),
                new Creneau(
                        2L, JourSemaine.MARDI,
                        LocalTime.of(10, 0), LocalTime.of(12, 0)));

        List<Salle> salles = List.of(
                new Salle(1L, "A101", 40, true));

        GenerationEdtService service = new GenerationEdtService();

        List<EmploiDuTemps> resultats = service.genererPourClasses(
                List.of(classe1, classe2),
                affectationsParClasse,
                "2026-2027",
                "impair",
                creneaux,
                salles);

        assertEquals(2, resultats.size());
        assertSame(classe1, resultats.get(0).getClasse());
        assertSame(classe2, resultats.get(1).getClasse());

        for (EmploiDuTemps emploi : resultats) {
            assertEquals(2, emploi.getSeances().size());

            for (Seance seance : emploi.getSeances()) {
                assertSame(emploi.getClasse(), seance.getClasse());
                assertNotNull(seance.getCreneau());
                assertNotNull(seance.getSalle());
            }
        }
    }
}
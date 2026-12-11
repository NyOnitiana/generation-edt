package mg.generation_edt.controller.admin;

import java.io.IOException;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import mg.generation_edt.model.AffectationEnseignement;
import mg.generation_edt.model.Classe;
import mg.generation_edt.model.Creneau;
import mg.generation_edt.model.EmploiDuTemps;
import mg.generation_edt.model.JourSemaine;
import mg.generation_edt.model.Matiere;
import mg.generation_edt.model.Professeur;
import mg.generation_edt.model.Salle;
import mg.generation_edt.service.GenerationEdtService;

@WebServlet("/admin/generation-edt")
public class GenerationEdtServlet extends HttpServlet {

    private final GenerationEdtService generationService = new GenerationEdtService();

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        afficher(request, response);
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        Classe classe1 = new Classe(1, "L1MIT", "L1", 30);
        Classe classe2 = new Classe(2, "L2MIT", "L2", 25);

        Professeur professeur1 = new Professeur(1L, "Rakoto", "Jean");
        Professeur professeur2 = new Professeur(2L, "Rabe", "Marie");

        Matiere matiere1 = new Matiere(1L, "Algorithmique", 120, 2);
        Matiere matiere2 = new Matiere(2L, "Programmation", 120, 2);

        Map<Integer, List<AffectationEnseignement>> affectationsParClasse = Map.of(
                1, List.of(new AffectationEnseignement(
                        1L, professeur1, matiere1, "L1", 2, 120)),
                2, List.of(new AffectationEnseignement(
                        2L, professeur2, matiere2, "L2", 2, 120)));

        List<Creneau> creneaux = List.of(
                new Creneau(
                        1L, JourSemaine.LUNDI,
                        LocalTime.of(8, 0), LocalTime.of(10, 0)),
                new Creneau(
                        2L, JourSemaine.MARDI,
                        LocalTime.of(10, 0), LocalTime.of(12, 0)));

        List<Salle> salles = List.of(
                new Salle(1L, "A101", 40, true));

        List<EmploiDuTemps> emploisDuTemps = generationService.genererPourClasses(
                List.of(classe1, classe2),
                affectationsParClasse,
                "2026-2027",
                "impair",
                creneaux,
                salles);

        request.setAttribute("emploisDuTemps", emploisDuTemps);
        request.setAttribute("message", "Génération terminée.");

        afficher(request, response);
    }

    private void afficher(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher(
                "/WEB-INF/views/admin/generation_edt.jsp")
                .forward(request, response);
    }
}
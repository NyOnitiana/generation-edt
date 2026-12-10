
package mg.generation_edt.controller.admin;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import mg.generation_edt.model.*;
import mg.generation_edt.service.GenerationEdtService;

import java.io.IOException;
import java.util.List;

@WebServlet("/admin/generation-edt")
public class GenerationEdtServlet extends HttpServlet {

    private GenerationEdtService generationService;

    @Override
    public void init() throws ServletException {
        generationService = new GenerationEdtService();
    }

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher(
                "/WEB-INF/views/admin/generation_edt.jsp"
        ).forward(request, response);
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        try {
            // 1. Création des données temporaires de simulation

            Professeur p1 =
                    new Professeur(1L, "Rakoto", "Jean");

            Professeur p2 =
                    new Professeur(2L, "Rabe", "Marie");

            Professeur p3 =
                    new Professeur(3L, "Andry", "Paul");

            Matiere m1 =
                    new Matiere(1L, "Algorithmique", 120, 2);

            Matiere m2 =
                    new Matiere(2L, "Mathematiques", 90, 2);

            Matiere m3 =
                    new Matiere(3L, "Programmation C", 120, 2);

            Groupe groupe =
                    new Groupe(1L, "L1", 35);

            List<AffectationEnseignement> affectations = List.of(
                    new AffectationEnseignement(
                            1L, p1, m1, "L1", 2, 120),

                    new AffectationEnseignement(
                            2L, p2, m2, "L1", 2, 90),

                    new AffectationEnseignement(
                            3L, p3, m3, "L1", 2, 120)
            );

            List<Salle> salles = List.of(
                    new Salle(1L, "A101", 40,
                            TypeSalle.CLASSROOM, true),

                    new Salle(2L, "A102", 30,
                            TypeSalle.CLASSROOM, true),

                    new Salle(3L, "B201", 50,
                            TypeSalle.CLASSROOM, true),

                    new Salle(4L, "LAB01", 25,
                            TypeSalle.COMPUTER_LAB, true),

                    new Salle(5L, "LAB02", 30,
                            TypeSalle.COMPUTER_LAB, true),

                    new Salle(6L, "AMP01", 100,
                            TypeSalle.AMPHITHEATER, true)
            );

            // 2. Lancer la génération

            List<Seance> seances =
                    generationService.genererEtRetourner(
                            affectations,
                            groupe,
                            salles
                    );

            // 3. Transmettre le résultat à la JSP

            if (seances.isEmpty()) {
                request.setAttribute(
                        "message",
                        "Aucune solution valide trouvée."
                );
            } else {
                request.setAttribute(
                        "message",
                        "Emploi du temps généré avec succès."
                );

                request.setAttribute("seances", seances);
                request.setAttribute("groupe", groupe);
            }

        } catch (Exception e) {

            getServletContext().log(
                    "Erreur pendant la génération de l'emploi du temps",
                    e
            );

            request.setAttribute(
                    "message",
                    "Une erreur est survenue pendant la génération."
            );
        }

        request.getRequestDispatcher(
                "/WEB-INF/views/admin/generation_edt.jsp"
        ).forward(request, response);
    }
}

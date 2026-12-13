
package mg.generation_edt.controller.admin;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import mg.generation_edt.dao.semestre.ISemestreDAO;
import mg.generation_edt.dao.semestre.SemestreDAOImpl;
import mg.generation_edt.model.Semestre;
import mg.generation_edt.model.TypeSemestre;

@WebServlet(urlPatterns = {
        "/admin/semestres",
        "/admin/semestres/ajouter",
        "/admin/semestres/modifier",
        "/admin/semestres/supprimer"
})
public class SemestreServlet extends HttpServlet {

    private ISemestreDAO semestreDAO;

    @Override
    public void init() {
        semestreDAO = new SemestreDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String path = request.getServletPath();

        try {

            if ("/admin/semestres".equals(path)) {
                lister(request, response);
                return;
            }

            if ("/admin/semestres/ajouter".equals(path)) {
                request.getRequestDispatcher(
                        "/WEB-INF/views/admin/semestres/formulaire.jsp"
                ).forward(request, response);
                return;
            }

            if ("/admin/semestres/modifier".equals(path)) {

                Long id = Long.parseLong(request.getParameter("id"));

                Optional<Semestre> resultat = semestreDAO.findById(id);

                if (resultat.isEmpty()) {
                    response.sendRedirect(
                            request.getContextPath() + "/admin/semestres"
                    );
                    return;
                }

                request.setAttribute("semestre", resultat.get());

                request.getRequestDispatcher(
                        "/WEB-INF/views/admin/semestres/formulaire.jsp"
                ).forward(request, response);

                return;
            }

            response.sendError(HttpServletResponse.SC_NOT_FOUND);

        } catch (Exception e) {

            request.setAttribute("erreur", e.getMessage());

            request.getRequestDispatcher(
                    "/WEB-INF/views/admin/semestres/liste.jsp"
            ).forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String path = request.getServletPath();

        try {

            if ("/admin/semestres/ajouter".equals(path)) {

                Semestre semestre = lireSemestre(request);

                semestreDAO.insert(semestre);

                response.sendRedirect(
                        request.getContextPath() + "/admin/semestres"
                );

                return;
            }

            if ("/admin/semestres/modifier".equals(path)) {

                Long id = Long.parseLong(request.getParameter("id"));

                Semestre semestre = lireSemestre(request, id);

                boolean modifie = semestreDAO.update(semestre);

                if (!modifie) {
                    throw new Exception("Aucun semestre n'a été modifié.");
                }

                response.sendRedirect(
                        request.getContextPath() + "/admin/semestres"
                );

                return;
            }

            if ("/admin/semestres/supprimer".equals(path)) {

                Long id = Long.parseLong(request.getParameter("id"));

                boolean supprime = semestreDAO.delete(id);

                if (!supprime) {
                    throw new Exception("Aucun semestre n'a été supprimé.");
                }

                response.sendRedirect(
                        request.getContextPath() + "/admin/semestres"
                );

                return;
            }

            response.sendError(HttpServletResponse.SC_NOT_FOUND);

        } catch (Exception e) {

            request.setAttribute("erreur", e.getMessage());

            request.getRequestDispatcher(
                    "/WEB-INF/views/admin/semestres/formulaire.jsp"
            ).forward(request, response);
        }
    }

    // Afficher la liste des semestres
    private void lister(HttpServletRequest request,
                        HttpServletResponse response)
            throws Exception {

        String type = request.getParameter("type");

        List<Semestre> semestres;

        if (type == null || type.isBlank()) {

            semestres = semestreDAO.findAll();

        } else {

            TypeSemestre typeSemestre =
                    TypeSemestre.valueOf(type.toUpperCase());

            semestres = semestreDAO.findByType(typeSemestre);
        }

        request.setAttribute("semestres", semestres);

        request.getRequestDispatcher(
                "/WEB-INF/views/admin/semestres/liste.jsp"
        ).forward(request, response);
    }

    // Lire les informations du formulaire pour un nouvel ajout
    private Semestre lireSemestre(HttpServletRequest request) {

        String nom = request.getParameter("nom");

        TypeSemestre type = TypeSemestre.valueOf(nom.toUpperCase());

        LocalDate dateDebut =
                LocalDate.parse(request.getParameter("dateDebut"));

        LocalDate dateFin =
                LocalDate.parse(request.getParameter("dateFin"));

        return new Semestre(null, type, dateDebut, dateFin);
    }

    // Lire les informations du formulaire pour une modification
    private Semestre lireSemestre(HttpServletRequest request, Long id) {

        String nom = request.getParameter("nom");

        TypeSemestre type = TypeSemestre.valueOf(nom.toUpperCase());

        LocalDate dateDebut =
                LocalDate.parse(request.getParameter("dateDebut"));

        LocalDate dateFin =
                LocalDate.parse(request.getParameter("dateFin"));

        return new Semestre(id, type, dateDebut, dateFin);
    }
}

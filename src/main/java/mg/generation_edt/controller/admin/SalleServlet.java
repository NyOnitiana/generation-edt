package mg.generation_edt.controller.admin;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import mg.generation_edt.dao.salle.ISalleDAO;
import mg.generation_edt.dao.salle.SalleDAOImpl;
import mg.generation_edt.model.Salle;

@WebServlet(urlPatterns = {
    "/admin/salles",
    "/admin/salles/ajouter",
    "/admin/salles/modifier",
    "/admin/salles/supprimer",
    "/admin/salles/disponibles"
})
public class SalleServlet extends HttpServlet {

    private ISalleDAO salleDAO;

    @Override
    public void init() {
        salleDAO = new SalleDAOImpl();
    }
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    String path = request.getServletPath();

    try {
        // Afficher toutes les salles
        if ("/admin/salles".equals(path)) {
            List<Salle> salles = salleDAO.findAll();

            request.setAttribute("salles", salles);
            request.getRequestDispatcher(
                "/WEB-INF/views/admin/salles/liste.jsp"
            ).forward(request, response);
            return;
        }
        
        // Afficher uniquement les salles disponibles
        if ("/admin/salles/disponibles".equals(path)) {
            List<Salle> salles = salleDAO.findAllDisponibles();

            request.setAttribute("salles", salles);
            request.getRequestDispatcher(
                "/WEB-INF/views/admin/salles/liste.jsp"
            ).forward(request, response);
            return;
        }

        // Afficher le formulaire d'ajout
        if ("/admin/salles/ajouter".equals(path)) {
            request.getRequestDispatcher(
                "/WEB-INF/views/admin/salles/formulaire.jsp"
            ).forward(request, response);
            return;
        }

        // Afficher le formulaire de modification
        if ("/admin/salles/modifier".equals(path)) {
            Long id = Long.parseLong(request.getParameter("id"));

            Optional<Salle> salle = salleDAO.findById(id);

            if (salle.isEmpty()) {
                response.sendRedirect(request.getContextPath() + "/admin/salles");
                return;
            }

            request.setAttribute("salle", salle.get());

            request.getRequestDispatcher(
                "/WEB-INF/views/admin/salles/formulaire.jsp"
            ).forward(request, response);
            return;
        }

        response.sendError(HttpServletResponse.SC_NOT_FOUND);

    } catch (Exception e) {
        throw new ServletException("Erreur lors de l'affichage des salles", e);
    }
  }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    request.setCharacterEncoding("UTF-8");

    String path = request.getServletPath();

    try {

        // Ajouter une salle
        if ("/admin/salles/ajouter".equals(path)) {

            Salle salle = lireSalle(request);

            salleDAO.insert(salle);

            response.sendRedirect(request.getContextPath() + "/admin/salles");
            return;
        }

        // Modifier une salle
        if ("/admin/salles/modifier".equals(path)) {

            Long id = Long.parseLong(request.getParameter("id"));

            Salle salle = lireSalle(request);
            salle.setIdSalle(id.intValue());

            salleDAO.update(salle);

            response.sendRedirect(request.getContextPath() + "/admin/salles");
            return;
        }

        // Supprimer une salle
        if ("/admin/salles/supprimer".equals(path)) {

            Long id = Long.parseLong(request.getParameter("id"));

            salleDAO.delete(id);

            response.sendRedirect(request.getContextPath() + "/admin/salles");
            return;
        }

        response.sendError(HttpServletResponse.SC_NOT_FOUND);

    } catch (Exception e) {

        request.setAttribute("erreur", e.getMessage());

        request.getRequestDispatcher(
            "/WEB-INF/views/admin/salles/formulaire.jsp"
        ).forward(request, response);
    }
  }
    private Salle lireSalle(HttpServletRequest request) {

    String nom = request.getParameter("nom");
    String capaciteParam = request.getParameter("capacite");
    String statut = request.getParameter("statut");

    if (nom == null || nom.isBlank()) {
        throw new IllegalArgumentException("Le nom de la salle est obligatoire.");
    }

    nom = nom.trim();

    if (nom.length() > 100) {
    throw new IllegalArgumentException(
        "Le nom de la salle ne doit pas dépasser 100 caractères."
    );
    }

    if (capaciteParam == null || capaciteParam.isBlank()) {
        throw new IllegalArgumentException("La capacité est obligatoire.");
    }

    int capacite;

    try {
        capacite = Integer.parseInt(capaciteParam);
    }  catch (NumberFormatException e) {
         throw new IllegalArgumentException(
              "La capacité doit être un nombre entier."
       );
    }

    if (capacite <= 0) {
        throw new IllegalArgumentException("La capacité doit être supérieure à zéro.");
    }

    Salle salle = new Salle(null, nom, capacite, true);
    salle.setStatut(statut);

    return salle;
}
}
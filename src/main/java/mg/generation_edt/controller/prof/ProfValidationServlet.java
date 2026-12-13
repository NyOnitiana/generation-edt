package mg.generation_edt.controller.prof;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import mg.generation_edt.dao.ISeanceDAO;
import mg.generation_edt.dao.SeanceDAOImpl;

@WebServlet("/prof/valider-seance")
public class ProfValidationServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // Vérifier l'existence de la session
        if (session == null) {
            response.sendRedirect(request.getContextPath() + "/UIDauth");
            return;
        }

        // Récupérer les informations du compte connecté
        String identifiant = (String) session.getAttribute("identifiant");
        String role = (String) session.getAttribute("role");

        // Vérifier l'identité et le rôle
        if (identifiant == null || !"PROF".equals(role)) {
            session.invalidate();
            response.sendRedirect(request.getContextPath() + "/UIDauth");
            return;
        }

        // Récupérer les paramètres du formulaire
        String idSeanceParam = request.getParameter("idSeance");
        String action = request.getParameter("action");

        try {
            int idSeance = Integer.parseInt(idSeanceParam);

            String statut;

            if ("accepter".equals(action)) {
                statut = "ACCEPTEE";
            } else if ("refuser".equals(action)) {
                statut = "REFUSEE";
            } else {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                        "Action invalide.");
                return;
            }

            ISeanceDAO seanceDAO = new SeanceDAOImpl();

            boolean modifie = seanceDAO.updateStatutProf(
                    idSeance, identifiant, statut);

            if (modifie) {
                session.setAttribute("messageValidation",
                        "Le statut de la séance a été mis à jour.");
            } else {
                session.setAttribute("messageValidation",
                        "La séance n'a pas pu être modifiée. Elle est peut-être déjà traitée.");
            }

        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "Identifiant de séance invalide.");
            return;

        } catch (SQLException e) {
            throw new ServletException(
                    "Erreur lors de la validation de la séance.", e);
        }

        // Redirection vers le tableau de bord
        response.sendRedirect(request.getContextPath() + "/prof");
    }
}


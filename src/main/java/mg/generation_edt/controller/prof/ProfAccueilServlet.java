package mg.generation_edt.controller.prof;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import mg.generation_edt.dao.ISeanceDAO;
import mg.generation_edt.dao.SeanceDAOImpl;
import mg.generation_edt.model.Seance;

@WebServlet("/prof")
public class ProfAccueilServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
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

        // Transmettre l'identifiant du professeur à la vue
        request.setAttribute("identifiantProf", identifiant);

        // Récupérer les séances du professeur connecté
        try {
            ISeanceDAO seanceDAO = new SeanceDAOImpl();

            List<Seance> seances = seanceDAO.findByProf(identifiant);

            request.setAttribute("seances", seances);

        } catch (SQLException e) {
            throw new ServletException(
                "Erreur lors de la récupération des séances du professeur.", e
            );
        }

        // Afficher le tableau de bord
        request.getRequestDispatcher("/WEB-INF/views/prof/Accueil.jsp")
               .forward(request, response);
    }
}
package mg.generation_edt.controller.prof;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import mg.generation_edt.dao.EdtTmpDAOimpl;
import mg.generation_edt.dao.IEdtTmpDAO;
import mg.generation_edt.dao.ISeanceDAO;
import mg.generation_edt.dao.SeanceDAOImpl;
import mg.generation_edt.model.Seance;

@WebServlet("/indispo")
public class IndispoServlet extends HttpServlet
{
    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException
    {
        // Seul un professeur connecté peut déclarer une indisponibilité.
        HttpSession session = request.getSession(false);
        if (session == null || !"PROF".equals(session.getAttribute("role")) || session.getAttribute("identifiant") == null)
        {
            response.sendRedirect(request.getContextPath() + "/UIDauth");
            return;
        }

        String identifiant = (String) session.getAttribute("identifiant");
        // Récupère les identifiants des séances sélectionnées dans la requête.
        String[] idsSeances = request.getParameterValues("idSeance");

        List<Seance> seancesDemandees = new ArrayList<>();
        try
        {
            for (String idSeance : idsSeances)
            {
                int id = Integer.parseInt(idSeance);
                if (id <= 0)
                {
                    response.sendError(HttpServletResponse.SC_BAD_REQUEST,"Identifiant de séance invalide.");
                    return;
                }

                // Le DAO a besoin d'un objet Seance pour modifier son statut.
                Seance seance = new Seance();
                seance.setIdSeance(id);
                seancesDemandees.add(seance);
            }
        }
        catch (NumberFormatException exception)
        {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST,"Identifiant de séance invalide.");
            return;
        }

        ISeanceDAO seanceDAO = new SeanceDAOImpl();
        IEdtTmpDAO edtTmpDAO = new EdtTmpDAOimpl();

        try
        {
            List<Seance> seancesProf = seanceDAO.findByProf(identifiant);
            // Initialise EDT_TMP avec toutes les séances du professeur, marquées "prise".
            edtTmpDAO.vider();
            edtTmpDAO.ajoute(seancesProf);

            // Libère uniquement les séances que le professeur a sélectionnées.
            for (Seance seance : seancesDemandees)
            {
                edtTmpDAO.changeStatut(seance, "libre");
            }

            session.setAttribute("messageValidation","Les séances sélectionnées ont été signalées indisponibles.");
        }
        catch (SQLException exception)
        {
            throw new ServletException("Erreur lors de l'enregistrement de l'indisponibilité.",exception);
        }

        response.sendRedirect(request.getContextPath() + "/prof");
    }
}
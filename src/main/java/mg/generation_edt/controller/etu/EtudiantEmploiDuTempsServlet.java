package mg.generation_edt.controller.etu;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Optional;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import mg.generation_edt.dao.emploiDuTemps.EmploiDuTempsDAOImpl;
import mg.generation_edt.dao.emploiDuTemps.IEmploiDuTempsDAO;
import mg.generation_edt.dao.etudiant.EtudiantDAOImpl;
import mg.generation_edt.dao.etudiant.IEtudiantDAO;
import mg.generation_edt.model.Etudiant;

@WebServlet("/etu/emploi-du-temps")
public class EtudiantEmploiDuTempsServlet extends HttpServlet
{
    private IEtudiantDAO etudiantDAO;
    private IEmploiDuTempsDAO emploiDuTempsDAO;

    @Override
    public void init()
    {
        etudiantDAO = new EtudiantDAOImpl();
        emploiDuTempsDAO = new EmploiDuTempsDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException
    {
        HttpSession session = request.getSession(false);

        if (session == null)
        {
            response.sendRedirect(request.getContextPath() + "/UIDauth");
            return;
        }

        String identifiant = (String) session.getAttribute("identifiant");

        try
        {
            Optional<Etudiant> resultat = etudiantDAO.findDetailsById(identifiant);

            if (resultat.isEmpty())
            {
                session.invalidate();
                response.sendRedirect(request.getContextPath() + "/UIDauth");
                return;
            }

            Etudiant etudiant = resultat.get();
            request.setAttribute("etudiant", etudiant);
            request.setAttribute("emploisDuTemps",
                    emploiDuTempsDAO.findValidesParClasse(etudiant.getIdClasse()));

            request.getRequestDispatcher("/WEB-INF/views/etu/EmploiDuTemps.jsp")
                    .forward(request, response);
        }
        catch (SQLException e)
        {
            throw new ServletException("Erreur lors du chargement de l'emploi du temps.", e);
        }
    }
}

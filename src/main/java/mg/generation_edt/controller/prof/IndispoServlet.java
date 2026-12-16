package mg.generation_edt.controller.prof;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Optional;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import mg.generation_edt.dao.IProfDAO;
import mg.generation_edt.dao.ProfDAOImpl;
import mg.generation_edt.model.IProfesseur;
import mg.generation_edt.model.Indispo;
import mg.generation_edt.model.ProfeseurImpl;
@WebServlet("/indispo")
public class IndispoServlet extends HttpServlet
{
    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException
    {
        IProfDAO profDAO = new ProfDAOImpl();
        Indispo indispo = new Indispo();
        HttpSession session = request.getSession(false);

        try
        {
            //recupère le professeur (en cours) correspondant a l'ID dans le session
            Optional<IProfesseur> opt = profDAO.findById((String)session.getAttribute("pendingIdentifiant"));
            //Definie un professeur par defaut si opt est vide()
            IProfesseur prof = opt.orElse(new ProfeseurImpl("", "", "", "", ""));
            indispo.setProf(prof);
            
        }
        catch(SQLException sqlexeption)
        {
            sqlexeption.printStackTrace();
        }
    }
}
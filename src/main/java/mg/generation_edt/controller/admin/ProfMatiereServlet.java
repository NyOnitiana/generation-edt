package mg.generation_edt.controller.admin;

import java.io.IOException;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.UUID;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import mg.generation_edt.dao.IProfDAO;
import mg.generation_edt.dao.ProfDAOImpl;
import mg.generation_edt.dao.professeur.IProfMatiereDAO;
import mg.generation_edt.dao.professeur.ProfMatiereDAOImpl;
import mg.generation_edt.model.IProfesseur;
import mg.generation_edt.model.ProfeseurImpl;

@WebServlet("/admin/professeurs")
public class ProfMatiereServlet extends HttpServlet
{
    private IProfDAO profDAO;
    private IProfMatiereDAO profMatiereDAO;

    @Override
    public void init()
    {
        profDAO = new ProfDAOImpl();
        profMatiereDAO = new ProfMatiereDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        String ok = request.getParameter("ok");
        if ("associer".equals(ok)) request.setAttribute("message", "Association enregistrée.");
        if ("ajouter".equals(ok)) request.setAttribute("message", "Professeur ajouté. Son identifiant figure dans la liste.");
        if ("modifier".equals(ok)) request.setAttribute("message", "Professeur modifié.");
        if ("supprimer".equals(ok)) request.setAttribute("message", "Professeur supprimé.");

        String idProf = request.getParameter("modifier");
        if (idProf != null)
        {
            try
            {
                profDAO.findById(idProf).ifPresent(p -> request.setAttribute("professeurEnEdition", p));
            }
            catch (SQLException e)
            {
                getServletContext().log("Erreur lors de la lecture du professeur", e);
                request.setAttribute("erreur", "Erreur de base de données.");
            }
        }

        afficher(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");
        if (action == null) action = "";

        try
        {
            switch (action)
            {
                case "ajouter" ->
                {
                    String motDePasse = request.getParameter("motDePasse");
                    if (motDePasse == null || motDePasse.isBlank())
                    {
                        throw new IllegalArgumentException("Le mot de passe est obligatoire.");
                    }
                    String id = "PROF-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
                    // Mot de passe non haché : LoginServlet compare le texte tel quel
                    profDAO.insert(lireProfesseur(request, id, motDePasse), motDePasse);
                }
                case "modifier" -> profDAO.update(lireProfesseur(request, request.getParameter("idProf"), null));
                case "supprimer" -> profDAO.delete(request.getParameter("idProf"));
                case "associer" -> profMatiereDAO.associer(request.getParameter("idProf"),
                        Integer.parseInt(request.getParameter("idMatiere")));
                default -> throw new IllegalArgumentException("Action inconnue.");
            }
            response.sendRedirect(request.getContextPath() + "/admin/professeurs?ok=" + action);
            return;
        }
        catch (NumberFormatException e)
        {
            request.setAttribute("erreur", "Veuillez choisir une matière.");
        }
        catch (IllegalArgumentException e)
        {
            request.setAttribute("erreur", e.getMessage());
        }
        catch (SQLIntegrityConstraintViolationException e)
        {
            request.setAttribute("erreur", "Opération impossible : doublon (email ou association) ou professeur utilisé dans des séances.");
        }
        catch (SQLException e)
        {
            getServletContext().log("Erreur de base de données", e);
            request.setAttribute("erreur", "Erreur de base de données.");
        }

        afficher(request, response);
    }

    private IProfesseur lireProfesseur(HttpServletRequest request, String id, String motDePasse)
    {
        String nom = request.getParameter("nom");
        String prenom = request.getParameter("prenom");
        String email = request.getParameter("email");

        if (nom == null || nom.isBlank() || prenom == null || prenom.isBlank() || email == null || email.isBlank())
        {
            throw new IllegalArgumentException("Nom, prénom et email sont obligatoires.");
        }

        return new ProfeseurImpl(id, nom.trim(), prenom.trim(), email.trim(), motDePasse);
    }

    private void afficher(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        try
        {
            request.setAttribute("professeurs", profDAO.findAll());
            request.setAttribute("matieres", profMatiereDAO.listerMatieres());
            request.setAttribute("associations", profMatiereDAO.listerAssociations());
        }
        catch (SQLException e)
        {
            getServletContext().log("Erreur lors du chargement des professeurs", e);
            request.setAttribute("erreur", "Impossible de lire la base de données.");
        }

        request.getRequestDispatcher("/WEB-INF/views/admin/Professeur.jsp").forward(request, response);
    }
}
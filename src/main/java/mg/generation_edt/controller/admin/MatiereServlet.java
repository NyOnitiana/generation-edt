package mg.generation_edt.controller.admin;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import mg.generation_edt.dao.matiere.IMatiereDAO;
import mg.generation_edt.dao.matiere.MatiereDAOImpl;
import mg.generation_edt.exception.MatiereException;
import mg.generation_edt.model.matiere.IMatiere;
import mg.generation_edt.model.matiere.MatiereImpl;

@WebServlet(urlPatterns = {
        "/admin/matieres",
        "/admin/matieres/ajouter",
        "/admin/matieres/modifier",
        "/admin/matieres/supprimer"
})
public class MatiereServlet extends HttpServlet
{
    private IMatiereDAO matiereDAO;

    @Override
    public void init()
    {
        matiereDAO = new MatiereDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        String path = request.getServletPath();

        try
        {
            if ("/admin/matieres".equals(path))
            {
                lister(request, response);
                return;
            }

            if ("/admin/matieres/ajouter".equals(path))
            {
                request.getRequestDispatcher("/WEB-INF/views/admin/matieres/formulaire.jsp").forward(request, response);
                return;
            }

            if ("/admin/matieres/modifier".equals(path))
            {
                int id = Integer.parseInt(request.getParameter("id"));
                IMatiere matiere = trouverParId(id);

                if (matiere == null)
                {
                    response.sendRedirect(request.getContextPath() + "/admin/matieres");
                    return;
                }

                request.setAttribute("matiere", matiere);
                request.getRequestDispatcher("/WEB-INF/views/admin/matieres/formulaire.jsp").forward(request, response);
                return;
            }

            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
        catch (Exception e)
        {
            request.setAttribute("erreur", e.getMessage());
            request.getRequestDispatcher("/WEB-INF/views/admin/matieres/liste.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        String path = request.getServletPath();

        try
        {
            if ("/admin/matieres/ajouter".equals(path))
            {
                IMatiere matiere = lireMatiere(request);
                matiereDAO.ajouter(matiere);
                response.sendRedirect(request.getContextPath() + "/admin/matieres");
                return;
            }

            if ("/admin/matieres/modifier".equals(path))
            {
                IMatiere matiere = lireMatiere(request);
                matiere.setId(Integer.parseInt(request.getParameter("id")));
                matiereDAO.modifier(matiere);
                response.sendRedirect(request.getContextPath() + "/admin/matieres");
                return;
            }

            if ("/admin/matieres/supprimer".equals(path))
            {
                int id = Integer.parseInt(request.getParameter("id"));
                matiereDAO.supprimer(id);
                response.sendRedirect(request.getContextPath() + "/admin/matieres");
                return;
            }

            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
        catch (Exception e)
        {
            request.setAttribute("erreur", e.getMessage());
            request.getRequestDispatcher("/WEB-INF/views/admin/matieres/formulaire.jsp").forward(request, response);
        }
    }

    private void lister(HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        String r = request.getParameter("r");
        List<IMatiere> matieres;

        if (r == null || r.isBlank())
        {
            matieres = matiereDAO.afficher();
        }
        else
        {
            matieres = matiereDAO.rechercher(r);
        }

        request.setAttribute("matieres", matieres);
        request.getRequestDispatcher("/WEB-INF/views/admin/matieres/liste.jsp").forward(request, response);
    }

    private IMatiere lireMatiere(HttpServletRequest request) throws MatiereException
    {
        String nom = request.getParameter("nom");
        int credit = Integer.parseInt(request.getParameter("credit"));
        String niveau = request.getParameter("niveau");
        String classe = request.getParameter("classe");
        String semestre = request.getParameter("semestre");

        return new MatiereImpl(nom, credit, niveau, classe, semestre);
    }

    private IMatiere trouverParId(int id) throws Exception
    {
        for (IMatiere matiere : matiereDAO.afficher())
        {
            if (matiere.getId() == id)
            {
                return matiere;
            }
        }
        return null;
    }
}
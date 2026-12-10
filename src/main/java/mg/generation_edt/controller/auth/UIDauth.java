package mg.generation_edt.controller.auth;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import mg.generation_edt.dao.AuthentificationDAO;

@WebServlet("/UIDauth")
public class UIDauth extends HttpServlet {

    private AuthentificationDAO authDAO;

    @Override
    public void init() throws ServletException {
        authDAO = new AuthentificationDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/common/UIDauth.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{

        String uid = request.getParameter("uid");
        if(uid == null || uid.trim().isEmpty()) {
            request.setAttribute("erreur", "Veuillez saisir votre UID");
            doGet(request, response);

            return;
        }

        uid = uid.trim();

        try {
            //Verify Student
            if(authDAO.existeEtudiant(uid)) {
                
                HttpSession session = request.getSession();

                session.setAttribute("identifiant", uid);
                session.setAttribute("role", "ETUDIANT");

                request.getRequestDispatcher("/WEB-INF/views/etu/etu.jsp").forward(request, response);
            }
            //Verify professor
            else if(authDAO.existeProf(uid)) {

                HttpSession session = request.getSession();

                session.setAttribute("pendingIdentifiant", uid);
                session.setAttribute("pendingRole", "PROF");

                request.getRequestDispatcher("/WEB-INF/views/auth/MDPauth.jsp").forward(request, response);
            }
            //Verify admin
            else if(authDAO.existeAdmin(uid)) {

                HttpSession session = request.getSession();

                session.setAttribute("pendingIdentifiant", uid);
                session.setAttribute("pendingRole", "ADMIN");

                request.getRequestDispatcher("/WEB-INF/views/auth/MDPauth.jsp").forward(request, response);                
            }
            //No match
            else
            {
                request.setAttribute("erreur", "UID incorrect");
                doGet(request, response);
            }
        } catch(SQLException e) {
            getServletContext().log("Erreur lors de la recherche de l'utilisateur");

            request.setAttribute("erreur", "Une erreur est survenue. Veuillez reessayer.");
            doGet(request, response);
        }
    }
}

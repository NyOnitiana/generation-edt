package mg.generation_edt.controller.auth;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Optional;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import mg.generation_edt.model.UIDidentify;
import mg.generation_edt.model.IAdmin;
import mg.generation_edt.model.IEtudiant;
import mg.generation_edt.model.IProfesseur;
import mg.generation_edt.model.Admin;
import mg.generation_edt.model.Professeur;
import mg.generation_edt.model.Etudiant;

@WebServlet("/UIDauth")
public class UIDauth extends HttpServlet {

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
            Optional<IProfesseur> prof;
            prof = UIDidentify.existeProf(uid);
            //Verify Student
            if(UIDidentify.existeEtudiant(uid)) {
                
                HttpSession session = request.getSession();

                session.setAttribute("identifiant", uid);
                session.setAttribute("role", "ETUDIANT");

                request.getRequestDispatcher("/WEB-INF/views/etu/etu.jsp").forward(request, response);
            }
            //Verify professor
            else if(!prof.isEmpty()) {

                HttpSession session = request.getSession();
                session.setAttribute("BDpass", prof.get().getPassword());
                session.setAttribute("pendingIdentifiant", uid);
                session.setAttribute("pendingRole", "PROF");

                request.getRequestDispatcher("/WEB-INF/views/common/MDPauth.jsp").forward(request, response);
            }
            //Verify admin
            else if(!UIDidentify.existeAdmin(uid).isEmpty()) {

                HttpSession session = request.getSession();

                session.setAttribute("BDpass", UIDidentify.existeAdmin(uid).get().getMdpHashe());
                session.setAttribute("pendingIdentifiant", uid);
                session.setAttribute("pendingRole", "ADMIN");

                request.getRequestDispatcher(
                        "/WEB-INF/views/common/MDPauth.jsp").forward(request, response);
            }
            //No match
            else
            {
                request.setAttribute("erreur", "UID incorrect");
                doGet(request, response);
            }
        } catch(SQLException e) {
            getServletContext().log("Erreur lors de la recherche de l'utilisateur", e);

            request.setAttribute("erreur", "Une erreur est survenue. Veuillez reessayer." + e);
            doGet(request, response);
        }
    }
}

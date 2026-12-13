package mg.generation_edt.controller.auth;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        // recuperer la session
        HttpSession session = request.getSession(false);

        if (session == null) {
            response.sendRedirect(request.getContextPath() + "/UIDauth");

            return;
        }

        // recuperer les infos relatives a la session stocke temp par UIDauth.java
        String identifiant = (String) session.getAttribute("pendingIdentifiant");
        String role = (String) session.getAttribute("pendingRole");     
        String BDpass = (String) session.getAttribute("BDpass");
        String password = request.getParameter("password");

        if ((identifiant == null || role == null || (!"PROF".equals(role) && !"ADMIN".equals(role)))) {
            session.invalidate();
            response.sendRedirect(request.getContextPath() + "/UIDauth");

            return;
        }

        if (password == null || password.isBlank()) {
            request.setAttribute("erreur", "Veuillez saisir votre mot de passe");
            request.getRequestDispatcher("/WEB-INF/views/common/MDPauth.jsp").forward(request, response);

            return;
        }
        boolean validate;
        // verifier mdp avec AuthentificatonDAO
            validate = BDpass.equals(password);
            if (validate) {
                request.changeSessionId();

                session.setAttribute("identifiant", identifiant);
                session.setAttribute("role", role);

                session.removeAttribute("pendingIdentifiant");
                session.removeAttribute("pendingRole");

                if ("PROF".equals(role)) {
                    response.sendRedirect(request.getContextPath() + "/prof");
                } else {
                    response.sendRedirect(request.getContextPath() + "/admin");
                }
            } else {
                request.setAttribute("erreur", "Mot de passe incorrect");
                //request.getRequestDispatcher("/WEB-INF/views/common/MDPauth.jsp").forward(request, response);

            }

    }
}

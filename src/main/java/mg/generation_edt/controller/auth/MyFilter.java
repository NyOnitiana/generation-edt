package mg.generation_edt.controller.auth;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebFilter("/*")
public class MyFilter implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;

        String path = request.getRequestURI().substring(request.getContextPath().length());
        
        //fichier public soit fichiers qui passent auto le filtre
        boolean publique = path.equals("")
                || path.equals("/")
                || path.equals("/index.jsp")
                || path.equals("/UIDauth")
                || path.startsWith("/assets"); 

        if(publique)
        {
            chain.doFilter(req, res );
            return;
        }
        HttpSession session = request.getSession(false);
        
        boolean validUID = session != null && session.getAttribute("identifiant") != null;
        
        //permetre l'access au MDPauth.jsp aux admins ou profs
        boolean loginaccess = session != null && session.getAttribute("pendingIdentifiant") != null;
        if(path.equals("/login") && loginaccess)
        {
            chain.doFilter(req, res);
            return ;
        }

        //verifier si connecte en considerant son role(ADMIN, ETU, PROF)
        String role = (session == null) ? null : (String) session.getAttribute("role");
        boolean connecte = session != null && session.getAttribute("identifiant") != null && role != null;

        if(!connecte) {
            response.sendRedirect(request.getContextPath() + "/UIDauth");
            return;
        }

        //limitation des pages accessible  par role
        boolean autorised = true;
        if(path.startsWith("/etu"))
        {
            autorised = role.equals("ETUDIANT");

        }
        else if(path.startsWith("/prof"))
        {
            autorised = role.equals("PROF");
        }
        else if(path.startsWith("/admin"))
        {
            autorised = role.equals("ADMIN");
        }

        if (autorised) {
            chain.doFilter(req, res);
        }
        else{
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
        }

    }
}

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


        HttpSession session = request.getSession(false);
        
        boolean validUID = session != null && (session.getAttribute("identifiant") != null || session.getAttribute("pendingIdentifiant") != null);
        
        if(publique || validUID){
            chain.doFilter(req, res);
        }
        else{
            response.sendRedirect(request.getContextPath() + "/UIDauth");
        }
        System.out.println("Requête reçue : " + request.getRequestURI());

    }
}

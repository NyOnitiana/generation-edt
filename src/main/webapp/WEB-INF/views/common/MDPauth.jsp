<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8" %>

    <% String role=(String) session.getAttribute("pendingRole"); String identifiant=(String)
        session.getAttribute("pendingIdentifiant"); if(role==null || identifiant==null || (!"PROF".equals(role) &&
        !"ADMIN".equals(role))) { response.sendRedirect(request.getContextPath() + "/UIDauth" ); return; } String
        bienvenue="PROF" .equals(role) ? "Bienvenue Professeur !" : "Bienvenue Administrateur !" ; %>

        <!DOCTYPE html>

        <html lang="fr">

        <head>
            <meta charset="UTF-8">
            <title>Authentification - MDP</title>
        </head>

        <body>
            <main>
                <h1>EMPLOI DU TEMPS UNIVERSITAIRE</h1>
                <h3>
                    <%= bienvenue %>
                </h3>
                <p>Identifiant: <%= identifiant%>
                </p>
                <% if (request.getAttribute("erreur") !=null) { %>
                    <p style="color: red;">
                        <%= request.getAttribute("erreur") %>
                    </p>
                <% } %>

                <form action="${pageContext.request.contextPath}/login" method="post">
                    <label for="password">Mot de passe: </label>
                    <input type="password"
                           id="password"
                           name="password"
                           placeholder="Entrez mot de passe"
                           required
                    >

                    <button type="submit">Se connecter</button>
                </form>
            </main>
        </body>

        </html>
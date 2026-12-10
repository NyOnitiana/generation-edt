<%@ page contentType="text/html;charset=UTF-8 langage=java" %>
    <!DOCTYPE html>
    <html lang="fr">

    <head>
        <meta charset="UTF-8">
        <title>Connexion</title>
    </head>

    <body>
        <h2>Connexion</h2>
        <%-- Affichage des erreurs--%>
            <% if (request.getAttribute("erreur") !=null) { %>
                <p style="color:red;">
                    <% request.getAttribute("erreur") %>
                </p>
            <% } %>
            <form action = "${pageContext.request.contextPath}/UIDauth" method="post">

                <label for "uid">Votre UID:</label>
                <input type="text"
                        id="uid"
                        name="uid"
                        placeholder="Entrez votre uid"
                        required
                >

                <button type="submit">Continuer</button>
            </form>
    </body>

    </html>
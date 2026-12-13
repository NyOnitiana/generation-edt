<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <!DOCTYPE html>
    <html lang="fr">

    <head>
        <meta charset="UTF-8">
        <title>Administration</title>
    </head>

    <body>
        <h1>Admin EDT</h1>
        <nav>
            <a href="${pageContext.request.contextPath}/admin/matieres">
                Gestion des matières
            </a>
            <a href="${pageContext.request.contextPath}/admin/professeurs">
                Gestion des professeurs
            </a>
            <a href="${pageContext.request.contextPath}/admin/semestres">
                Gestion des semestres
            </a>
        </nav>
    </body>

    </html>
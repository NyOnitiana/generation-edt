<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Gestion des salles</title>
</head>
<body>

    <h1>Gestion des salles</h1>

    <c:if test="${not empty erreur}">
        <p style="color:red;">${erreur}</p>
    </c:if>

    <a href="${pageContext.request.contextPath}/admin/salles/ajouter">
        Ajouter une salle
    </a>

    <br><br>

    <table border="1" cellpadding="10">
        <thead>
            <tr>
                <th>ID</th>
                <th>Nom</th>
                <th>Capacité</th>
                <th>Statut</th>
                <th>Actions</th>
            </tr>
        </thead>

        <tbody>
            <c:forEach var="salle" items="${salles}">
                <tr>
                    <td>${salle.id}</td>
                    <td><c:out value="${salle.nom}"/></td>
                    <td>${salle.capacite}</td>
                    <td>${salle.statut}</td>

                    <td>
                        <a href="${pageContext.request.contextPath}/admin/salles/modifier?id=${salle.id}">
                            Modifier
                        </a>

                        <form method="post"
                              action="${pageContext.request.contextPath}/admin/salles/supprimer"
                              style="display:inline;">

                            <input type="hidden" name="id" value="${salle.id}">

                            <button type="submit"
                                    onclick="return confirm('Voulez-vous vraiment supprimer cette salle ?');">
                                Supprimer
                            </button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>

</body>
</html>
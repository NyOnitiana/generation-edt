<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="mg.generation_edt.model.matiere.IMatiere" %>
<%
    List<IMatiere> matieres = (List<IMatiere>) request.getAttribute("matieres");
    String r = request.getParameter("r");
    String erreur = (String) request.getAttribute("erreur");
    if (r == null) r = "";
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Gestion des matières</title>
</head>
<body>
    <h1>Admin EDT</h1>

    <nav>
        <a href="${pageContext.request.contextPath}/admin/matieres">
            Gestion des matières
        </a>
    </nav>

    <h2>Gestion des matières</h2>

    <% if (erreur != null) { %>
        <p><%= erreur %></p>
    <% } %>

    <form method="get" action="${pageContext.request.contextPath}/admin/matieres">
        <input type="text" name="r" value="<%= r %>" placeholder="Nom de la matière, crédit, niveau, classe">
        <button type="submit">Rechercher</button>
    </form>

    <p>
        <a href="${pageContext.request.contextPath}/admin/matieres/ajouter">Ajouter</a>
    </p>

    <table border="1" cellpadding="8" cellspacing="0">
        <tr>
            <th>Nom</th>
            <th>Crédit</th>
            <th>Niveau</th>
            <th>Classe</th>
            <th>Heures / semaine</th>
            <th>Séances / semaine</th>
            <th>Actions</th>
        </tr>
        <% if (matieres != null) {
            for (IMatiere m : matieres) { %>
            <tr>
                <td><%= m.getNom() %></td>
                <td><%= m.getCredit() %></td>
                <td><%= m.getNiveau() %></td>
                <td><%= m.getClasse() %></td>
                <td><%= m.getHeure_par_semaine() %></td>
                <td><%= m.getNb_seance_par_semaine() %></td>
                <td>
                    <a href="${pageContext.request.contextPath}/admin/matieres/modifier?id=<%= m.getId() %>">
                        Modifier
                    </a>
                    <form method="post"
                          action="${pageContext.request.contextPath}/admin/matieres/supprimer"
                          style="display:inline"
                          onsubmit="return confirm('Supprimer cette matière ?');">
                        <input type="hidden" name="id" value="<%= m.getId() %>">
                        <button type="submit">Supprimer</button>
                    </form>
                </td>
            </tr>
        <%  }
           } %>
    </table>
</body>
</html>
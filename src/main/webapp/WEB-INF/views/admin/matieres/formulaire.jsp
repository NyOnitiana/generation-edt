<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="mg.generation_edt.model.matiere.IMatiere" %>
<%
    IMatiere matiere = (IMatiere) request.getAttribute("matiere");
    String erreur = (String) request.getAttribute("erreur");
    String action = request.getContextPath() + "/admin/matieres/ajouter";
    if(matiere != null)
    {
        action = request.getContextPath() + "/admin/matieres/modifier";
    }
    else
    {
        action = request.getContextPath() + "/admin/matieres/ajouter";
    }
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <% if(action.contains("modifier")) 
    { %>
        <title>Modifier une matière</title>
    <% } 
    else 
    { %>
        <title>Ajouter une matière</title>
    <% } %>
</head>
<body>
    <h1>Admin EDT</h1>

    <nav>
        <a href="${pageContext.request.contextPath}/admin/matieres">
            Gestion des matières
        </a>
    </nav>

    <% if(action.contains("modifier")) { %>
        <h2>Modifier une matière</h2>
    <% } 
    else { %>
        <h2>Ajouter une matière</h2>
    <% } %>

    <% if (erreur != null) { %>
        <p><%= erreur %></p>
    <% } %>

    <form method="post" action="<%= action %>">
        <% if (action.contains("modifier")) { %>
            <input type="hidden" name="id" value="<%= matiere.getId() %>">
        <% } %>

        <p>
            <label>Nom</label><br>
            <input type="text" name="nom" required value="<%= action.contains("modifier") ? matiere.getNom() : "" %>">
        </p>

        <p>
            <label>Crédit</label><br>
            <input type="number" name="credit" min="1" max="9" required value="<%= action.contains("modifier") ? matiere.getCredit() : "" %>">
        </p>

        <p>
            <label>Niveau</label><br>
            <select name="niveau" required>
                <option value="L1">L1</option>
                <option value="L2">L2</option>
                <option value="L3">L3</option>
                <option value="M1">M1</option>
                <option value="M2">M2</option>
            </select>
        </p>

        <p>
            <label>Classe</label><br>
            <input type="text" name="classe" required value="<%= action.contains("modifier") ? matiere.getClasse() : "" %>">
        </p>

        <p>
            <label>Semestre</label><br>
            <select name="semestre" required>
                <option value="pair">pair</option>
                <option value="impair">impair</option>
            </select>
        </p>

        <button type="submit"><%= action.contains("modifier") ? "Modifier" : "Enregistrer" %></button>
        <a href="${pageContext.request.contextPath}/admin/matieres">Annuler</a>
    </form>
</body>
</html>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="mg.generation_edt.model.matiere.IMatiere" %>
<%
    List<IMatiere> matieres = (List<IMatiere>) request.getAttribute("matieres");
    String r = request.getParameter("r");
    String erreur = (String) request.getAttribute("erreur");
    String ctx = request.getContextPath();
    String identifiant = (String) session.getAttribute("identifiant");
    String initiale = identifiant == null || identifiant.isBlank()
        ? "A"
        : identifiant.substring(0, 1).toUpperCase();
    String role = (String) session.getAttribute("role");
    if (r == null) r = "";
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Gestion des matières</title>
    <link rel="stylesheet" href="<%= ctx %>/assets/css/admin.css">
</head>
<body class="admin-page">
    <aside class="sidebar">
        <a class="admin-brand" href="<%= ctx %>/admin">
            <img src="<%= ctx %>/assets/images/Logo.svg" alt="Logo du site">
            <span><strong>Générateur</strong><small>Emploi du temps</small></span>
        </a>

        <p class="sidebar-label">MENU PRINCIPAL</p>
        <nav class="sidebar-nav" aria-label="Navigation admin">
            <a href="<%= ctx %>/admin"><span class="nav-icon">⌂</span>Accueil</a>
            <a class="selected" href="<%= ctx %>/admin/matieres"><span class="nav-icon">▤</span>Gestion des matières</a>
            <a href="<%= ctx %>/admin/professeurs"><span class="nav-icon">♙</span>Gestion des professeurs</a>
            <a href="<%= ctx %>/admin/salles"><span class="nav-icon">▦</span>Gestion des salles</a>
        </nav>

        <div class="sidebar-bottom">
            <div class="profile-menu">
                <details>
                    <summary>
                        <span class="avatar"><%= initiale %></span>
                        <span class="profile-name"><strong><%= "ADMIN".equals(role) ? "Administrateur" : "Compte connecté" %></strong><small><%= identifiant == null ? "" : identifiant %></small></span>
                        <span class="profile-arrow">⌃</span>
                    </summary>
                    <div class="profile-dropdown">
                        <span class="dropdown-user"><%= identifiant == null ? "Compte connecté" : identifiant %></span>
                        <form action="<%= ctx %>/logout" method="post">
                            <button type="submit">Se déconnecter</button>
                        </form>
                    </div>
                </details>
            </div>
        </div>
    </aside>

    <main class="admin-main">
        <header class="page-topbar">
            <span>Gestion des matières</span>
        </header>

        <section class="admin-content">
            <p class="section-kicker">PROGRAMME</p>
            <h1>Gestion des matières</h1>
            <p class="content-subtitle">Consultez et gérez les matières enregistrées.</p>

    <% if (erreur != null) { %>
        <p class="admin-error"><%= erreur %></p>
    <% } %>

    <form class="search-form" method="get" action="${pageContext.request.contextPath}/admin/matieres">
        <input type="text" name="r" value="<%= r %>" placeholder="Nom de la matière, crédit, niveau, classe">
        <button class="admin-button" type="submit">Rechercher</button>
    </form>

    <p class="list-actions">
        <a class="admin-button" href="${pageContext.request.contextPath}/admin/matieres/ajouter">Ajouter une matière</a>
    </p>

    <div class="table-card">
    <table>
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
    </div>
        </section>
    </main>
</body>
</html>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="mg.generation_edt.model.matiere.IMatiere" %>
<%
    IMatiere matiere = (IMatiere) request.getAttribute("matiere");
    String erreur = (String) request.getAttribute("erreur");
    String action = request.getContextPath() + "/admin/matieres/ajouter";
    String ctx = request.getContextPath();
    String identifiant = (String) session.getAttribute("identifiant");
    String initiale = identifiant == null || identifiant.isBlank()
        ? "A"
        : identifiant.substring(0, 1).toUpperCase();
    String role = (String) session.getAttribute("role");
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
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <% if(action.contains("modifier")) 
    { %>
        <title>Modifier une matière</title>
    <% } 
    else 
    { %>
        <title>Ajouter une matière</title>
    <% } %>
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
            <% if(action.contains("modifier")) { %>
                <h1>Modifier une matière</h1>
            <% } else { %>
                <h1>Ajouter une matière</h1>
            <% } %>

    <% if (erreur != null) { %>
        <p class="admin-error"><%= erreur %></p>
    <% } %>

    <form class="admin-form-card" method="post" action="<%= action %>">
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

        <div class="form-actions">
            <button class="admin-button" type="submit"><%= action.contains("modifier") ? "Modifier" : "Enregistrer" %></button>
            <a class="admin-button button-secondary" href="${pageContext.request.contextPath}/admin/matieres">Annuler</a>
        </div>
    </form>
        </section>
    </main>
</body>
</html>

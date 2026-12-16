<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%
    String ctx = request.getContextPath();
    String identifiant = (String) session.getAttribute("identifiant");
    String initiale = identifiant == null || identifiant.isBlank()
        ? "A"
        : identifiant.substring(0, 1).toUpperCase();
    String role = (String) session.getAttribute("role");
%>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Formulaire salle</title>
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
            <a href="<%= ctx %>/admin/matieres"><span class="nav-icon">▤</span>Gestion des matières</a>
            <a href="<%= ctx %>/admin/professeurs"><span class="nav-icon">♙</span>Gestion des professeurs</a>
            <a class="selected" href="<%= ctx %>/admin/salles"><span class="nav-icon">▦</span>Gestion des salles</a>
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
            <span>Gestion des salles</span>
        </header>

        <section class="admin-content">
            <p class="section-kicker">LOCAUX</p>
            <h1>${empty salle ? "Ajouter une salle" : "Modifier une salle"}</h1>

    <c:if test="${not empty erreur}">
        <p class="admin-error"><c:out value="${erreur}"/></p>
    </c:if>

    <form class="admin-form-card salle-form" method="post"
          action="${pageContext.request.contextPath}${empty salle ? '/admin/salles/ajouter' : '/admin/salles/modifier'}">

        <c:if test="${not empty salle}">
            <input type="hidden" name="id" value="${salle.id}">
        </c:if>

        <label for="nom">Nom de la salle :</label>
        <input type="text" id="nom" name="nom"
               value="<c:out value='${salle.nom}'/>" required>
        <label for="capacite">Capacité :</label>
        <input type="number" id="capacite" name="capacite"
               value="${salle.capacite}" min="1" required>
        <label for="statut">Statut :</label>
        <select id="statut" name="statut" required>
            <option value="DISPONIBLE"
                ${empty salle || salle.statut == 'DISPONIBLE' ? 'selected' : ''}>
                Disponible
            </option>

            <option value="INDISPONIBLE"
                ${not empty salle && salle.statut == 'INDISPONIBLE' ? 'selected' : ''}>
                Indisponible
            </option>
        </select>
        <div class="form-actions">
            <button class="admin-button" type="submit">Enregistrer</button>
            <a class="admin-button button-secondary" href="${pageContext.request.contextPath}/admin/salles">Retour à la liste</a>
        </div>

    </form>

        </section>
    </main>
</body>
</html>

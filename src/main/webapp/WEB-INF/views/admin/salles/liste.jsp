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
    <title>Gestion des salles</title>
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
            <h1>Gestion des salles</h1>
            <p class="content-subtitle">Consultez les salles et leurs disponibilités.</p>

    <c:if test="${not empty erreur}">
        <p class="admin-error"><c:out value="${erreur}"/></p>
    </c:if>

    <a class="admin-button list-actions" href="${pageContext.request.contextPath}/admin/salles/ajouter">
        Ajouter une salle
    </a>

    <div class="table-card">
    <table>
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
                        <a class="btn warning" href="${pageContext.request.contextPath}/admin/salles/modifier?id=${salle.id}">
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
    </div>
        </section>
    </main>
</body>
</html>

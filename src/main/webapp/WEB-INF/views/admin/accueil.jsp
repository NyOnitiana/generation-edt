<%@ page contentType="text/html;charset=UTF-8" language="java" %>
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
    <title>Administration</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/admin.css">
</head>
<body class="admin-page">
    <aside class="sidebar">
        <a class="admin-brand" href="<%= ctx %>/admin">
            <img src="<%= ctx %>/assets/images/Logo.svg" alt="Logo du site">
            <span><strong>Générateur</strong><small>Emploi du temps</small></span>
        </a>

        <p class="sidebar-label">MENU PRINCIPAL</p>
        <nav class="sidebar-nav" aria-label="Navigation admin">
            <a class="selected" href="<%= ctx %>/admin"><span class="nav-icon">⌂</span>Accueil</a>
            <a href="<%= ctx %>/admin/matieres"><span class="nav-icon">▤</span>Gestion des matières</a>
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
            <span>Espace d'administration</span>
        </header>

        <section class="welcome-section">
            <p class="section-kicker">TABLEAU DE BORD</p>
            <h1>Bienvenue dans votre espace admin</h1>
            <p class="welcome-text">Depuis cet espace, vous pouvez organiser les informations utilisées pour préparer les emplois du temps de l’établissement : matières, professeurs et salles.</p>

            <div class="admin-cards">
                <article class="admin-card">
                    <span class="card-icon">▤</span>
                    <p class="card-kicker">PROGRAMME</p>
                    <h2>Gestion des matières</h2>
                    <p>Consultez et gérez les matières, leurs niveaux et leurs informations.</p>
                    <a class="card-link" href="<%= ctx %>/admin/matieres">Accéder aux matières <span>→</span></a>
                </article>

                <article class="admin-card">
                    <span class="card-icon">♙</span>
                    <p class="card-kicker">ÉQUIPE PÉDAGOGIQUE</p>
                    <h2>Gestion des professeurs</h2>
                    <p>Retrouvez les professeurs et les matières qui leur sont associées.</p>
                    <a class="card-link" href="<%= ctx %>/admin/professeurs">Accéder aux professeurs <span>→</span></a>
                </article>

                <article class="admin-card">
                    <span class="card-icon">▦</span>
                    <p class="card-kicker">LOCAUX</p>
                    <h2>Gestion des salles</h2>
                    <p>Consultez les salles, leur capacité et leur disponibilité.</p>
                    <a class="card-link" href="<%= ctx %>/admin/salles">Accéder aux salles <span>→</span></a>
                </article>
            </div>

            <section class="overview-panel">
                <div>
                    <p class="card-kicker">ORGANISATION</p>
                    <h2>Les éléments d’un emploi du temps</h2>
                    <p>Les matières, les professeurs et les salles constituent les informations de base pour organiser les cours.</p>
                </div>
                <div class="overview-steps">
                    <span><i>1</i>Matières</span>
                    <b>→</b>
                    <span><i>2</i>Professeurs</span>
                    <b>→</b>
                    <span><i>3</i>Salles</span>
                </div>
            </section>
        </section>
    </main>
</body>
</html>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="mg.generation_edt.model.Etudiant" %>
<%@ page import="mg.generation_edt.model.Classe" %>
<%
    String ctx = request.getContextPath();
    Etudiant etudiant = (Etudiant) request.getAttribute("etudiant");
    Classe classe = (Classe) request.getAttribute("classe");
    String initiale = etudiant.getPrenom() == null || etudiant.getPrenom().isBlank()
        ? "E"
        : etudiant.getPrenom().substring(0, 1).toUpperCase();
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Espace étudiant</title>
    <link rel="stylesheet" href="<%= ctx %>/assets/css/etu.css">
</head>
<body class="etu-page">
    <aside class="etu-sidebar">
        <a class="etu-brand" href="<%= ctx %>/etu">
            <img src="<%= ctx %>/assets/images/Logo.svg" alt="Logo du site">
            <span><strong>Générateur</strong><small>Emploi du temps</small></span>
        </a>

        <p class="etu-sidebar-label">ESPACE ÉTUDIANT</p>
        <nav class="etu-nav" aria-label="Navigation étudiant">
            <a class="selected" href="<%= ctx %>/etu"><span>⌂</span>Accueil</a>
            <a href="<%= ctx %>/etu/emploi-du-temps"><span>▦</span>Mon emploi du temps</a>
        </nav>

        <div class="etu-profile">
            <details class="etu-profile-menu">
                <summary>
                    <span class="etu-avatar"><%= initiale %></span>
                    <span class="etu-profile-name"><strong><%= etudiant.getPrenom() %> <%= etudiant.getNom() %></strong><small><%= etudiant.getIdEtudiant() %></small></span>
                    <span class="etu-profile-arrow">⌃</span>
                </summary>
                <div class="etu-profile-dropdown">
                    <span><%= etudiant.getIdEtudiant() %></span>
                    <form action="<%= ctx %>/logout" method="post">
                        <button type="submit">Se déconnecter</button>
                    </form>
                </div>
            </details>
        </div>
    </aside>

    <main class="etu-main">
        <header class="etu-topbar">
            <span>Mon espace étudiant</span>
            <span class="etu-connection"><i></i>Session active</span>
        </header>

        <section class="etu-content">
            <div class="etu-welcome">
                <p class="etu-kicker">TABLEAU DE BORD</p>
                <h1>Bienvenue, <%= etudiant.getPrenom() %></h1>
                <p>Retrouvez les informations de votre compte et consultez l'emploi du temps de votre classe.</p>
            </div>

            <section class="etu-info-card">
                <div class="etu-info-heading">
                    <span class="etu-card-icon">♙</span>
                    <div>
                        <p class="etu-kicker">MON PROFIL</p>
                        <h2>Mes informations</h2>
                    </div>
                </div>

                <div class="etu-info-grid">
                    <p><span>Nom complet</span><strong><%= etudiant.getPrenom() %> <%= etudiant.getNom() %></strong></p>
                    <p><span>Identifiant étudiant</span><strong><%= etudiant.getIdEtudiant() %></strong></p>
                    <p><span>Adresse e-mail</span><strong><%= etudiant.getEmail() == null || etudiant.getEmail().isBlank() ? "Non renseignée" : etudiant.getEmail() %></strong></p>
                    <p><span>Classe</span><strong><%= classe == null ? "Classe " + etudiant.getIdClasse() : classe.getNom() + " · " + classe.getNiveau() %></strong></p>
                </div>
            </section>

            <section class="etu-schedule-card">
                <div>
                    <p class="etu-kicker">ORGANISATION</p>
                    <h2>Mon emploi du temps</h2>
                    <p>Consultez les cours validés pour votre classe et retrouvez les horaires, matières, salles et professeurs.</p>
                </div>
                <a class="etu-button" href="<%= ctx %>/etu/emploi-du-temps">Consulter mon emploi du temps <span>→</span></a>
            </section>
        </section>
    </main>
</body>
</html>

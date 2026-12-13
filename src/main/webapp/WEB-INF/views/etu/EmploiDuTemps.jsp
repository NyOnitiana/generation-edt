<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="mg.generation_edt.model.Etudiant" %>
<%@ page import="mg.generation_edt.model.EmploiDuTemps" %>
<%@ page import="mg.generation_edt.model.Seance" %>
<%
    String ctx = request.getContextPath();
    Etudiant etudiant = (Etudiant) request.getAttribute("etudiant");
    List<EmploiDuTemps> emploisDuTemps =
        (List<EmploiDuTemps>) request.getAttribute("emploisDuTemps");
    String initiale = etudiant.getPrenom() == null || etudiant.getPrenom().isBlank()
        ? "E"
        : etudiant.getPrenom().substring(0, 1).toUpperCase();
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Mon emploi du temps</title>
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
            <a href="<%= ctx %>/etu"><span>⌂</span>Accueil</a>
            <a class="selected" href="<%= ctx %>/etu/emploi-du-temps"><span>▦</span>Mon emploi du temps</a>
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
            <span>Mon emploi du temps</span>
            <span class="etu-connection"><i></i>Session active</span>
        </header>

        <section class="etu-content">
            <div class="etu-welcome">
                <p class="etu-kicker">PLANNING DE LA CLASSE</p>
                <h1>Mon emploi du temps</h1>
                <p>Voici les emplois du temps validés pour votre classe.</p>
            </div>

            <% if (emploisDuTemps != null && !emploisDuTemps.isEmpty()) { %>
                <% for (EmploiDuTemps emploi : emploisDuTemps) { %>
                    <section class="etu-edt-card">
                        <header class="etu-edt-heading">
                            <div>
                                <p class="etu-kicker"><%= emploi.getAnneeScolaire() %></p>
                                <h2>Semestre <%= "pair".equalsIgnoreCase(emploi.getNomSemestre()) ? "pair" : "impair" %></h2>
                            </div>
                            <span class="etu-valid-badge">Validé</span>
                        </header>

                        <% if (emploi.getSeances() != null && !emploi.getSeances().isEmpty()) { %>
                            <div class="etu-table-wrap">
                                <table class="etu-table">
                                    <thead>
                                        <tr>
                                            <th>Jour</th>
                                            <th>Horaire</th>
                                            <th>Matière</th>
                                            <th>Professeur</th>
                                            <th>Salle</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <% for (Seance seance : emploi.getSeances()) { %>
                                            <tr>
                                                <td><%= seance.getJour() %></td>
                                                <td><%= seance.getHeureDebut() %> – <%= seance.getHeureFin() %></td>
                                                <td><strong><%= seance.getMatiere() %></strong></td>
                                                <td><%= seance.getPrenomProfesseur() %> <%= seance.getNomProfesseur() %></td>
                                                <td><%= seance.getSalle() %></td>
                                            </tr>
                                        <% } %>
                                    </tbody>
                                </table>
                            </div>
                        <% } else { %>
                            <p class="etu-empty">Cet emploi du temps est validé, mais aucune séance n'y est enregistrée pour le moment.</p>
                        <% } %>
                    </section>
                <% } %>
            <% } else { %>
                <section class="etu-empty-card">
                    <span>▦</span>
                    <h2>Aucun emploi du temps validé</h2>
                    <p>Votre emploi du temps sera disponible ici dès qu'il aura été validé.</p>
                </section>
            <% } %>
        </section>
    </main>
</body>
</html>

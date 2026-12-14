
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="java.util.Comparator" %>
<%@ page import="mg.generation_edt.model.Seance" %>
<%@ page import="mg.generation_edt.model.JourSemaine" %>
<%@ page import="mg.generation_edt.model.EmploiDuTemps" %>
<%@ page import="mg.generation_edt.model.Semestre" %>
<%
    String ctx = request.getContextPath();
    String identifiant = (String) session.getAttribute("identifiant");
    String initiale = identifiant == null || identifiant.isBlank()
        ? "A"
        : identifiant.substring(0, 1).toUpperCase();
    String role = (String) session.getAttribute("role");
%>

<%!
    private String echapper(String valeur) {
        if (valeur == null) return "";

        return valeur
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
%>

<%
    List<EmploiDuTemps> emploisDuTemps =
        (List<EmploiDuTemps>) request.getAttribute("emploisDuTemps");
    List<Semestre> semestres =
    (List<Semestre>) request.getAttribute("semestres");

    boolean generationEffectuee =
        emploisDuTemps != null && !emploisDuTemps.isEmpty();

    String message = (String) request.getAttribute("message");
%>

<!DOCTYPE html>
<html lang="fr">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Génération EDT</title>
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
            <span>Génération de l'emploi du temps</span>
        </header>

        <section class="admin-content">
            <p class="section-kicker">PLANIFICATION</p>
            <h1>Générateur d'emploi du temps</h1>

            <div class="generation-config">
                <div class="generation-config-heading">
                    <span class="card-icon">▦</span>
                    <div>
                        <p class="card-kicker">PARAMÈTRES ACTUELS</p>
                        <h2>Configuration</h2>
                    </div>
                </div>
                <div class="config-items">
                    <p><span>Niveau</span><strong>L1</strong></p>
                    <p><span>Jours</span><strong>Lundi à Vendredi</strong></p>
                    <p><span>Matin</span><strong>08h00 - 12h00</strong></p>
                    <p><span>Après-midi</span><strong>13h00 - 17h00</strong></p>
                </div>
                <form method="post" action="${pageContext.request.contextPath}/admin/generation-edt">
                    <label for="anneeScolaire">Année scolaire</label>
                    <input
                        id="anneeScolaire"
                        name="anneeScolaire"
                        type="text"
                        placeholder="2026-2027"
                        required>

                    <label for="idSemestre">Semestre</label>
                    <select id="idSemestre" name="idSemestre" required>
                        <option value="">Choisir un semestre</option>

                        <% if (semestres != null) {
                            for (Semestre semestre : semestres) { %>
                                <option value="<%= semestre.getIdSemestre() %>">
                                    <%= semestre.getNom() %>
                                    (<%= semestre.getDateDebut() %> – <%= semestre.getDateFin() %>)
                                </option>
                        <%  }
                           } %>
                    </select>
                    <button class="admin-button" type="submit">Générer l'emploi du temps</button>
                </form>
            </div>

            <section class="generation-results">
                <h2>Résultat de la génération</h2>

                <% if (message != null) { %>
                    <p class="generation-message"><%= echapper(message) %></p>
                <% } %>

                <% if (generationEffectuee) {
                    for (EmploiDuTemps emploi : emploisDuTemps) {
                        List<Seance> seances = emploi.getSeances();
    %>

                    <h3 class="schedule-title">
                        Emploi du temps de
                        <%= emploi.getIdClasse() %>
                    </h3>

                    <p class="schedule-count">
                        Nombre de séances :
                        <strong><%= seances.size() %></strong>
                    </p>

                    <div class="table-card">
                        <table>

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

                <% for (JourSemaine jour : JourSemaine.values()) {

                    List<Seance> seancesJour = new ArrayList<>();

                    for (Seance seance : seances) {
                        if (seance.getJour() == jour) {
                            seancesJour.add(seance);
                        }
                    }

                    seancesJour.sort(
                        Comparator.comparing(
                            Seance::getHeureDebut
                        )
                    );

                    for (Seance seance : seancesJour) {
                %>

                    <tr>
                        <td><%= jour %></td>

                        <td>
                            <%= seance.getHeureDebut() %>
                            -
                            <%= seance.getHeureFin() %>
                        </td>

                        <td>
                            <%= echapper(seance.getMatiere()) %>
                        </td>

                        <td>
                            <%= echapper(
                                seance.getProfesseurObjet().getPrenom() + " "
                                + seance.getProfesseurObjet().getNom()
                            ) %>
                        </td>

                        <td>
                            <%= echapper(seance.getSalle()) %>
                        </td>
                    </tr>

                <%  }
                   } %>

                            </tbody>

                        </table>
                    </div>

                <%  }
                   }
                   else { %>

                    <p class="empty-state">
                        Aucun emploi du temps généré pour le moment.
                    </p>

                <% } %>
            </section>
        </section>
    </main>
</body>
</html>

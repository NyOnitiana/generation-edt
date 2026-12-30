<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="mg.generation_edt.model.Seance" %>

<%
    String ctx = request.getContextPath();
    String identifiant = (String) session.getAttribute("identifiant");

    String initiale = identifiant == null || identifiant.isBlank() ? "P"
            : identifiant.substring(0, 1).toUpperCase();

    List<Seance> seances =
            (List<Seance>) request.getAttribute("seances");

    boolean seancesPrincipales = false;
    boolean seancesRefusees = false;

    if (seances != null) {
        for (Seance seance : seances) {
            String statut = seance.getStatutProf();

            if ("A_PROPOSER".equals(statut)
                    || "ACCEPTEE".equals(statut)) {
                seancesPrincipales = true;
            }

            if ("REFUSEE".equals(statut)) {
                seancesRefusees = true;
            }
        }
    }
%>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Espace professeur</title>
    <link rel="stylesheet" href="<%= ctx %>/assets/css/prof.css">
</head>

<body class="prof-page">

<aside class="prof-sidebar">
    <a class="prof-brand" href="<%= ctx %>/prof">
        <img src="<%= ctx %>/assets/images/Logo.svg" alt="Logo du site">
        <span>
            <strong>Générateur</strong>
            <small>Emploi du temps</small>
        </span>
    </a>

    <p class="prof-sidebar-label">ESPACE PROFESSEUR</p>

    <nav class="prof-nav" aria-label="Navigation professeur">
        <a class="selected" href="<%= ctx %>/prof">
            <span>⌂</span>Mes propositions
        </a>
    </nav>

    <div class="prof-profile">
        <details class="prof-profile-menu">
            <summary>
                <span class="prof-avatar"><%= initiale %></span>
                <span class="prof-profile-name">
                    <strong>Professeur</strong>
                    <small><%= identifiant == null ? "Compte connecté" : identifiant %></small>
                </span>
                <span class="prof-profile-arrow">⌃</span>
            </summary>

            <div class="prof-profile-dropdown">
                <span><%= identifiant == null ? "Compte connecté" : identifiant %></span>

                <form action="<%= ctx %>/logout" method="post">
                    <button type="submit">Se déconnecter</button>
                </form>
            </div>
        </details>
    </div>
</aside>

<main class="prof-main">

    <header class="prof-topbar">
        <span>Mon espace</span>
        <span class="prof-connection"><i></i>Session active</span>
    </header>

    <section class="prof-content">

        <div class="prof-welcome">
            <p class="prof-kicker">TABLEAU DE BORD</p>
            <h1>Bonjour, <%= identifiant == null ? "professeur" : identifiant %></h1>
            <p>
                Consultez les séances proposées et indiquez votre disponibilité
                pour chacune d'elles.
            </p>
        </div>

        <%
            String message = (String) session.getAttribute("messageValidation");

            if (message != null) {
                session.removeAttribute("messageValidation");
        %>
            <div class="prof-message">
                <%= message %>
            </div>
        <%
            }
        %>

        <!-- SEANCES A PROPOSER ET ACCEPTEES -->

        <section class="prof-card">

            <div class="prof-card-heading">
                <div>
                    <p class="prof-kicker">ORGANISATION</p>
                    <h2>Mes propositions d'emploi du temps</h2>
                </div>
            </div>

            <% if (seancesPrincipales) { %>

                <div class="prof-table-wrap">
                    <table class="prof-table">
                        <thead>
                            <tr>
                                <th>Jour</th>
                                <th>Heure de début</th>
                                <th>Heure de fin</th>
                                <th>Classe</th>
                                <th>Matière</th>
                                <th>Salle</th>
                                <th>Statut</th>
                                <th>Actions</th>
                            </tr>
                        </thead>

                        <tbody>

                        <% for (Seance seance : seances) {
                            String statut = seance.getStatutProf();

                            if ("A_PROPOSER".equals(statut)
                                    || "ACCEPTEE".equals(statut)) {
                        %>

                            <tr>
                                <td><%= seance.getJour() %></td>
                                <td><%= seance.getHeureDebut() %></td>
                                <td><%= seance.getHeureFin() %></td>
                                <td><%= seance.getClasse() %></td>
                                <td><%= seance.getMatiere() %></td>
                                <td><%= seance.getSalle() %></td>

                                <td class="statut <%= "ACCEPTEE".equals(statut)
                                        ? "acceptee" : "a-proposer" %>">
                                    <%= statut %>
                                </td>

                                <td>
                                    <% if ("A_PROPOSER".equals(statut)) { %>

                                        <div class="prof-actions">

                                            <form method="post"
                                                  action="<%= ctx %>/prof/valider-seance">

                                                <input type="hidden"
                                                       name="idSeance"
                                                       value="<%= seance.getIdSeance() %>">

                                                <input type="hidden"
                                                       name="action"
                                                       value="accepter">

                                                <button type="submit"
                                                        class="prof-button prof-accept">
                                                    Accepter
                                                </button>
                                            </form>

                                            <form method="post"
                                                  action="<%= ctx %>/prof/valider-seance">

                                                <input type="hidden"
                                                       name="idSeance"
                                                       value="<%= seance.getIdSeance() %>">

                                                <input type="hidden"
                                                       name="action"
                                                       value="refuser">

                                                <button type="submit"
                                                        class="prof-button prof-refuse">
                                                    Refuser
                                                </button>
                                            </form>

                                        </div>

                                    <% } else { %>

                                        <form method="post" action="<%= ctx %>/prof/modifier-seance">

                                                <input type="hidden"
                                                       name="idSeance"
                                                       value="<%= seance.getIdSeance() %>">

                                                <input type="hidden"
                                                       name="action"
                                                       value="modifier">

                                                <button type="submit">
                                                    Modifier
                                                </button>
                                        </form>

                                    <% } %>
                                </td>
                            </tr>

                        <%  }
                           } %>

                        </tbody>
                    </table>
                </div>

            <% } else { %>

                <p class="prof-empty">
                    Aucune séance acceptée ou à proposer pour le moment.
                </p>

            <% } %>

        </section>

        <!-- HISTORIQUE DES SEANCES REFUSEES -->

        <section class="prof-card">

            <div class="prof-card-heading">
                <div>
                    <p class="prof-kicker">HISTORIQUE</p>
                    <h2>Séances refusées</h2>
                </div>
            </div>

            <button type="button"
                    id="boutonRefusees"
                    class="prof-button"
                    onclick="afficherSeancesRefusees()">
                Voir les séances refusées
            </button>

            <div id="seancesRefusees" hidden>

                <% if (seancesRefusees) { %>

                    <div class="prof-table-wrap">
                        <table class="prof-table">
                            <thead>
                                <tr>
                                    <th>Jour</th>
                                    <th>Heure de début</th>
                                    <th>Heure de fin</th>
                                    <th>Classe</th>
                                    <th>Matière</th>
                                    <th>Salle</th>
                                    <th>Statut</th>
                                </tr>
                            </thead>

                            <tbody>

                            <% for (Seance seance : seances) {
                                if ("REFUSEE".equals(seance.getStatutProf())) {
                            %>

                                <tr>
                                    <td><%= seance.getJour() %></td>
                                    <td><%= seance.getHeureDebut() %></td>
                                    <td><%= seance.getHeureFin() %></td>
                                    <td><%= seance.getClasse() %></td>
                                    <td><%= seance.getMatiere() %></td>
                                    <td><%= seance.getSalle() %></td>
                                    <td class="statut refusee">REFUSEE</td>
                                </tr>

                            <%  }
                               } %>

                            </tbody>
                        </table>
                    </div>

                <% } else { %>

                    <p class="prof-empty">
                        Aucune séance refusée.
                    </p>

                <% } %>

            </div>

        </section>

    </section>
</main>

<script>
    function afficherSeancesRefusees() {
        const section = document.getElementById("seancesRefusees");
        const bouton = document.getElementById("boutonRefusees");

        if (section.hidden) {
            section.hidden = false;
            bouton.textContent = "Masquer les séances refusées";
        } else {
            section.hidden = true;
            bouton.textContent = "Voir les séances refusées";
        }
    }
</script>

</body>
</html>

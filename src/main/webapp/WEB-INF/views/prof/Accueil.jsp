<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="mg.generation_edt.model.Seance" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Espace professeur</title>
</head>

<body>

<header>
    <h1>Espace professeur</h1>
</header>

<main>

    <div class="carte">
        <h2>Bienvenue</h2>

        <p>
            Identifiant du professeur connecté :
            <strong>${identifiantProf}</strong>
        </p>

        <p>
            Consultez vos propositions d'emploi du temps et indiquez
            votre disponibilité pour chaque séance.
        </p>
    </div>

    <%
        String message = (String) session.getAttribute("messageValidation");

        if (message != null) {
            session.removeAttribute("messageValidation");
    %>
        <div class="message">
            <%= message %>
        </div>
    <%
        }
    %>

    <div class="carte">
        <h2>Mes propositions d'emploi du temps</h2>

        <%
            List<Seance> seances =
                (List<Seance>) request.getAttribute("seances");

            if (seances != null && !seances.isEmpty()) {
        %>

        <table>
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

                <% for (Seance seance : seances) { %>

                <tr>
                    <td><%= seance.getJour() %></td>
                    <td><%= seance.getHeureDebut() %></td>
                    <td><%= seance.getHeureFin() %></td>
                    <td><%= seance.getClasse() %></td>
                    <td><%= seance.getMatiere() %></td>
                    <td><%= seance.getSalle() %></td>

                    <td class="statut
                        <%= "ACCEPTEE".equals(seance.getStatutProf()) ? "acceptee" :
                            "REFUSEE".equals(seance.getStatutProf()) ? "refusee" :
                            "a-proposer" %>">

                        <%= seance.getStatutProf() %>

                    </td>

                    <td>
                        <% if ("A_PROPOSER".equals(seance.getStatutProf())) { %>

                        <div class="actions">

                            <form method="post"
                                  action="${pageContext.request.contextPath}/prof/valider-seance">

                                <input type="hidden"
                                       name="idSeance"
                                       value="<%= seance.getIdSeance() %>">

                                <input type="hidden"
                                       name="action"
                                       value="accepter">

                                <button type="submit"
                                        class="btn btn-accepter">
                                    Accepter
                                </button>

                            </form>

                            <form method="post"
                                  action="${pageContext.request.contextPath}/prof/valider-seance">

                                <input type="hidden"
                                       name="idSeance"
                                       value="<%= seance.getIdSeance() %>">

                                <input type="hidden"
                                       name="action"
                                       value="refuser">

                                <button type="submit"
                                        class="btn btn-refuser">
                                    Refuser
                                </button>

                            </form>

                        </div>

                        <% } else { %>

                            Aucune action disponible

                        <% } %>
                    </td>
                </tr>

                <% } %>

            </tbody>
        </table>

        <%
            } else {
        %>

        <p class="vide">
            Aucune proposition d'emploi du temps disponible.
        </p>

        <% } %>

    </div>

</main>

</body>
</html>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="java.util.Comparator" %>
<%@ page import="mg.generation_edt.model.Seance" %>
<%@ page import="mg.generation_edt.model.JourSemaine" %>
<%@ page import="mg.generation_edt.model.EmploiDuTemps" %>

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

<% List<EmploiDuTemps> emploisDuTemps =
    (List<EmploiDuTemps>) request.getAttribute("emploisDuTemps");

        boolean generationEffectuee =
        emploisDuTemps != null && !emploisDuTemps.isEmpty();

        String message = (String) request.getAttribute("message");
%>

<!DOCTYPE html>
<html lang="fr">

<head>
    <meta charset="UTF-8">
    <title>Génération EDT</title>
</head>

<body>

    <h1>Générateur d'emploi du temps</h1>

    <h2>Configuration</h2>

    <p>Niveau : L1</p>
    <p>Jours : Lundi à Vendredi</p>
    <p>Matin : 08h00 - 12h00</p>
    <p>Après-midi : 13h00 - 17h00</p>

    <form method="post"
          action="${pageContext.request.contextPath}/admin/generation-edt">

        <button type="submit">
            Générer l'emploi du temps
        </button>

    </form>

    <h2>Résultat de la génération</h2>

    <% if (message != null) { %>

        <p><%= echapper(message) %></p>

    <% } %>

    <% if (generationEffectuee) { 
        for (EmploiDuTemps emploi : emploisDuTemps) { 
            List<Seance> seances = emploi.getSeances();
    %>

        <h3>
            Emploi du temps de
            <%= echapper(emploi.getClasse().getNom()) %>
        </h3>

        <p>
            Nombre de séances :
            <strong><%= seances.size() %></strong>
        </p>

        <table border="1" cellpadding="8" cellspacing="0">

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
                        if (seance.getCreneau().getJour() == jour) {
                            seancesJour.add(seance);
                        }
                    }

                    seancesJour.sort(
                        Comparator.comparing(
                            s -> s.getCreneau().getHeureDebut()
                        )
                    );

                    for (Seance seance : seancesJour) {
                %>

                    <tr>
                        <td><%= jour %></td>

                        <td>
                            <%= seance.getCreneau().getHeureDebut() %>
                            -
                            <%= seance.getCreneau().getHeureFin() %>
                        </td>

                        <td>
                            <%= echapper(seance.getMatiere().getNom()) %>
                        </td>

                        <td>
                            <%= echapper(
                                seance.getProfesseur().getNomComplet()
                            ) %>
                        </td>

                        <td>
                            <%= echapper(seance.getSalle().getNom()) %>
                        </td>
                    </tr>

                <%  }
                   } %>

            </tbody>

        </table>

    <% 
        } 
        } else { 
    %>

        <p>
            Aucun emploi du temps généré pour le moment.
        </p>

    <% } %>

</body>
</html>

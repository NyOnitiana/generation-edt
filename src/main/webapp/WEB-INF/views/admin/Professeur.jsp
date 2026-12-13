
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>
<%@ page import="mg.generation_edt.model.IProfesseur" %>

<%!
    private String esc(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
%>

<%
    List<IProfesseur> professeurs =
        (List<IProfesseur>) request.getAttribute("professeurs");

    List<Map<String, Object>> matieres =
        (List<Map<String, Object>>) request.getAttribute("matieres");

    List<Map<String, Object>> associations =
        (List<Map<String, Object>>) request.getAttribute("associations");

    IProfesseur edition =
        (IProfesseur) request.getAttribute("professeurEnEdition");

    String message = (String) request.getAttribute("message");
    String erreur = (String) request.getAttribute("erreur");

    String ctx = request.getContextPath();
%>

<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Gestion des professeurs</title>

<style>
* {
    box-sizing: border-box;
}

body {
    margin: 0;
    font-family: Arial, sans-serif;
    background: #f3f5f9;
    color: #263247;
}

.container {
    max-width: 1200px;
    margin: 35px auto;
    padding: 20px;
}

.header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 25px;
}

h1 {
    font-size: 27px;
    margin: 0;
}

.subtitle {
    color: #788398;
    margin-top: 8px;
}

.card {
    background: white;
    padding: 25px;
    border-radius: 10px;
    margin-bottom: 25px;
    box-shadow: 0 2px 10px rgba(0,0,0,.04);
}

h2 {
    font-size: 19px;
    margin-top: 0;
    margin-bottom: 20px;
}

.form-grid {
    display: grid;
    grid-template-columns: repeat(2, 1fr);
    gap: 16px;
}

.field {
    display: flex;
    flex-direction: column;
    gap: 8px;
}

label {
    font-weight: 600;
    font-size: 14px;
}

input, select {
    width: 100%;
    padding: 11px;
    border: 1px solid #dce1e9;
    border-radius: 6px;
    font-size: 14px;
}

button, .btn {
    padding: 10px 15px;
    border: none;
    border-radius: 6px;
    cursor: pointer;
    color: white;
    text-decoration: none;
    font-size: 13px;
}

.primary { background: #3157bd; }
.success { background: #159568; }
.warning { background: #df9826; }
.danger { background: #d94c4c; }

.actions {
    display: flex;
    gap: 7px;
    flex-wrap: wrap;
}

.submit {
    margin-top: 20px;
}

table {
    width: 100%;
    border-collapse: collapse;
}

th, td {
    text-align: left;
    padding: 13px;
    border-bottom: 1px solid #edf0f4;
}

th {
    background: #f7f8fb;
    color: #536078;
    font-size: 13px;
}

td {
    font-size: 14px;
}

.alert {
    padding: 12px;
    border-radius: 6px;
    margin-bottom: 18px;
}

.ok {
    background: #e5f7ee;
    color: #16764e;
}

.error {
    background: #fdeaea;
    color: #a52d2d;
}

@media(max-width: 700px) {
    .form-grid {
        grid-template-columns: 1fr;
    }

    .container {
        padding: 12px;
    }

    .card {
        overflow-x: auto;
    }
}
</style>
</head>

<body>

<div class="container">

    <div class="header">
        <div>
            <h1>Gestion des professeurs</h1>
            <p class="subtitle">
                Administration des enseignants et de leurs matières.
            </p>
        </div>
    </div>

    <% if (message != null) { %>
        <div class="alert ok">
            <%= esc(message) %>
        </div>
    <% } %>

    <% if (erreur != null) { %>
        <div class="alert error">
            <%= esc(erreur) %>
        </div>
    <% } %>

    <!-- FORMULAIRE PROFESSEUR -->

    <div class="card">

        <h2>
            <%= edition == null
                ? "Ajouter un professeur"
                : "Modifier un professeur" %>
        </h2>

        <form method="post"
              action="<%= ctx %>/admin/professeurs">

            <input type="hidden" name="action"
                value="<%= edition == null ? "ajouter" : "modifier" %>">

            <% if (edition != null) { %>
                <input type="hidden" name="idProf"
                       value="<%= esc(edition.getId()) %>">
            <% } %>

            <div class="form-grid">

                <div class="field">
                    <label>Nom</label>
                    <input type="text" name="nom"
                        value="<%= edition == null ? "" :
                            esc(edition.getNom()) %>"
                        required>
                </div>

                <div class="field">
                    <label>Prénom</label>
                    <input type="text" name="prenom"
                        value="<%= edition == null ? "" :
                            esc(edition.getPrenom()) %>"
                        required>
                </div>

                <div class="field">
                    <label>Adresse email</label>
                    <input type="email" name="email"
                        value="<%= edition == null ? "" :
                            esc(edition.getEmail()) %>"
                        required>
                </div>

                <% if (edition == null) { %>
                    <div class="field">
                        <label>Mot de passe initial</label>
                        <input type="password" name="motDePasse"
                               required>
                    </div>
                <% } %>

            </div>

            <div class="submit">
                <button class="primary" type="submit">
                    <%= edition == null ? "Ajouter le professeur" :
                        "Enregistrer les modifications" %>
                </button>

                <% if (edition != null) { %>
                    <a class="btn danger"
                       href="<%= ctx %>/admin/professeurs">
                        Annuler
                    </a>
                <% } %>
            </div>

        </form>
    </div>

    <!-- LISTE DES PROFESSEURS -->

    <div class="card">

        <h2>Liste des professeurs</h2>

        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Nom</th>
                    <th>Prénom</th>
                    <th>Email</th>
                    <th>Actions</th>
                </tr>
            </thead>

            <tbody>

            <% if (professeurs != null && !professeurs.isEmpty()) {
                for (IProfesseur p : professeurs) { %>

                <tr>
                    <td><%= esc(p.getId()) %></td>
                    <td><%= esc(p.getNom()) %></td>
                    <td><%= esc(p.getPrenom()) %></td>
                    <td><%= esc(p.getEmail()) %></td>

                    <td>
                        <div class="actions">

                            <a class="btn warning"
                               href="<%= ctx %>/admin/professeurs?modifier=<%= esc(p.getId()) %>">
                                Modifier
                            </a>

                            <form method="post"
                                  action="<%= ctx %>/admin/professeurs"
                                  onsubmit="return confirm('Supprimer ce professeur ?');">

                                <input type="hidden" name="action"
                                       value="supprimer">

                                <input type="hidden" name="idProf"
                                       value="<%= esc(p.getId()) %>">

                                <button class="danger" type="submit">
                                    Supprimer
                                </button>
                            </form>

                        </div>
                    </td>
                </tr>

            <%  }
               } else { %>

                <tr>
                    <td colspan="5">
                        Aucun professeur enregistré.
                    </td>
                </tr>

            <% } %>

            </tbody>
        </table>

    </div>

    <!-- ASSOCIATION PROFESSEUR MATIERE -->

    <div class="card">

        <h2>Associer une matière à un professeur</h2>

        <form method="post"
              action="<%= ctx %>/admin/professeurs">

            <input type="hidden" name="action"
                   value="associer">

            <div class="form-grid">

                <div class="field">
                    <label>Professeur</label>

                    <select name="idProf" required>
                        <option value="">Choisir un professeur</option>

                        <% if (professeurs != null) {
                            for (IProfesseur p : professeurs) { %>

                            <option value="<%= esc(p.getId()) %>">
                                <%= esc(p.getNom()) %>
                                <%= esc(p.getPrenom()) %>
                            </option>

                        <%  }
                           } %>
                    </select>
                </div>

                <div class="field">
                    <label>Matière</label>

                    <select name="idMatiere" required>
                        <option value="">Choisir une matière</option>

                        <% if (matieres != null) {
                            for (Map<String, Object> m : matieres) { %>

                            <option value="<%= m.get("id_matiere") %>">
                                <%= esc(String.valueOf(m.get("nom"))) %>
                            </option>

                        <%  }
                           } %>
                    </select>
                </div>

            </div>

            <div class="submit">
                <button class="success" type="submit">
                    Associer la matière
                </button>
            </div>

        </form>

    </div>

    <!-- ASSOCIATIONS EXISTANTES -->

    <div class="card">

        <h2>Associations existantes</h2>

        <table>
            <thead>
                <tr>
                    <th>Professeur</th>
                    <th>Matière</th>
                </tr>
            </thead>

            <tbody>

            <% if (associations != null && !associations.isEmpty()) {
                for (Map<String, Object> a : associations) { %>

                <tr>
                    <td><%= esc(String.valueOf(a.get("nomProf"))) %></td>
                    <td><%= esc(String.valueOf(a.get("nomMatiere"))) %></td>
                </tr>

            <%  }
               } else { %>

                <tr>
                    <td colspan="2">
                        Aucune association enregistrée.
                    </td>
                </tr>

            <% } %>

            </tbody>
        </table>

    </div>

</div>

</body>
</html>

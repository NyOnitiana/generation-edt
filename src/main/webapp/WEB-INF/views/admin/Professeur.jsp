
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
<title>Gestion des professeurs</title>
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
            <a class="selected" href="<%= ctx %>/admin/professeurs"><span class="nav-icon">♙</span>Gestion des professeurs</a>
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
        <span>Gestion des professeurs</span>
    </header>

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
    </main>

</body>
</html>

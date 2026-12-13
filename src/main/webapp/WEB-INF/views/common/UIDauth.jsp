<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
    <!DOCTYPE html>
    <html lang="fr">

    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <title>Connexion | Générateur d'emploi du temps</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/app.css">
    </head>

    <body class="auth-page">
        <main class="auth-card">
            <a class="brand auth-brand" href="${pageContext.request.contextPath}/">
                <img class="brand-mark" src="${pageContext.request.contextPath}/assets/images/logo.svg" alt="Logo du site" class="brand-mark">
                <span>
                    <strong>Générateur</strong> <small>d’Emploi du Temps</small>
                </span>
            </a>
            <p class="eyebrow">Espace sécurisé</p>
            <h1>Bienvenue</h1>
            <p class="auth-intro">Entrez votre identifiant pour accéder à votre espace.</p>
        <%-- Affichage des erreurs --%>
            <% if (request.getAttribute("erreur") !=null) { %>
                <p style="color:red;">
                    <%= request.getAttribute("erreur") %>
                </p>
                <% } %>
                    <form action="${pageContext.request.contextPath}/UIDauth" method="post" class="auth-form">

                        <label for="uid">Votre UID:</label>
                        <input type="text" id="uid" name="uid" placeholder="Entrez votre uid" required>

                        <button class="button" type="submit">Continuer <span aria-hidden="true">→</span></button>
                    </form>
            <p class="auth-footer"><a href="${pageContext.request.contextPath}/">← Retour à l'accueil</a></p>
        </main>
    </body>

    </html>

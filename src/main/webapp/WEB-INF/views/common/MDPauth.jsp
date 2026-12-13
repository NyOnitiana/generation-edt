<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8" %>

    <% String role=(String) session.getAttribute("pendingRole"); String identifiant=(String)
        session.getAttribute("pendingIdentifiant"); if(role==null || identifiant==null || (!"PROF".equals(role) &&
        !"ADMIN".equals(role))) { response.sendRedirect(request.getContextPath() + "/UIDauth" ); return; } String
        bienvenue="PROF" .equals(role) ? "Bienvenue Professeur !" : "Bienvenue Administrateur !" ; %>

        <!DOCTYPE html>

        <html lang="fr">

        <head>
            <meta charset="UTF-8">
            <meta name="viewport" content="width=device-width, initial-scale=1">
            <title>Mot de passe | Générateur d'emploi du temps</title>
            <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/app.css">
        </head>

        <body class="auth-page">
            <main class="auth-card">
                <a class="brand auth-brand" href="${pageContext.request.contextPath}/">
                    <img class="brand-mark" src="${pageContext.request.contextPath}/assets/images/logo.svg" alt="Logo du site" class="brand-mark">
                    <span>
                        <strong>Générateur</strong><small>d’Emploi du Temps</small>
                    </span>
                </a>
                <p class="eyebrow">Dernière étape</p>
                <h1>Votre mot de passe</h1>
                <h3 class="welcome-text">
                    <%= bienvenue %>
                </h3>
                <p class="identity">Identifiant : <strong><%= identifiant%></strong>
                </p>
                <% if (request.getAttribute("erreur") !=null) { %>
                    <p style="color: red;">
                        <%= request.getAttribute("erreur") %>
                    </p>
                <% } %>

                <form action="${pageContext.request.contextPath}/login" method="post" class="auth-form">
                    <label for="password">Mot de passe: </label>
                    <input type="password"
                           id="password"
                           name="password"
                           placeholder="Entrez mot de passe"
                           required
                    >

                    <button class="button" type="submit">Se connecter <span aria-hidden="true">→</span></button>
                </form>
                <p class="auth-footer"><a href="${pageContext.request.contextPath}/UIDauth">← Changer d'identifiant</a></p>
            </main>
        </body>

        </html>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Générateur d'emploi du temps</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/app.css">
</head>
<body>
<header class="site-header">
    <a class="brand" href="${pageContext.request.contextPath}/">
        <img class="brand-mark" src="${pageContext.request.contextPath}/assets/images/Logo.svg" alt="Logo du site" class="brand-mark">
        <span><strong>Générateur</strong><small>d’Emploi du Temps</small></span>
    </a>
    <nav class="main-nav" aria-label="Navigation principale">
        <a class="active" href="${pageContext.request.contextPath}/">Accueil</a>
        <a href="#">Emploi du Temps</a>
    </nav>
    <a class="button button-small" href="${pageContext.request.contextPath}/UIDauth">Se connecter</a>
</header>

<main>
    <section class="hero">
        <div class="hero-copy">
            <p class="eyebrow">Organisation universitaire simplifiée</p>
            <h1>Votre emploi du temps,<br><span>simplement organisé.</span></h1>
            <p class="hero-text">Consultez facilement vos horaires et commencez chaque journée avec une vision claire de vos cours.</p>
            <a class="button" href="#">Voir les emplois du temps <span aria-hidden="true">→</span></a>
        </div>
        <div class="hero-visual" aria-label="Aperçu d'un emploi du temps hebdomadaire">
            <div class="visual-window">
                <div class="visual-heading">
                    <span class="visual-dot"></span>
                    <span class="visual-dot"></span>
                    <span class="visual-dot"></span>
                    <strong>Mon emploi du temps</strong>
                </div>
                <div class="visual-grid visual-days">
                    <span></span><span>Lun</span><span>Mar</span><span>Mer</span><span>Jeu</span>
                </div>
                <div class="visual-grid">
                    <span>08:00</span><span class="class-blue">Algorithmique</span><span></span><span class="class-light">Anglais</span><span></span>
                </div>
                <div class="visual-grid">
                    <span>10:00</span><span></span><span class="class-light">Mathématiques</span><span></span><span class="class-blue">Réseaux</span>
                </div>
                <div class="visual-grid">
                    <span>14:00</span><span class="class-light">Base de données</span><span></span><span class="class-blue">Programmation</span><span></span>
                </div>
                <div class="visual-grid">
                    <span>16:00</span><span></span><span class="class-blue">Projet tutoré</span><span class="class-light">Physique</span><span></span>
                </div>
            </div>
        </div>
    </section>
</main>
</body>
</html>

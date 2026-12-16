<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <title>Indisponibilité</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/prof.css">
    </head>
    <body class="prof-form-page">
        <main class="prof-form-card">
            <a class="prof-brand" href="${pageContext.request.contextPath}/prof">
                <img src="${pageContext.request.contextPath}/assets/images/Logo.svg" alt="Logo du site">
                <span><strong>Générateur</strong><small>Emploi du temps</small></span>
            </a>
            <p class="prof-kicker">DISPONIBILITÉS</p>
            <h1>Signaler une indisponibilité</h1>
            <form method="post" action="indispo" class="prof-form">
                <label for="jour">Choisissez une date</label>
                <input type="date" id="jour" name="jour">
                <input class="prof-button prof-accept" type="submit" value="Valider">
            </form>
            <a class="prof-back-link" href="${pageContext.request.contextPath}/prof">Retour à mes propositions</a>
        </main>
    </body>
</html>

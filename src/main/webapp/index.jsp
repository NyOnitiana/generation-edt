
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Gestion des professeurs</title>
</head>

<body>

    <h2>Formulaire Professeur</h2>

    <form>

        <p>
            <label>ID :</label>
            <input type="number" name="id">
        </p>

        <p>
            <label>Nom :</label>
            <input type="text" name="nom">
        </p>

        <p>
            <label>Prénom :</label>
            <input type="text" name="prenom">
        </p>

        <p>
            <label>Mot de passe :</label>
            <input type="password" name="mdp">
        </p>
        
        <p>
            <label> E-mail:</label>
            <input type="email" id="email" name="email" readonly>
        </p>
        
        <p>
            <button type ="submit"> OK </button>
        </p>

    </form>
    <a href="${pageContext.request.contextPath}/professeur">prof</a>

</body>
</html>
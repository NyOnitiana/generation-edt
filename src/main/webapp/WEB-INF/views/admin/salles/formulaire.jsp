<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Formulaire salle</title>
</head>
<body>

    <h1>
        ${empty salle ? "Ajouter une salle" : "Modifier une salle"}
    </h1>

    <c:if test="${not empty erreur}">
        <p style="color:red;"><c:out value="${erreur}"/></p>
    </c:if>

    <form method="post"
          action="${pageContext.request.contextPath}${empty salle ? '/admin/salles/ajouter' : '/admin/salles/modifier'}">

        <c:if test="${not empty salle}">
            <input type="hidden" name="id" value="${salle.id}">
        </c:if>

        <label for="nom">Nom de la salle :</label>
        <input type="text" id="nom" name="nom"
               value="<c:out value='${salle.nom}'/>" required>
        <br><br>

        <label for="capacite">Capacité :</label>
        <input type="number" id="capacite" name="capacite"
               value="${salle.capacite}" min="1" required>
        <br><br>

        <label for="statut">Statut :</label>
        <select id="statut" name="statut" required>
            <option value="DISPONIBLE"
                ${empty salle || salle.statut == 'DISPONIBLE' ? 'selected' : ''}>
                Disponible
            </option>

            <option value="INDISPONIBLE"
                ${not empty salle && salle.statut == 'INDISPONIBLE' ? 'selected' : ''}>
                Indisponible
            </option>
        </select>
        <br><br>

        <button type="submit">Enregistrer</button>

    </form>

    <br>

    <a href="${pageContext.request.contextPath}/admin/salles">
        Retour à la liste
    </a>

</body>
</html>
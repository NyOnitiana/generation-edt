<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>

        <!DOCTYPE html>
        <html lang="fr">

        <head>
            <meta charset="UTF-8">
            <title>Formulaire semestre</title>
        </head>

        <body>

            <h1>Admin EDT</h1>
            <nav>
                <a href="${pageContext.request.contextPath}/admin/matieres">
                    Gestion des matières
                </a>
                <a href="${pageContext.request.contextPath}/admin/professeurs">
                    Gestion des professeurs
                </a>
                <a href="${pageContext.request.contextPath}/admin/semestres">
                    Gestion des semestres
                </a>
            </nav>
            <h2>
                ${empty semestre && empty param.id
                ? 'Ajouter un semestre'
                : 'Modifier un semestre'}
            </h2>

            <c:if test="${not empty erreur}">
                <p style="color:red">${erreur}</p>
            </c:if>

            <form method="POST"
                action="${pageContext.request.contextPath}${empty semestre && empty param.id ? '/admin/semestres/ajouter' : '/admin/semestres/modifier'}">

                <!-- ID nécessaire uniquement pour la modification -->
                <c:if test="${not empty semestre || not empty param.id}">
                    <input type="hidden" name="id" value="${not empty semestre ? semestre.idSemestre : param.id}">
                </c:if>

                <div>
                    <label for="nom">Type de semestre :</label>

                    <select name="nom" id="nom" required>

                        <option value="">-- Choisir --</option>

                        <option value="PAIR" ${param.nom=='PAIR' || (empty param.nom && semestre.nom=='PAIR' )
                            ? 'selected' : '' }>
                            Pair
                        </option>

                        <option value="IMPAIR" ${param.nom=='IMPAIR' || (empty param.nom && semestre.nom=='IMPAIR' )
                            ? 'selected' : '' }>
                            Impair
                        </option>

                    </select>
                </div>

                <br>

                <div>
                    <label for="dateDebut">Date de début :</label>

                    <input type="date" name="dateDebut" id="dateDebut"
                        value="${empty param.dateDebut ? semestre.dateDebut : param.dateDebut}" required>
                </div>

                <br>

                <div>
                    <label for="dateFin">Date de fin :</label>

                    <input type="date" name="dateFin" id="dateFin"
                        value="${empty param.dateFin ? semestre.dateFin : param.dateFin}" required>
                </div>

                <br>

                <button type="submit">
                    ${empty semestre && empty param.id
                    ? 'Ajouter'
                    : 'Enregistrer les modifications'}
                </button>

                <a href="${pageContext.request.contextPath}/admin/semestres">
                    Annuler
                </a>

            </form>

        </body>

        </html>
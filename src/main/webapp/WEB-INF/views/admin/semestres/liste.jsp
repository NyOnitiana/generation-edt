<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>

        <!DOCTYPE html>
        <html lang="fr">

        <head>
            <meta charset="UTF-8">
            <title>Gestion des semestres</title>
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

            <h2>Gestion des semestres</h2>

            <hr>

            <!-- Filtrer par type -->
            <form method="GET" action="${pageContext.request.contextPath}/admin/semestres">

                <label for="type">Filtrer par type :</label>

                <select name="type" id="type">
                    <option value="">Tous les semestres</option>

                    <option value="PAIR" ${param.type=='PAIR' ? 'selected' : '' }>
                        Pair
                    </option>

                    <option value="IMPAIR" ${param.type=='IMPAIR' ? 'selected' : '' }>
                        Impair
                    </option>
                </select>

                <button type="submit">Filtrer</button>

                <a href="${pageContext.request.contextPath}/admin/semestres">
                    Réinitialiser
                </a>
            </form>

            <hr>

            <table border="1" cellpadding="10" cellspacing="0">

                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Type</th>
                        <th>Date début</th>
                        <th>Date fin</th>
                        <th>Actions</th>
                    </tr>
                </thead>

                <tbody>

                    <c:forEach var="semestre" items="${semestres}">

                        <tr>

                            <td>${semestre.idSemestre}</td>

                            <td>${semestre.nom}</td>

                            <td>${semestre.dateDebut}</td>

                            <td>${semestre.dateFin}</td>

                            <td>

                                <a
                                    href="${pageContext.request.contextPath}/admin/semestres/modifier?id=${semestre.idSemestre}">
                                    Modifier
                                </a>

                                |

                                <form method="POST"
                                    action="${pageContext.request.contextPath}/admin/semestres/supprimer"
                                    style="display:inline"
                                    onsubmit="return confirm('Voulez-vous vraiment supprimer ce semestre ?');">

                                    <input type="hidden" name="id" value="${semestre.idSemestre}">

                                    <button type="submit">Supprimer</button>

                                </form>

                            </td>

                        </tr>

                    </c:forEach>

                    <c:if test="${empty semestres}">
                        <tr>
                            <td colspan="5">Aucun semestre trouvé.</td>
                        </tr>
                    </c:if>

                </tbody>

            </table>

        </body>

        </html>
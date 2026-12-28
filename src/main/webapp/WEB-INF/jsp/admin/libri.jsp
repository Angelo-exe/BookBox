<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <title>Admin - Gestione Libri</title>

    <!-- Favicon -->
    <link rel="icon" href="${pageContext.request.contextPath}/img/icona.png" type="image/png">

    <!-- CSS globale -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css?v=5">

    <!-- CSS specifico admin -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/libri.css?v=19">
</head>
<body>

<!-- HEADER ADMIN -->
<header class="admin-header">
    <h1>BookBox Admin</h1>

    <!-- Link rapido alla homepage -->
    <a href="${pageContext.request.contextPath}/homepage" style="color:#ff9900; text-decoration:none;">
         Torna alla Homepage
    </a>
</header>

<!-- CONTAINER PRINCIPALE (SIDEBAR + CONTENUTO) -->
<div class="admin-container">

    <!-- SIDEBAR -->
    <aside class="admin-sidebar">
        <ul>
            <li><a href="${pageContext.request.contextPath}/admin">Dashboard</a></li>
            <li><a href="${pageContext.request.contextPath}/admin/libri" class="active">📚 Gestione Libri</a></li>
            <li><a href="${pageContext.request.contextPath}/admin/utenti">👤 Gestione Utenti</a></li>
            <li><a href="${pageContext.request.contextPath}/admin/ordini">🛒 Gestione Ordini</a></li>
            <li><a href="${pageContext.request.contextPath}/admin/messaggi">✉️ Messaggi Contatti</a></li>
        </ul>
    </aside>

    <!-- CONTENUTO ADMIN -->
    <main class="admin-content">
        <h2>Gestione Libri</h2>

        <!-- Messaggi flash lato server -->
        <c:if test="${not empty sessionScope.libroErrore}">
            <div class="alert alert-danger">${sessionScope.libroErrore}</div>
            <c:remove var="libroErrore" scope="session"/>
        </c:if>

        <c:if test="${not empty sessionScope.libroSuccesso}">
            <div class="alert alert-success">${sessionScope.libroSuccesso}</div>
            <c:remove var="libroSuccesso" scope="session"/>
        </c:if>

        <c:if test="${not empty sessionScope.libroSuccessoElimina}">
            <div class="alert alert-success">${sessionScope.libroSuccessoElimina}</div>
            <c:remove var="libroSuccessoElimina" scope="session"/>
        </c:if>

        <!-- Pulsante aggiungi nuovo libro -->
        <a href="${pageContext.request.contextPath}/admin/libri?action=new" class="add-book">➕ Aggiungi nuovo libro</a>

        <!-- Tabella elenco libri -->
        <table>
            <thead>
            <tr>
                <th>ID</th>
                <th>Titolo</th>
                <th>Autore</th>
                <th>Prezzo</th>
                <th>Disponibilità</th>
                <th>Azioni</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="libro" items="${libri}">
                <tr>
                    <td data-label="ID">${libro.idLibro}</td>
                    <td data-label="Titolo">${libro.titolo}</td>
                    <td data-label="Autore">${libro.autore}</td>
                    <td data-label="Prezzo">${libro.prezzo} €</td>
                    <td data-label="Disponibilità">${libro.disponibilita}</td>
                    <td data-label="Azioni">
                        <a href="${pageContext.request.contextPath}/admin/libri?action=edit&id=${libro.idLibro}">Modifica</a> |
                        <a href="${pageContext.request.contextPath}/admin/libri?action=delete&id=${libro.idLibro}">Elimina</a>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </main>

</div>

<!-- Footer sticky -->
<footer class="site-footer">
    <jsp:include page="/WEB-INF/jsp/common/footer.jsp" />
</footer>

</body>
</html>

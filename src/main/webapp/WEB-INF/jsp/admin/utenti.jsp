<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <title>Admin - Gestione Utenti</title>

    <!-- Favicon -->
    <link rel="icon" href="${pageContext.request.contextPath}/img/icona.png" type="image/png">

    <!-- CSS globale -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css?v=5">

    <!-- CSS specifico admin -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/utenti.css?v=5">
</head>
<body>

<!-- HEADER ADMIN -->
<header class="admin-header">
    <h1>BookBox Admin</h1>
    <div>
        <!-- Link rapido alla homepage -->
        <a href="${pageContext.request.contextPath}/homepage" style="color:#ff9900; text-decoration:none;">
            Torna alla Homepage
        </a>
    </div>
</header>

<!-- CONTAINER PRINCIPALE (SIDEBAR + CONTENUTO) -->
<div class="admin-container">

    <!-- SIDEBAR -->
    <aside class="admin-sidebar" id="adminSidebar">
        <ul>
            <li><a href="${pageContext.request.contextPath}/admin">Dashboard</a></li>
            <li><a href="${pageContext.request.contextPath}/admin/libri">📚 Gestione Libri</a></li>
            <li><a href="${pageContext.request.contextPath}/admin/utenti" class="active">👤 Gestione Utenti</a></li>
            <li><a href="${pageContext.request.contextPath}/admin/ordini">🛒 Gestione Ordini</a></li>
            <li><a href="${pageContext.request.contextPath}/admin/messaggi">✉️ Messaggi Contatti</a></li>
        </ul>
    </aside>

    <!-- CONTENUTO ADMIN -->
    <main class="admin-content">
        <h2>Gestione Utenti</h2>

        <!-- Messaggi di successo/errore -->
        <c:if test="${not empty messaggioSuccesso}">
            <div class="alert alert-success">${messaggioSuccesso}</div>
        </c:if>

        <c:if test="${not empty messaggioErrore}">
            <div class="alert alert-danger">${messaggioErrore}</div>
        </c:if>

        <%-- Pulizia messaggi dalla sessione --%>
        <%
            session.removeAttribute("messaggioSuccesso");
            session.removeAttribute("messaggioErrore");
        %>

        <!-- Elenco utenti -->
        <section>
            <h3>Elenco utenti registrati</h3>
            <table>
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Email</th>
                    <th>Ruolo</th>
                    <th>Azioni</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="utente" items="${utenti}">
                    <tr>
                        <td data-label="ID">${utente.idUtente}</td>
                        <td data-label="Email">${utente.email}</td>
                        <td data-label="Ruolo">${utente.ruolo}</td>
                        <td data-label="Azioni">
                            <a href="${pageContext.request.contextPath}/admin/utenti?action=edit&id=${utente.idUtente}">Modifica</a> |
                            <a href="${pageContext.request.contextPath}/admin/utenti?action=delete&id=${utente.idUtente}">Elimina</a>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </section>
    </main>

</div>

<!-- Footer sticky -->
<footer class="site-footer">
    <jsp:include page="/WEB-INF/jsp/common/footer.jsp" />
</footer>

</body>
</html>

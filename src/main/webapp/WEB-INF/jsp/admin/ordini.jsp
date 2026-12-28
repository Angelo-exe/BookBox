<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <title>Admin - Gestione Ordini</title>

    <!-- Favicon -->
    <link rel="icon" href="${pageContext.request.contextPath}/img/icona.png" type="image/png">

    <!-- CSS globale -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css?v=5">
    <!-- CSS amministrazione aggiornato -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/ordini.css?v=4">
</head>
<body>

<!-- HEADER ADMIN -->
<header class="admin-header">
    <h1>BookBox Admin</h1>
    <div>
        <button class="menu-toggle" onclick="toggleMenu()">☰</button>
        <a href="${pageContext.request.contextPath}/homepage" style="color:#ff9900; text-decoration:none;">
             Torna alla Homepage
        </a>
    </div>
</header>

<!-- CONTAINER PRINCIPALE: sidebar + contenuto -->
<div class="admin-container">
    <!-- SIDEBAR -->
    <aside class="admin-sidebar" id="adminSidebar">
        <ul>
            <li><a href="${pageContext.request.contextPath}/admin">Dashboard</a></li>
            <li><a href="${pageContext.request.contextPath}/admin/libri">📚 Gestione Libri</a></li>
            <li><a href="${pageContext.request.contextPath}/admin/utenti">👤 Gestione Utenti</a></li>
            <li><a href="${pageContext.request.contextPath}/admin/ordini" class="active">🛒 Gestione Ordini</a></li>
            <li><a href="${pageContext.request.contextPath}/admin/messaggi">✉️ Messaggi Contatti</a></li>
        </ul>
    </aside>

    <!-- CONTENUTO ADMIN -->
    <main class="admin-content">
        <h2>Gestione Ordini</h2>

        <!-- Lista ordini -->
        <table>
            <thead>
            <tr>
                <th>ID Ordine</th>
                <th>ID Utente</th>
                <th>Totale</th>
                <th>Data</th>
                <th>Azioni</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="ordine" items="${ordini}">
                <tr>
                    <td data-label="ID Ordine">${ordine.idOrdine}</td>
                    <td data-label="ID Utente">${ordine.idUtente}</td>
                    <td data-label="Totale">${ordine.totale} €</td>
                    <td data-label="Data">${ordine.dataOrdineFormattata}</td>
                    <td data-label="Azioni">
                        <a href="${pageContext.request.contextPath}/admin/ordini/dettagli?id=${ordine.idOrdine}">
                            Vedi dettagli
                        </a>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>

        <!-- Link per tornare alla dashboard -->
        <p><a href="${pageContext.request.contextPath}/admin">⬅ Torna alla Dashboard</a></p>
    </main>
</div>

<!-- SCRIPT PER MENU MOBILE -->
<script>
    function toggleMenu() {
        document.getElementById("adminSidebar").classList.toggle("active");
    }
</script>

<!-- Footer -->
<jsp:include page="/WEB-INF/jsp/common/footer.jsp" />

</body>
</html>

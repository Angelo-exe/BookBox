<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <title>Dashboard Admin - BookBox</title>

    <!-- Favicon -->
    <link rel="icon" href="${pageContext.request.contextPath}/img/icona.png" type="image/png">

    <!-- CSS globale -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css?v=5">

    <!-- CSS specifico admin -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/admin.css?v=6">
</head>

<body>

<!-- HEADER ADMIN -->
<header class="admin-header">
    <h1>BookBox Admin</h1>

    <!-- Link rapido alla homepage -->
    <div>
        <a href="${pageContext.request.contextPath}/homepage" style="color:#ff9900; text-decoration:none;">
            Torna alla Homepage
        </a>
    </div>
</header>

<!--LAYOUT PRINCIPALE: SIDEBAR + CONTENUTO -->
<div class="admin-container">

    <!--SIDEBAR -->
    <aside class="admin-sidebar" id="adminSidebar">
        <ul>
            <li><a href="${pageContext.request.contextPath}/admin" class="active">Dashboard</a></li>
            <li><a href="${pageContext.request.contextPath}/admin/libri">📚 Gestione Libri</a></li>
            <li><a href="${pageContext.request.contextPath}/admin/utenti">👤 Gestione Utenti</a></li>
            <li><a href="${pageContext.request.contextPath}/admin/ordini">🛒 Gestione Ordini</a></li>
            <li><a href="${pageContext.request.contextPath}/admin/messaggi">✉️ Messaggi Contatti</a></li>
        </ul>
    </aside>

    <!-- CONTENUTO ADMIN -->
    <main class="admin-content">
        <h2>Benvenuto nella Dashboard</h2>
        <p>Da qui puoi gestire libri, utenti e controllare le statistiche della piattaforma.</p>
    </main>
</div>

<!-- FOOTER -->
<jsp:include page="/WEB-INF/jsp/common/footer.jsp" />

</body>
</html>

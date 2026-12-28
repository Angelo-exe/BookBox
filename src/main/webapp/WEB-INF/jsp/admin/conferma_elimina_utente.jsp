<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <title>Conferma Eliminazione Utente - Admin</title>

    <!-- Favicon -->
    <link rel="icon" href="${pageContext.request.contextPath}/img/icona.png" type="image/png">

    <!-- CSS globale -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css?v=5">

    <!-- CSS specifico admin -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/conferma_elimina_utente.css">

    <!-- JS validazione -->
    <script src="${pageContext.request.contextPath}/js/admin/conferma_elimina_utente.js" defer></script>
</head>
<body>
<div class="admin-container">
    <h1>Conferma Eliminazione Utente</h1>

    <nav>
        <a href="${pageContext.request.contextPath}/admin">Dashboard</a>
        <a href="${pageContext.request.contextPath}/admin/utenti">Gestione Utenti</a>
        <a href="${pageContext.request.contextPath}/homepage">Torna alla Homepage</a>
    </nav>

    <section>
        <p>Sei sicuro di voler eliminare l'utente:</p>

        <ul class="utente-info">
            <li><strong>ID:</strong> ${utente.idUtente}</li>
            <li><strong>Email:</strong> ${utente.email}</li>
            <li><strong>Username:</strong> ${utente.username}</li>
            <li><strong>Ruolo:</strong> ${utente.ruolo}</li>
        </ul>

        <form action="${pageContext.request.contextPath}/admin/utenti" method="post" class="form-admin" onsubmit="return confermaEliminazione();">
            <input type="hidden" name="action" value="delete">
            <input type="hidden" name="id" value="${utente.idUtente}">

            <div class="form-buttons">
                <button type="submit" class="btn-confirm">Conferma Eliminazione</button>
                <a href="${pageContext.request.contextPath}/admin/utenti" class="btn-cancel">Annulla</a>
            </div>
        </form>
    </section>
</div>
</body>
</html>

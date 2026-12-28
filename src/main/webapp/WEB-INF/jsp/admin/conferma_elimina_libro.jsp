<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <title>Conferma Eliminazione - BookBox</title>

    <!-- Favicon -->
    <link rel="icon" href="${pageContext.request.contextPath}/img/icona.png" type="image/png">

    <!-- CSS globale -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css?v=5">

    <!-- CSS specifico admin -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/conferma_elimina_libro.css?v=2">

    <!-- JS validazione lato client -->
    <script src="${pageContext.request.contextPath}/js/admin/conferma_elimina_libro.js?v=2" defer></script>
</head>
<body>
<div class="admin-container">
    <h2>Sei sicuro di voler eliminare il libro?</h2>

    <p><strong>${libro.titolo}</strong> di ${libro.autore}</p>

    <form action="${pageContext.request.contextPath}/admin/libri" method="post" id="formEliminaLibro">
        <input type="hidden" name="action" value="confirmDelete"/>
        <input type="hidden" name="id" value="${libro.idLibro}"/>

        <div class="form-actions">
            <button type="submit" class="btn-confirm">Conferma Eliminazione</button>
            <a href="${pageContext.request.contextPath}/admin/libri" class="btn-cancel">Annulla</a>
        </div>
    </form>
</div>
</body>
</html>

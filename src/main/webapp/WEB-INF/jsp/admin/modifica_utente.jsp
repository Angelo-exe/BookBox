<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <title>Modifica Utente - Admin</title>

    <!-- Favicon -->
    <link rel="icon" href="${pageContext.request.contextPath}/img/icona.png" type="image/png">

    <!-- CSS globale -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css?v=5">

    <!-- CSS specifico admin -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/modifica_utente.css?v=2">

    <!-- JS validazione -->
    <script src="${pageContext.request.contextPath}/js/admin/modifica_utente.js?v=2" defer></script>
</head>
<body>
<div class="admin-container">
    <h1>Modifica Utente</h1>

    <nav>
        <a href="${pageContext.request.contextPath}/admin">Dashboard</a>
        <a href="${pageContext.request.contextPath}/admin/utenti">Gestione Utenti</a>
        <a href="${pageContext.request.contextPath}/homepage">Torna alla Homepage</a>
    </nav>

    <section>
        <!-- Messaggi lato server -->
        <c:if test="${not empty errore}">
            <p class="error-message">${errore}</p>
        </c:if>

        <form action="${pageContext.request.contextPath}/admin/utenti" method="post" class="form-admin" onsubmit="return validaUtenteForm()" novalidate>
            <input type="hidden" name="action" value="update">
            <input type="hidden" name="id" value="${utente.idUtente}">

            <p>
                <label>Username:</label>
                <input type="text" name="username" id="username" value="${utente.username}" required>
            <div class="error-message" id="username-error"></div>
            </p>

            <p>
                <label>Nome:</label>
                <input type="text" name="nome" id="nome" value="${utente.nome}" required>
            <div class="error-message" id="nome-error"></div>
            </p>

            <p>
                <label>Cognome:</label>
                <input type="text" name="cognome" id="cognome" value="${utente.cognome}" required>
            <div class="error-message" id="cognome-error"></div>
            </p>

            <p>
                <label>Email:</label>
                <input type="email" name="email" id="email" value="${utente.email}" required>
            <div class="error-message" id="email-error"></div>
            </p>

            <p>
                <label>Telefono:</label>
                <input type="text" name="numero_telefono" id="numero_telefono" value="${utente.numero_telefono}">
            <div class="error-message" id="numero_telefono-error"></div>
            </p>

            <p>
                <label>Ruolo:</label>
                <select name="ruolo" id="ruolo" required>
                    <option value="registrato" <c:if test="${utente.ruolo == 'registrato'}">selected</c:if>>Registrato</option>
                    <option value="admin" <c:if test="${utente.ruolo == 'admin'}">selected</c:if>>Admin</option>
                </select>
            <div class="error-message" id="ruolo-error"></div>
            </p>

            <p class="form-buttons">
                <button type="submit">Salva Modifiche</button>
                <a href="${pageContext.request.contextPath}/admin/utenti">Annulla</a>
            </p>
        </form>
    </section>
</div>
</body>
</html>

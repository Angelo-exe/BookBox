<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <title>Profilo Utente - BookBox</title>

    <!-- Favicon -->
    <link rel="icon" href="${pageContext.request.contextPath}/img/icona.png" type="image/png">

    <!-- CSS globale -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css?v=5">

    <!-- CSS specifico profilo -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/profilo.css?v=3">

    <!-- JS validazione profilo -->
    <script src="${pageContext.request.contextPath}/js/profilo.js?v=3" defer></script>
</head>

<body>
<div class="profile-container">
    <h1>Profilo Utente</h1>

    <!-- Messaggi di successo o errore -->
    <c:if test="${not empty messaggio}">
        <p class="messaggio">${messaggio}</p>
    </c:if>

    <c:if test="${not empty errore}">
        <p class="errore">${errore}</p>
    </c:if>

    <!-- Info utente -->
    <div class="profile-info">
        <p><strong>Username:</strong> ${utente.username}</p>
    </div>

    <!-- Form aggiornamento -->
    <form action="${pageContext.request.contextPath}/profilo" method="post" onsubmit="return validaProfilo()" novalidate>
        <label for="nome">Nome: </label>
        <input type="text" name="nome" id="nome" value="${utente.nome}" required/>
        <div class="error-message" id="nome-error"></div>

        <label for="cognome">Cognome: </label>
        <input type="text" name="cognome" id="cognome" value="${utente.cognome}" required/>
        <div class="error-message" id="cognome-error"></div>

        <label for="email">Email: </label>
        <input type="email" name="email" id="email" value="${utente.email}" required/>
        <div class="error-message" id="email-error"></div>

        <label for="numero_telefono">Telefono: </label>
        <input type="tel" name="numero_telefono" id="numero_telefono" value="${utente.numero_telefono}" required/>
        <div class="error-message" id="numero_telefono-error"></div>

        <button type="submit">Aggiorna Profilo</button>
    </form>

    <!-- Link azioni -->
    <div class="profile-actions">
        <a href="${pageContext.request.contextPath}/libri">Torna al catalogo</a>
        <a href="${pageContext.request.contextPath}/storico-ordini">Storico ordini</a>
        <a href="${pageContext.request.contextPath}/homepage">Torna alla homepage</a>

    </div>
</div>

<!-- Footer -->
<jsp:include page="/WEB-INF/jsp/common/footer.jsp" />

</body>
</html>

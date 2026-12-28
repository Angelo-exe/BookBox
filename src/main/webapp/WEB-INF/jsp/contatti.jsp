<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="it">

<head>
    <meta charset="UTF-8">
    <title>Contatti - BookBox</title>

    <!-- Favicon -->
    <link rel="icon" href="${pageContext.request.contextPath}/img/icona.png" type="image/png">

    <!-- CSS globale -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css?v=5">

    <!-- CSS header/ricerca suggerimenti -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/suggerimenti.css?v=3">

    <!-- CSS specifico pagina contatti -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/contatti.css?v=8.1">

    <!-- JS specifico pagina contatti -->
    <script src="${pageContext.request.contextPath}/js/contatti.js?v=3" defer></script>
</head>

<body>

<!-- Header comune -->
<jsp:include page="/WEB-INF/jsp/common/header.jsp" />

<main class="container contatti-page">
    <h1>Contattaci</h1>
    <form id="contattiForm" action="contatti" method="post" novalidate>
        <label for="nome">Nome:</label>
        <input type="text" id="nome" name="nome" required>

        <label for="email">Email:</label>
        <input type="email" id="email" name="email" required>

        <label for="messaggio">Messaggio:</label>
        <textarea id="messaggio" name="messaggio" rows="5" required></textarea>

        <button type="submit">Invia</button>
    </form>

    <!-- Messaggi lato server -->
    <c:if test="${not empty messaggioConferma}">
        <p class="successo">${messaggioConferma}</p>
    </c:if>

    <c:if test="${not empty messaggioErrore}">
        <p class="errore">${messaggioErrore}</p>
    </c:if>
</main>

<!-- Footer comune -->
<jsp:include page="/WEB-INF/jsp/common/footer.jsp" />

<!-- Inclusione modale logout comune -->
<jsp:include page="/WEB-INF/jsp/common/logout.jsp" />

<!-- Script comuni -->
<script src="${pageContext.request.contextPath}/js/menu.js"></script>

<script>
    window.contextPath = "${pageContext.request.contextPath}";
</script>

<script src="${pageContext.request.contextPath}/js/logout.js?v=3" defer></script>
<script src="${pageContext.request.contextPath}/js/ricerca.js?v=6"></script>

</body>
</html>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <title>Privacy - BookBox</title>

    <!-- Favicon -->
    <link rel="icon" href="${pageContext.request.contextPath}/img/icona.png" type="image/png">

    <!-- CSS globale -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css?v=5">

    <!-- CSS header/ricerca suggerimenti -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/suggerimenti.css?v=3">

    <!-- CSS specifico chi siamo -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/chi-siamo.css?v=2">
</head>
<body>

<!-- Header -->
<jsp:include page="/WEB-INF/jsp/common/header.jsp" />

<main class="chi-siamo-container">
    <h1>Privacy</h1>
    <section class="descrizione">
        <p>Su <strong>BookBox</strong> rispettiamo la tua privacy. Tutti i dati personali raccolti sono utilizzati esclusivamente per completare gli ordini e migliorare i nostri servizi.</p>
        <p>I dati non vengono condivisi con terze parti senza il tuo consenso, tranne nei casi previsti dalla legge.</p>
        <p>Puoi richiedere la modifica o la cancellazione dei tuoi dati contattando il nostro servizio clienti.</p>
        <p>Utilizziamo cookie e strumenti di tracciamento per analizzare l’utilizzo del sito e migliorare l’esperienza degli utenti.</p>
        <p>I dati vengono conservati in maniera sicura e protetta secondo le normative vigenti sulla protezione dei dati personali.</p>
        <p>Ogni utente ha il diritto di accedere, rettificare o cancellare i propri dati in qualsiasi momento.</p>
    </section>
</main>

<!-- Footer -->
<jsp:include page="/WEB-INF/jsp/common/footer.jsp" />

<!-- Modal logout -->
<jsp:include page="/WEB-INF/jsp/common/logout.jsp" />

<!-- Script vari -->
<script src="${pageContext.request.contextPath}/js/menu.js"></script>
<script>
    window.contextPath = "${pageContext.request.contextPath}";
</script>
<script src="${pageContext.request.contextPath}/js/logout.js?v=3" defer></script>
<script src="${pageContext.request.contextPath}/js/ricerca.js?v=6"></script>

</body>
</html>

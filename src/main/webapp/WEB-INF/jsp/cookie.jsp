<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <title>Cookie - BookBox</title>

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

<!-- Header comune -->
<jsp:include page="/WEB-INF/jsp/common/header.jsp" />

<main class="chi-siamo-container">
    <h1>Cookie</h1>
    <section class="descrizione">
        <p>Il nostro sito utilizza cookie per migliorare la tua esperienza di navigazione.</p>
        <ul>
            <li>Cookie funzionali: necessari per il corretto funzionamento del sito e per mantenere la sessione dell’utente.</li>
            <li>Cookie analitici: raccolgono dati anonimi sull’utilizzo del sito per ottimizzare contenuti e servizi.</li>
            <li>Cookie di marketing: ci aiutano a mostrarti contenuti e pubblicità pertinenti.</li>
            <li>Cookie di terze parti: per integrazioni con social media o piattaforme pubblicitarie esterne.</li>
        </ul>
        <p>Puoi gestire le tue preferenze sui cookie direttamente nelle impostazioni del browser. Disattivare alcuni cookie può influire su alcune funzionalità del sito.</p>
        <p>Continuando a navigare sul sito, acconsenti all’uso dei cookie come descritto nella presente informativa.</p>
    </section>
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

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <title>Chi Siamo - BookBox</title>

    <!-- Favicon -->
    <link rel="icon" href="${pageContext.request.contextPath}/img/icona.png" type="image/png">

    <!-- CSS globale -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css?v=5">

    <!-- CSS header/ricerca suggerimenti -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/suggerimenti.css?v=3">

    <!-- CSS specifico chi siamo -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/chi-siamo.css?v=3">

    <%--    <!-- JS specifico pagina chi siamo -->--%>
    <%--    <script src="${pageContext.request.contextPath}/js/chi-siamo.js" defer></script>--%>
</head>
<body>

<!-- Header comune -->
<jsp:include page="/WEB-INF/jsp/common/header.jsp" />

<main class="chi-siamo-container">
    <h1>Chi Siamo</h1>

    <!-- Sezione descrizione -->
    <section class="descrizione">
        <p>
            Benvenuti su <strong>BookBox</strong>, il tuo negozio online di libri preferito!
            Dal 2020, ci dedichiamo a portare la letteratura direttamente a casa tua,
            offrendo una vasta selezione di titoli, dalle ultime novità ai classici intramontabili.
        </p>
        <p>
            La nostra missione è semplice: rendere la lettura accessibile, veloce e piacevole.
            Con BookBox puoi esplorare generi diversi, scoprire offerte speciali e trovare
            consigli dai nostri esperti di libri.
        </p>
        <p>
            Siamo orgogliosi del nostro servizio clienti: il nostro team è sempre pronto
            ad aiutarti e a guidarti nella scelta del libro perfetto.
        </p>
    </section>

    <!-- Sezione valori -->
    <section class="valori">
        <h2>I nostri valori</h2>
        <ul>
            <li>Passione per la lettura</li>
            <li>Servizio clienti eccellente</li>
            <li>Offerte e promozioni sempre aggiornate</li>
            <li>Consegne rapide e sicure</li>
        </ul>
    </section>
</main>

<!-- Footer comune -->
<jsp:include page="/WEB-INF/jsp/common/footer.jsp" />

<!-- Inclusione modale logout comune -->
<jsp:include page="/WEB-INF/jsp/common/logout.jsp" />

<!-- Script comuni -->
<script src="${pageContext.request.contextPath}/js/menu.js"></script>
<script src="${pageContext.request.contextPath}/js/logout.js?v=3" defer></script>

<script>
    window.contextPath = "${pageContext.request.contextPath}";
</script>
<script src="${pageContext.request.contextPath}/js/ricerca.js?v=6"></script>
</body>
</html>

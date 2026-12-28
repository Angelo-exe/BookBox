<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <title>Termini e Condizioni - BookBox</title>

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
    <h1>Termini e Condizioni</h1>
    <section class="descrizione">
        <p>L’utilizzo di <strong>BookBox</strong> implica l’accettazione dei seguenti termini e condizioni:</p>
        <ul>
            <li>Tutti gli ordini devono essere completati con informazioni corrette.</li>
            <li>Ci riserviamo il diritto di modificare i prezzi e le offerte senza preavviso.</li>
            <li>I contenuti del sito sono protetti da copyright e non possono essere copiati senza autorizzazione.</li>
            <li>Gli utenti sono responsabili delle proprie credenziali di accesso e della sicurezza del proprio account.</li>
            <li>Eventuali resi e rimborsi seguono le condizioni indicate nelle politiche di vendita.</li>
            <li>BookBox non si assume responsabilità per danni derivanti da un uso improprio del sito o dei servizi.</li>
        </ul>
        <br>
        <p>Leggere attentamente questi termini prima di effettuare acquisti sul sito.</p>
    </section>
</main>

<!-- Footer -->
<jsp:include page="/WEB-INF/jsp/common/footer.jsp" />

<!-- Modal logout: necessario per il JS -->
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

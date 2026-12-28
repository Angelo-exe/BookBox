<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <title>FAQ - BookBox</title>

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
    <h1>FAQ</h1>
    <section class="descrizione">
        <p><strong>D: Come posso ordinare un libro?</strong></p>
        <p>R: Puoi aggiungere i libri al carrello e procedere al pagamento seguendo le istruzioni.</p>

        <p><strong>D: Quali sono i metodi di pagamento accettati?</strong></p>
        <p>R: Accettiamo carte di credito, PayPal e bonifico bancario.</p>

        <p><strong>D: Quanto tempo ci vuole per la consegna?</strong></p>
        <p>R: Le consegne standard richiedono 3-5 giorni lavorativi.</p>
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

<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <title>Novità - BookBox</title>

    <!-- Favicon -->
    <link rel="icon" href="${pageContext.request.contextPath}/img/icona.png" type="image/png">

    <!-- CSS globale -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css?v=5">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/suggerimenti.css?v=3">

    <!-- CSS specifico novità -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/novita.css?v=7">

    <!-- JS gestione filtri AJAX -->
    <script src="${pageContext.request.contextPath}/js/novita.js?v=2" defer></script>
</head>
<body>

<!-- Header -->
<jsp:include page="/WEB-INF/jsp/common/header.jsp" />

<section class="section-libri">
    <h1>Novità</h1>

    <div class="libri-container">
        <!-- FILTRI RADIO NOVITÀ -->
        <aside class="filters-column">
            <h2>Ordina novità</h2>
            <form id="filtersForm" method="get" action="${pageContext.request.contextPath}/novita">
                <div class="filter-group">
                    <label>
                        <input type="radio" name="ordine" value="desc"
                               <c:if test="${selectedOrdine == 'desc' || empty selectedOrdine}">checked</c:if> >
                        Dal più recente
                    </label>
                    <label>
                        <input type="radio" name="ordine" value="asc"
                               <c:if test="${selectedOrdine == 'asc'}">checked</c:if> >
                        Dal meno recente
                    </label>
                </div>
            </form>
        </aside>

        <!-- GRIGLIA LIBRI (popolata da JS) -->
        <div class="book-grid">
            <!-- Contenuto caricato dinamicamente tramite AJAX -->
        </div>
    </div>
</section>

<!-- Footer -->
<jsp:include page="/WEB-INF/jsp/common/footer.jsp" />

<!-- Modal logout -->
<jsp:include page="/WEB-INF/jsp/common/logout.jsp" />

<!-- Script vari -->
<script src="${pageContext.request.contextPath}/js/menu.js"></script>
<script src="${pageContext.request.contextPath}/js/ricerca.js"></script>
<script src="${pageContext.request.contextPath}/js/logout.js?v=3" defer></script>

<script>
    window.contextPath = "${pageContext.request.contextPath}";
</script>

</body>
</html>

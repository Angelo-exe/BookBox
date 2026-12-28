<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <title>Libri Consigliati - BookBox</title>

    <!-- Favicon -->
    <link rel="icon" href="${pageContext.request.contextPath}/img/icona.png" type="image/png">

    <!-- CSS -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css?v=5">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/suggerimenti.css?v=3">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/consigliati.css?v=7">

    <!-- JS gestione filtri AJAX -->
    <script src="${pageContext.request.contextPath}/js/consigliati.js?v=6" defer></script>
</head>

<jsp:include page="/WEB-INF/jsp/common/header.jsp" />

<body>
<section class="section-libri">
    <h1>Libri Consigliati</h1>

    <div class="libri-container">
        <!-- FILTRI RADIO-->
        <aside class="filters-column">
            <h2>Filtra consigliati</h2>
            <form id="filtersForm" method="get" action="${pageContext.request.contextPath}/consigliati">
                <div class="filter-group">
                    <label>
                        <input type="radio" name="filtro" value="staff"
                               <c:if test="${selectedFiltro == 'staff' || empty selectedFiltro}">checked</c:if>>
                        Dallo staff
                    </label>
                    <label>
                        <input type="radio" name="filtro" value="vendite"
                               <c:if test="${selectedFiltro == 'vendite'}">checked</c:if>>
                        In base al numero di vendite
                    </label>
                </div>
            </form>
        </aside>

        <!-- GRIGLIA LIBRI -->
        <div class="book-grid">
            <c:forEach var="libro" items="${libri}">
                <div class="book-card">
                    <!-- COPERTINA O PLACEHOLDER -->
                    <c:choose>
                        <c:when test="${not empty libro.immagine}">
                            <img src="${pageContext.request.contextPath}/cover/${fn:substringAfter(libro.immagine,'/covers/')}"

                                 alt="Copertina di ${libro.titolo}" class="book-cover"/>
                        </c:when>
                        <c:otherwise>
                            <div class="placeholder-img">Nessuna immagine disponibile</div>
                        </c:otherwise>
                    </c:choose>

                    <!-- Titolo e autore -->
                    <h3><c:out value="${libro.titolo}" default="Titolo non disponibile"/></h3>
                    <p class="autore"><c:out value="${libro.autore}" default="Autore sconosciuto"/></p>

                    <!-- Prezzo -->
                    <p class="price">
                        <c:choose>
                            <c:when test="${not empty libro.prezzoScontato and libro.prezzoScontato < libro.prezzo}">
                                <span class="original-price">
                                    € <fmt:formatNumber value="${libro.prezzo}" type="number" minFractionDigits="2" maxFractionDigits="2"/>
                                </span>
                                <span class="discount-percent">
                                    -<fmt:formatNumber value="${libro.percentualeSconto}" type="number" maxFractionDigits="0"/>%
                                </span>
                                <span class="discounted-price">
                                    € <fmt:formatNumber value="${libro.prezzoScontato}" type="number" minFractionDigits="2" maxFractionDigits="2"/>
                                </span>
                            </c:when>
                            <c:when test="${not empty libro.prezzo}">
                                € <fmt:formatNumber value="${libro.prezzo}" type="number" minFractionDigits="2" maxFractionDigits="2"/>
                            </c:when>
                            <c:otherwise>Non disponibile</c:otherwise>
                        </c:choose>
                    </p>

                    <!-- Azioni -->
                    <div class="book-actions">
                        <a href="${pageContext.request.contextPath}/libri?id=${libro.idLibro}" class="btn-detail">Dettagli</a>
                        <form action="${pageContext.request.contextPath}/carrello" method="post">
                            <input type="hidden" name="idLibro" value="${libro.idLibro}"/>
                            <button type="submit" class="btn-cart">Aggiungi</button>
                        </form>
                    </div>
                </div>
            </c:forEach>
        </div>
    </div>
</section>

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

<script src="${pageContext.request.contextPath}/js/ricerca.js"></script>
</body>
</html>

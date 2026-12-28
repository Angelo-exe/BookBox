<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <title>Catalogo Libri - BookBox</title>

    <!-- Favicon -->
    <link rel="icon" href="${pageContext.request.contextPath}/img/icona.png" type="image/png">

    <!-- CSS globale e specifico libri -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css?v=5">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/suggerimenti.css?v=3">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/libri.css?v=15.5">

    <!-- JS gestione filtri AJAX e dropdown -->
    <script src="${pageContext.request.contextPath}/js/libri.js?v=11" defer></script>
</head>

<jsp:include page="/WEB-INF/jsp/common/header.jsp" />

<body>
<section class="section-libri">
    <h1>Catalogo Libri</h1>

    <div class="libri-container">
        <!-- Colonna filtri -->
        <aside class="filters-column">
            <h2>Filtro</h2>
            <form id="filtersForm" method="get" action="${pageContext.request.contextPath}/libri">
                <!-- Ordina per nome -->
                <div class="filter-group">
                    <button type="button" class="filter-toggle">Ordina per nome
                        <svg width="12" height="12" viewBox="0 0 24 24"><path d="M7 10l5 5 5-5z"/></svg>
                    </button>
                    <div class="filter-options">
                        <label><input type="radio" name="ordina" value="default"
                                      <c:if test="${selectedOrdina == 'default' || empty selectedOrdina}">checked</c:if>> Predefinito</label>
                        <label><input type="radio" name="ordina" value="a-z"
                                      <c:if test="${selectedOrdina == 'a-z'}">checked</c:if>> Titolo A-Z</label>
                        <label><input type="radio" name="ordina" value="z-a"
                                      <c:if test="${selectedOrdina == 'z-a'}">checked</c:if>> Titolo Z-A</label>
                    </div>
                </div>

                <!-- Prezzi -->
                <div class="filter-group">
                    <button type="button" class="filter-toggle">Prezzi
                        <svg width="12" height="12" viewBox="0 0 24 24"><path d="M7 10l5 5 5-5z"/></svg>
                    </button>
                    <div class="filter-options">
                        <label><input type="checkbox" name="prezzo" value="0"
                                      <c:if test="${fn:contains(selectedPrezzi, '0')}">checked</c:if>> Gratuito</label>
                        <label><input type="checkbox" name="prezzo" value="5"
                                      <c:if test="${fn:contains(selectedPrezzi, '5')}">checked</c:if>>< 5 euro</label>
                        <label><input type="checkbox" name="prezzo" value="5-10"
                                      <c:if test="${fn:contains(selectedPrezzi, '5-10')}">checked</c:if>> 5-10 euro</label>
                        <label><input type="checkbox" name="prezzo" value="10-20"
                                      <c:if test="${fn:contains(selectedPrezzi, '10-20')}">checked</c:if>> 10-20 euro</label>
                        <label><input type="checkbox" name="prezzo" value="20-40"
                                      <c:if test="${fn:contains(selectedPrezzi, '20-40')}">checked</c:if>> 20-40 euro</label>
                        <label><input type="checkbox" name="prezzo" value=">40"
                                      <c:if test="${fn:contains(selectedPrezzi, '>40')}">checked</c:if>> >40 euro</label>
                        <label><input type="checkbox" name="prezzo" value="any"
                                      <c:if test="${empty selectedPrezzi}">checked</c:if>> Qualsiasi</label>
                    </div>
                </div>

                <!-- Genere -->
                <div class="filter-group">
                    <button type="button" class="filter-toggle">Genere
                        <svg width="12" height="12" viewBox="0 0 24 24"><path d="M7 10l5 5 5-5z"/></svg>
                    </button>
                    <div class="filter-options">
                        <label><input type="checkbox" name="genere" value="Narrativa"
                                      <c:if test="${fn:contains(selectedGeneri, 'Narrativa')}">checked</c:if>> Narrativa</label>
                        <label><input type="checkbox" name="genere" value="Fantasy"
                                      <c:if test="${fn:contains(selectedGeneri, 'Fantasy')}">checked</c:if>> Fantasy</label>
                        <label><input type="checkbox" name="genere" value="Thriller"
                                      <c:if test="${fn:contains(selectedGeneri, 'Thriller')}">checked</c:if>> Thriller</label>
                        <label><input type="checkbox" name="genere" value="Saggistica"
                                      <c:if test="${fn:contains(selectedGeneri, 'Saggistica')}">checked</c:if>> Saggistica</label>
                        <label><input type="checkbox" name="genere" value="Romance"
                                      <c:if test="${fn:contains(selectedGeneri, 'Romance')}">checked</c:if>> Romance</label>
                        <label><input type="checkbox" name="genere" value="Horror"
                                      <c:if test="${fn:contains(selectedGeneri, 'Horror')}">checked</c:if>> Horror</label>
                        <label><input type="checkbox" name="genere" value="Fantascienza"
                                      <c:if test="${fn:contains(selectedGeneri, 'Fantascienza')}">checked</c:if>> Fantascienza</label>
                        <label><input type="checkbox" name="genere" value="Biografia"
                                      <c:if test="${fn:contains(selectedGeneri, 'Biografia')}">checked</c:if>> Biografia</label>
                        <label><input type="checkbox" name="genere" value="Autoaiuto"
                                      <c:if test="${fn:contains(selectedGeneri, 'Autoaiuto')}">checked</c:if>> Autoaiuto</label>
                        <label><input type="checkbox" name="genere" value="Tutti"
                                      <c:if test="${empty selectedGeneri}">checked</c:if>> Tutti</label>
                    </div>
                </div>
            </form>
        </aside>

        <!-- Griglia libri -->
        <div class="book-grid">
            <c:forEach var="libro" items="${libri}">
                <div class="book-card">
                    <c:choose>
                        <c:when test="${not empty libro.immagine}">
                            <img src="${pageContext.request.contextPath}/cover/${fn:substringAfter(libro.immagine,'/covers/')}"
                                 alt="Copertina di ${libro.titolo}" class="book-cover"/>
                        </c:when>
                        <c:otherwise>
                            <div class="placeholder-img">Nessuna immagine disponibile</div>
                        </c:otherwise>
                    </c:choose>

                    <h3><c:out value="${libro.titolo}" default="Titolo non disponibile"/></h3>
                    <p class="autore"><c:out value="${libro.autore}" default="Autore sconosciuto"/></p>

                    <p class="price">
                        <c:choose>
                            <c:when test="${not empty libro.prezzoScontato and libro.prezzoScontato < libro.prezzo}">
                                <span class="original-price">€ <c:out value="${libro.prezzo}"/></span>
                                <span class="discount-percent">-<c:out value="${libro.percentualeSconto}"/>%</span>
                                <span class="discounted-price">€ <c:out value="${libro.prezzoScontato}"/></span>
                            </c:when>
                            <c:when test="${not empty libro.prezzo}">
                                € <c:out value="${libro.prezzo}"/>
                            </c:when>
                            <c:otherwise>Non disponibile</c:otherwise>
                        </c:choose>
                    </p>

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

<!-- Footer -->
<jsp:include page="/WEB-INF/jsp/common/footer.jsp" />

<!-- Logout modal -->
<jsp:include page="/WEB-INF/jsp/common/logout.jsp" />

<!-- Script -->
<script src="${pageContext.request.contextPath}/js/menu.js"></script>
<script src="${pageContext.request.contextPath}/js/logout.js?v=3" defer></script>
<script src="${pageContext.request.contextPath}/js/ricerca.js"></script>

<script>
    window.contextPath = "${pageContext.request.contextPath}";
</script>
</body>
</html>

<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <title>BookBox: la tua libreria digitale</title>

    <!-- Favicon -->
    <link rel="icon" href="${pageContext.request.contextPath}/img/icona.png" type="image/png">

    <!-- CSS globale -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css?v=14">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/home.css?v=4">

    <!-- CSS per suggerimenti e libri -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/suggerimenti.css?v=3">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/libri.css?v=8.1">
</head>

<body>

<jsp:include page="/WEB-INF/jsp/common/header.jsp" />


<!-- WRAPPER che contiene il contenuto principale
         e permette al footer di stare sempre in fondo -->
<div class="content-wrapper">

<!-- CAROSELLO PRINCIPALE -->
<section class="carousel" aria-label="Carosello immagini e testi">
    <div class="slides">
        <div class="slide testo-slide">
            <h2>Benvenuto su BookBox</h2>
            <p>La tua libreria digitale sempre con te.<br><br>
                <a href="${pageContext.request.contextPath}/chi-siamo" class="btn-slide">Scopri chi siamo</a>
            </p>
        </div>
        <div class="slide testo-slide">
            <h2>Offerte</h2>
            <p>Scopri i nuovi titoli in offerta!<br><br>
                <a href="${pageContext.request.contextPath}/offerte" class="btn-slide">Mostra offerte</a>
            </p>
        </div>
        <div class="slide testo-slide">
            <h2>I migliori della settimana</h2>
            <p>Scopri i migliori titoli della settimana!<br><br>
                <a href="${pageContext.request.contextPath}/top10_libri" class="btn-slide">Clicca qui</a>
            </p>
        </div>
        <div class="slide testo-slide">
            <h2>Hai bisogno di assistenza?</h2>
            <p>Problemi con qualche ordine o consigli per migliorare la nostra piattaforma?<br><br>
                <a href="${pageContext.request.contextPath}/contatti" class="btn-slide">Contattaci!</a>
            </p>
        </div>
    </div>

    <button class="carousel-btn prev">&#10094;</button>
    <button class="carousel-btn next">&#10095;</button>

    <div class="carousel-indicators">
        <button class="active"></button>
        <button></button>
        <button></button>
        <button></button>
    </div>
</section>

<!-- SEZIONI LIBRI -->
<c:set var="maxLibri" value="10" />

<!-- 1. I nostri Libri -->
<section class="section-libri">
    <h1>I nostri Libri</h1>
    <div class="book-row-container">
        <button class="book-btn prev">&#10094;</button>
        <div class="book-row">
            <c:forEach var="libro" items="${libri}" varStatus="status">
                <c:if test="${status.index < maxLibri}">
                    <div class="book-card">
                        <!-- Copertina -->
                        <c:choose>
                            <c:when test="${not empty libro.immagine}">
                                <img src="${pageContext.request.contextPath}/cover/${fn:substringAfter(libro.immagine,'/covers/')}"
                                     alt="${libro.titolo}" class="book-cover"/>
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
                                    <span class="original-price">€ <fmt:formatNumber value="${libro.prezzo}" type="number" minFractionDigits="2" maxFractionDigits="2"/></span>
                                    <span class="discount-percent">-<fmt:formatNumber value="${libro.percentualeSconto}" type="number"/>%</span>
                                    <span class="discounted-price">€ <fmt:formatNumber value="${libro.prezzoScontato}" type="number" minFractionDigits="2" maxFractionDigits="2"/></span>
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
                </c:if>
            </c:forEach>
        </div>
        <button class="book-btn next">&#10095;</button>
    </div>
    <div class="more-books">
        <a href="${pageContext.request.contextPath}/libri" class="btn-more">Altri libri</a>
    </div>
</section>

<!-- 2. TOP 10 -->
<section class="section-libri">
    <h1>TOP 10</h1>
    <div class="book-row-container">
        <button class="book-btn prev">&#10094;</button>
        <div class="book-row">
            <c:forEach var="libro" items="${top10Libri}" varStatus="status">
                <c:if test="${status.index < maxLibri}">
                    <div class="book-card">
                            <%-- Numero progressivo --%>
                        <div class="rank-number">${status.index + 1}</div>
                        <!-- Copertina -->
                        <c:choose>
                            <c:when test="${not empty libro.immagine}">
                                <img src="${pageContext.request.contextPath}/cover/${fn:substringAfter(libro.immagine,'/covers/')}"
                                     alt="${libro.titolo}" class="book-cover"/>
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
                                    <span class="original-price">€ <fmt:formatNumber value="${libro.prezzo}" type="number" minFractionDigits="2" maxFractionDigits="2"/></span>
                                    <span class="discount-percent">-<fmt:formatNumber value="${libro.percentualeSconto}" type="number"/>%</span>
                                    <span class="discounted-price">€ <fmt:formatNumber value="${libro.prezzoScontato}" type="number" minFractionDigits="2" maxFractionDigits="2"/></span>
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
                </c:if>
            </c:forEach>
        </div>
        <button class="book-btn next">&#10095;</button>
    </div>
    <div class="more-books">
        <a href="${pageContext.request.contextPath}/consigliati?filtro=vendite" class="btn-more">Altri libri</a>
    </div>
</section>

<!-- 3. Libri in offerta -->
<section class="section-libri">
    <h1>Libri in offerta</h1>
    <div class="book-row-container">
        <button class="book-btn prev">&#10094;</button>
        <div class="book-row">
            <c:forEach var="libro" items="${libriInOfferta}" varStatus="status">
                <c:if test="${status.index < maxLibri}">
                    <div class="book-card">
                        <!-- Copertina -->
                        <c:choose>
                            <c:when test="${not empty libro.immagine}">
                                <img src="${pageContext.request.contextPath}/cover/${fn:substringAfter(libro.immagine,'/covers/')}"
                                     alt="${libro.titolo}" class="book-cover"/>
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
                                    <span class="original-price">€ <fmt:formatNumber value="${libro.prezzo}" type="number" minFractionDigits="2" maxFractionDigits="2"/></span>
                                    <span class="discount-percent">-<fmt:formatNumber value="${libro.percentualeSconto}" type="number"/>%</span>
                                    <span class="discounted-price">€ <fmt:formatNumber value="${libro.prezzoScontato}" type="number" minFractionDigits="2" maxFractionDigits="2"/></span>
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
                </c:if>
            </c:forEach>
        </div>
        <button class="book-btn next">&#10095;</button>
    </div>
    <div class="more-books">
        <a href="${pageContext.request.contextPath}/offerte" class="btn-more">Altri libri</a>
    </div>
</section>

</div> <!-- fine content-wrapper -->

<!-- Footer -->
<jsp:include page="/WEB-INF/jsp/common/footer.jsp" />

<jsp:include page="/WEB-INF/jsp/common/logout.jsp" />

<!-- Script vari -->
<script src="${pageContext.request.contextPath}/js/carousel.js"></script>
<script src="${pageContext.request.contextPath}/js/book-carousel.js"></script>
<script src="${pageContext.request.contextPath}/js/menu.js"></script>
<script>
    window.contextPath = "${pageContext.request.contextPath}";
</script>
<script src="${pageContext.request.contextPath}/js/logout.js?v=3" defer></script>
<script src="${pageContext.request.contextPath}/js/ricerca.js?v=6"></script>

</body>
</html>

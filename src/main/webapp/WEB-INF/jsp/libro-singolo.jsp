<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <title>Dettaglio Libro</title>

    <!-- Favicon -->
    <link rel="icon" href="${pageContext.request.contextPath}/img/icona.png" type="image/png">

    <!-- CSS globale -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css?v=5">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/suggerimenti.css?v=3">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/libro-singolo.css?v=8"/>

    <!-- JS specifico libro singolo -->
    <script src="${pageContext.request.contextPath}/js/libro-singolo.js?v=10" defer></script>
</head>
<body>

<!-- Header -->
<jsp:include page="/WEB-INF/jsp/common/header.jsp" />

<!-- Contenuto principale libro singolo -->
<div class="book-detail-container">
    <c:if test="${not empty libro}">
        <h1><c:out value="${libro.titolo}"/></h1>

        <div class="book-info">
            <!-- Immagine o placeholder -->
            <c:choose>
                <c:when test="${not empty libro.immagine}">
                    <img src="${pageContext.request.contextPath}/cover/${fn:substringAfter(libro.immagine,'/covers/')}"
                         alt="Copertina di ${libro.titolo}" class="preview-img"/>
                </c:when>
                <c:otherwise>
                    <div class="placeholder-img">Nessuna immagine disponibile</div>
                </c:otherwise>
            </c:choose>

            <!-- Info libro e prezzo -->
            <div class="book-meta">
                <p><strong>Autore:</strong> <c:out value="${libro.autore}"/></p>
                <div class="price">
                    <c:choose>
                        <c:when test="${not empty libro.prezzoScontato and libro.prezzoScontato < libro.prezzo}">
                            <span class="original-price">€ <c:out value="${libro.prezzo}"/></span>
                            <span class="discount-percent">- <c:out value="${libro.percentualeSconto}"/>%</span>
                            <span class="discounted-price">€ <c:out value="${libro.prezzoScontato}"/></span>
                        </c:when>
                        <c:when test="${not empty libro.prezzo}">
                            <span class="normal-price">€ <c:out value="${libro.prezzo}"/></span>
                        </c:when>
                        <c:otherwise>Non disponibile</c:otherwise>
                    </c:choose>
                </div>

                <!-- Disponibilità -->
                <div class="availability">
                    <span class="dot ${libro.attivo ? 'available' : 'unavailable'}"></span>
                    <c:out value="${libro.attivo ? 'Disponibile' : 'Non disponibile'}"/>
                </div>

                <!-- Form aggiungi al carrello -->
                <form action="${pageContext.request.contextPath}/carrello" method="post" id="form-aggiungi">
                    <input type="hidden" name="action" value="add"/>
                    <input type="hidden" name="idLibro" value="${libro.idLibro}"/>
                    <label for="quantita"><strong>Quantità:</strong></label>
                    <input type="number" id="quantita" name="quantita" value="1" min="1"
                           data-disponibilita="${libro.disponibilita}" data-titolo="${libro.titolo}" required/>
                    <div class="error-message"></div>

                    <c:choose>
                        <c:when test="${libro.attivo}">
                            <button type="submit" class="btn-add">Aggiungi al carrello</button>
                        </c:when>
                        <c:otherwise>
                            <button type="submit" class="btn-add" disabled>Non disponibile</button>
                        </c:otherwise>
                    </c:choose>
                </form>
            </div>
        </div>

        <!-- Tab descrizione / dettagli -->
        <div class="tab-buttons">
            <button data-target="descrizione">Descrizione</button>
            <button data-target="dettagli">Dettagli</button>
        </div>

        <div id="descrizione" class="tab-content active">
            <p><c:out value="${libro.descrizione != null ? libro.descrizione : 'Nessuna descrizione disponibile.'}"/></p>
        </div>

        <div id="dettagli" class="tab-content">
            <ul>
                <li><strong>Autore:</strong> <c:out value="${libro.autore}"/></li>
                <li><strong>ISBN:</strong> <c:out value="${libro.isbn}"/></li>
                <li><strong>Data di uscita:</strong> <c:out value="${libro.dataUscita}"/></li>
                <li><strong>Copie vendute:</strong> <c:out value="${libro.copieVendute}"/></li>

                <!-- Generi -->
                <li><strong>Generi:</strong>
                    <c:forEach var="genere" items="${generiLibro}" varStatus="status">
                        <c:out value="${genere.nomeGenere}"/>
                        <c:if test="${!status.last}">, </c:if>
                    </c:forEach>
                </li>

                <!-- copie disponibili -->
                <li><strong>Copie disponibili:</strong> <c:out value="${libro.disponibilita}"/></li>
            </ul>
        </div>


        <p><a href="${pageContext.request.contextPath}/libri" class="back-link"> Torna al catalogo</a></p>
    </c:if>

    <c:if test="${empty libro}">
        <p>Libro non trovato.</p>
        <p><a href="${pageContext.request.contextPath}/libri" class="back-link">← Torna al catalogo</a></p>
    </c:if>
</div>

<!-- Footer -->
<jsp:include page="/WEB-INF/jsp/common/footer.jsp" />

<!-- Logout modal -->
<jsp:include page="/WEB-INF/jsp/common/logout.jsp" />

<!-- Script vari -->
<script src="${pageContext.request.contextPath}/js/carousel.js"></script>
<script src="${pageContext.request.contextPath}/js/book-carousel.js"></script>
<script src="${pageContext.request.contextPath}/js/menu.js"></script>
<script src="${pageContext.request.contextPath}/js/logout.js?v=3" defer></script>
<script src="${pageContext.request.contextPath}/js/ricerca.js?v=6"></script>

<script>
    window.contextPath = "${pageContext.request.contextPath}";
</script>

</body>
</html>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ page contentType="text/html; charset=UTF-8" %>

<html>
<head>
    <meta charset="UTF-8">
    <title>Carrello - BookBox</title>

    <!-- Favicon -->
    <link rel="icon" href="${pageContext.request.contextPath}/img/icona.png" type="image/png">

    <!-- CSS globale -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css?v=5">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/suggerimenti.css?v=3">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/carrello.css?v=12">

    <!-- JS validazione lato client -->
    <script src="${pageContext.request.contextPath}/js/carrello.js?v=10" defer></script>
</head>

<jsp:include page="/WEB-INF/jsp/common/header.jsp" />

<body>
<div class="cart-container">
    <h1>Il tuo carrello</h1>

    <!-- Messaggio globale di errore lato server -->
    <c:if test="${not empty sessionScope.erroreCarrello}">
        <div class="error-message errore">
                ${sessionScope.erroreCarrello}
        </div>
        <c:remove var="erroreCarrello" scope="session"/>
    </c:if>

    <!-- Messaggio se il carrello è vuoto -->
    <c:if test="${empty carrello}">
        <div class="empty-cart">
            <p>Il carrello è vuoto.</p>
            <p>Qui puoi aggiungere tutti i libri che desideri!</p>
        </div>
    </c:if>

    <!-- BLOCCO CARRELLO A FLEXBOX -->
    <c:if test="${not empty carrello}">
        <div class="cart-list">
            <c:set var="totale" value="0"/>
            <c:forEach var="item" items="${carrello}">
                <div class="cart-row">
                    <!-- Titolo libro -->
                    <div class="cart-cell titolo">${item.libro.titolo}</div>

                    <!-- Quantità -->
                    <div class="cart-cell quantita">
                        <form action="${pageContext.request.contextPath}/carrello" method="post"
                              class="form-quantita" onsubmit="return validaQuantita(this)">
                            <input type="hidden" name="action" value="update"/>
                            <input type="hidden" name="idLibro" value="${item.libro.idLibro}"/>

                            <!-- Input quantità con data-max per validazione lato client -->
                            <input type="number" name="quantita" value="${item.quantita}" min="0"
                                   data-max="${item.libro.disponibilita}"
                                   class="quantita-input
                                   <c:if test='${not empty sessionScope.erroriQuantita && sessionScope.erroriQuantita[item.libro.idLibro] != null}'>
                                       errore
                                   </c:if>'"/>

                            <!-- Messaggio di errore lato server -->
                            <c:if test="${not empty sessionScope.erroriQuantita && sessionScope.erroriQuantita[item.libro.idLibro] != null}">
                                <div class="error-message errore">
                                        ${sessionScope.erroriQuantita[item.libro.idLibro]}
                                </div>
                            </c:if>

                            <!-- Messaggio lato client -->
                            <div class="error-message"></div>
                            <button type="submit" class="btn-update">Aggiorna</button>
                        </form>
                    </div>

                    <!-- Prezzo unitario -->
                    <div class="cart-cell prezzo price-cell">
                        <c:choose>
                            <c:when test="${item.libro.prezzoScontato != null && item.libro.prezzoScontato > 0}">
                                <span class="prezzo-originale">€ ${item.libro.prezzo}</span>
                                <span class="prezzo-scontato">€ ${item.prezzo}</span>
                            </c:when>
                            <c:otherwise>
                                € ${item.prezzo}
                            </c:otherwise>
                        </c:choose>
                    </div>

                    <!-- Subtotale -->
                    <div class="cart-cell subtotale">€ ${item.subTotale}</div>

                    <!-- Azioni -->
                    <div class="cart-cell azioni">
                        <form action="${pageContext.request.contextPath}/carrello" method="post" style="display:inline;">
                            <input type="hidden" name="action" value="remove"/>
                            <input type="hidden" name="idLibro" value="${item.libro.idLibro}"/>
                            <button type="submit" class="remove-btn">Rimuovi</button>
                        </form>
                    </div>
                </div>

                <!-- Aggiorno totale -->
                <c:set var="totale" value="${totale + item.subTotale}"/>
            </c:forEach>

            <!-- Riga totale -->
            <div class="cart-row totale">
                <div class="cart-cell titolo" style="flex: 1 0 100%; text-align: right;">
                    <strong>Totale: € ${totale}</strong>
                </div>
            </div>
        </div>

        <!-- Pulsante procedi ordine -->
        <form action="${pageContext.request.contextPath}/confermaOrdine" method="post">
            <button type="submit" class="checkout-btn">Procedi all’ordine</button>
        </form>
    </c:if>

    <!-- Link di navigazione -->
    <div class="cart-links">
        <a href="${pageContext.request.contextPath}/homepage">Torna all’Homepage</a> |
        <a href="${pageContext.request.contextPath}/libri">Vai al Catalogo Libri</a>
    </div>
</div>

<br><br>

<!-- Footer -->
<jsp:include page="/WEB-INF/jsp/common/footer.jsp" />
<jsp:include page="/WEB-INF/jsp/common/logout.jsp" />

<!-- Script vari -->
<script src="${pageContext.request.contextPath}/js/carousel.js"></script>
<script src="${pageContext.request.contextPath}/js/book-carousel.js"></script>
<script src="${pageContext.request.contextPath}/js/menu.js"></script>
<script src="${pageContext.request.contextPath}/js/logout.js?v=3" defer></script>

<script>
    window.contextPath = "${pageContext.request.contextPath}";
</script>
<script src="${pageContext.request.contextPath}/js/ricerca.js?v=6"></script>

</body>
</html>

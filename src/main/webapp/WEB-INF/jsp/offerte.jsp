<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <title>Offerte - BookBox</title>

    <!-- Favicon -->
    <link rel="icon" href="${pageContext.request.contextPath}/img/icona.png" type="image/png">

    <!-- CSS globale -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css?v=12">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/suggerimenti.css?v=3">

    <!-- CSS specifico libri -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/libri.css?v=8">
</head>

<body>

<!-- Header -->
<jsp:include page="/WEB-INF/jsp/common/header.jsp" />

<section class="section-libri">
    <h1>Libri in Offerta</h1>
    <div class="book-grid">
        <c:forEach var="libro" items="${libriOfferta}" varStatus="status">
            <div class="book-card">
                    <%-- Copertina o placeholder --%>
                <c:choose>
                    <c:when test="${not empty libro.immagine}">
                        <img src="${pageContext.request.contextPath}/cover/${fn:substringAfter(libro.immagine,'/covers/')}"
                             alt="Copertina di ${libro.titolo}" class="book-cover"/>
                    </c:when>
                    <c:otherwise>
                        <div class="placeholder-img">Nessuna immagine disponibile</div>
                    </c:otherwise>
                </c:choose>

                    <%-- Titolo e autore --%>
                <h3><c:out value="${libro.titolo}" default="Titolo non disponibile"/></h3>
                <p class="autore"><c:out value="${libro.autore}" default="Autore sconosciuto"/></p>

                    <%-- Prezzo con eventuale sconto --%>
                <p class="price">
                    <c:choose>
                        <c:when test="${not empty libro.prezzoScontato}">
                            <span class="original-price">€ <c:out value="${libro.prezzo}"/></span>
                            <span class="discount-percent">-<c:out value="${libro.percentualeSconto}"/>%</span>
                            <span class="discounted-price">€ <c:out value="${libro.prezzoScontato}"/></span>
                        </c:when>
                        <c:otherwise>Non disponibile</c:otherwise>
                    </c:choose>
                </p>

                    <%-- Azioni --%>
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
</section>

<!-- Footer -->
<jsp:include page="/WEB-INF/jsp/common/footer.jsp" />

<!-- Modal logout -->
<jsp:include page="/WEB-INF/jsp/common/logout.jsp" />

<!-- Script vari -->
<script src="${pageContext.request.contextPath}/js/menu.js"></script>
<script>
    window.contextPath = "${pageContext.request.contextPath}";
</script>
<script src="${pageContext.request.contextPath}/js/logout.js?v=3" defer></script>
<script src="${pageContext.request.contextPath}/js/ricerca.js"></script>

</body>
</html>

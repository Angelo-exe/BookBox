<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!DOCTYPE html>
<html lang="it">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Risultati ricerca</title>

    <!-- Favicon -->
    <link rel="icon" href="${pageContext.request.contextPath}/img/icona.png" type="image/png">

  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/risultati.css">
</head>
<body>
<div class="container">
  <h2>Risultati per: "<c:out value='${query}'/>"</h2>

  <c:choose>
    <c:when test="${empty risultati}">
      <p class="no-results">Nessun risultato trovato.</p>
      <p>Totale risultati: 0</p>
    </c:when>

    <c:otherwise>
      <p>Totale risultati: ${fn:length(risultati)}</p>
      <ul class="book-list">
        <c:forEach var="libro" items="${risultati}">
          <li class="book-item">
            <div class="book-info">
              <strong class="book-title"><c:out value="${libro.titolo}"/></strong>
              <span class="book-author">di <c:out value="${libro.autore}"/></span>
            </div>
            <div class="book-meta">
                <span class="book-price">
                  <fmt:formatNumber value="${libro.prezzo}" type="currency" currencySymbol="€"/>
                </span>
              <a class="book-detail" href="${pageContext.request.contextPath}/libri?id=${libro.idLibro}">Dettaglio</a>

            </div>
          </li>
        </c:forEach>
      </ul>
      <p><a class="back-link" href="${pageContext.request.contextPath}/libri">Torna al catalogo</a></p>
    </c:otherwise>
  </c:choose>
</div>
</body>
</html>

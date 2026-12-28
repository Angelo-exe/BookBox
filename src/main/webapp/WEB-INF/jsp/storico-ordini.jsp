<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <title>Storico ordini - BookBox</title>

    <!-- Favicon -->
    <link rel="icon" href="${pageContext.request.contextPath}/img/icona.png" type="image/png">

    <!-- CSS globale -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css?v=5">

    <!-- CSS specifico per storico -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/storico-ordini.css?v=5">
</head>

<body>

<main class="storico-container">
    <h1>I miei ordini</h1>

    <c:choose>
        <c:when test="${empty ordini}">
            <p>Non hai ancora effettuato ordini.</p>
        </c:when>
        <c:otherwise>
            <table class="table-ordini">
                <thead>
                <tr>
                    <th>ID Ordine</th>
                    <th>Data</th>
                    <th>Dettagli e Totale (€)</th>
                    <th>Azioni</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="ordine" items="${ordini}">
                    <tr>
                        <td>${ordine.idOrdine}</td>
                        <td>${ordine.dataOrdineFormattata}</td>
                        <td>
                            <c:forEach var="dett" items="${ordine.dettagli}">
                                <span class="prezzo-unitario">
                                    <c:choose>
                                        <c:when test="${dett.libro.prezzoScontato != null && dett.libro.prezzoScontato > 0}">
                                            <span class="prezzo-originale"><s>${dett.libro.prezzo}</s></span>
                                            <span class="prezzo-scontato">${dett.libro.prezzoScontato}</span> x ${dett.quantita}<br/>
                                        </c:when>
                                        <c:otherwise>
                                            ${dett.prezzoUnitario} x ${dett.quantita}<br/>
                                        </c:otherwise>
                                    </c:choose>
                                </span>
                            </c:forEach>
                            <strong>Totale: ${ordine.totale}</strong>
                        </td>
                        <td>
                            <a href="${pageContext.request.contextPath}/dettaglio-ordine?idOrdine=${ordine.idOrdine}" class="btn">
                                Vedi dettagli
                            </a>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </c:otherwise>
    </c:choose>

    <!-- Link di navigazione -->
    <div class="cart-links">
        <a href="${pageContext.request.contextPath}/profilo">Torna al profilo</a> |
        <a href="${pageContext.request.contextPath}/homepage">Torna alla homepage</a>
    </div>
    </div>
</main>



<!-- Footer -->
<jsp:include page="/WEB-INF/jsp/common/footer.jsp" />

</body>
</html>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <title>Conferma Ordine</title>

    <!-- Favicon -->
    <link rel="icon" href="${pageContext.request.contextPath}/img/icona.png" type="image/png">

    <!-- CSS dedicato -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/conferma_ordine.css?v=5">
</head>
<body>

<div class="order-container">
    <h1>Conferma Ordine</h1>

    <!-- Messaggio di errore lato server -->
    <c:if test="${not empty sessionScope.messaggioErrore}">
        <div class="error-message errore">${sessionScope.messaggioErrore}</div>
        <c:remove var="messaggioErrore" scope="session"/>
    </c:if>

    <!-- Dettagli ordine -->
    <p><strong>Numero ordine:</strong> ${ordine.idOrdine}</p>
    <p><strong>Data:</strong> ${dataOrdine}</p>
    <p><strong>Totale:</strong> € ${ordine.totale}</p>

    <!-- Tabella dettagli ordine -->
    <table class="order-table">
        <thead>
        <tr>
            <th>Titolo</th>
            <th>Quantità</th>
            <th>Prezzo unitario</th>
            <th>Subtotale</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="item" items="${dettagli}">
            <tr>
                <td>${item.libro.titolo}</td>
                <td>${item.quantita}</td>

                <!-- Prezzo unitario: mostra il prezzo normale barrato se esiste sconto -->
                <td>
                    <c:choose>
                        <c:when test="${item.libro.prezzoScontato != null && item.libro.prezzoScontato > 0}">
                            <span class="prezzo-originale">€ ${item.libro.prezzo}</span>
                            <span class="prezzo-scontato">€ ${item.prezzo}</span>
                        </c:when>
                        <c:otherwise>
                            € ${item.prezzo}
                        </c:otherwise>
                    </c:choose>
                </td>

                <!-- Subtotale: calcolato usando prezzo effettivo (scontato se presente) -->
                <td>€ ${item.subTotale}</td>
            </tr>
        </c:forEach>
        </tbody>
    </table>

    <!-- Link di navigazione -->
    <div class="order-links">
        <a href="${pageContext.request.contextPath}/homepage">Torna alla Home</a> |
        <a href="${pageContext.request.contextPath}/storico-ordini">Visualizza i tuoi ordini</a>
    </div>
</div>

<script>
    const contextPath = "${pageContext.request.contextPath}";
</script>
<script src="${pageContext.request.contextPath}/js/conferma_ordine.js?v=2"></script>

</body>
</html>

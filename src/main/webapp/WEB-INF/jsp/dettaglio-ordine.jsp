<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <title>Dettaglio ordine - BookBox</title>

    <!-- Favicon -->
    <link rel="icon" href="${pageContext.request.contextPath}/img/icona.png" type="image/png">

    <!-- CSS globale -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css?v=5">

    <!-- CSS specifico per dettaglio ordine -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/dettaglio-ordine.css?v=4">
</head>

<body>

<main class="dettaglio-container">

    <!-- Titolo e informazioni ordine -->
    <h1>Dettaglio ordine #${ordine.idOrdine}</h1>
    <p><strong>Data:</strong> ${dataOrdine}</p>
    <p><strong>Totale:</strong> € ${ordine.totale}</p>

    <!-- Tabella articoli ordine -->
    <table class="table-articoli">
        <thead>
        <tr>
            <th>Titolo</th>
            <th>Quantità</th>
            <th>Prezzo unitario (€)</th>
            <th>Subtotale (€)</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="dett" items="${dettagli}">
            <tr>
                <td>${dett.libro.titolo}</td>
                <td>${dett.quantita}</td>

                <!-- Prezzo unitario: mostra prezzo scontato se presente -->
                <td>
                    <c:choose>
                        <c:when test="${dett.libro.prezzoScontato != null && dett.libro.prezzoScontato > 0}">
                            <span class="prezzo-originale">€ ${dett.libro.prezzo}</span>
                            <span class="prezzo-scontato">€ ${dett.prezzoUnitario}</span>
                        </c:when>
                        <c:otherwise>
                            € ${dett.prezzoUnitario}
                        </c:otherwise>
                    </c:choose>
                </td>

                <!-- Subtotale calcolato usando prezzo effettivo -->
                <td>€ ${dett.prezzoUnitario.multiply(dett.quantita)}</td>
            </tr>
        </c:forEach>
        </tbody>
    </table>

    <!-- Link di navigazione -->
    <p><a href="${pageContext.request.contextPath}/storico-ordini" class="btn">Torna allo storico</a></p>
</main>

</body>
</html>

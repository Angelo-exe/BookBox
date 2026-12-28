<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <title>Dettagli Ordine</title>

    <!-- Favicon -->
    <link rel="icon" href="${pageContext.request.contextPath}/img/icona.png" type="image/png">

    <!-- CSS globale -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css?v=5">

    <!-- CSS specifico dettagli ordine -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/dettagli_ordine.css">

</head>
<body>

<div class="order-container">
    <h1>Dettagli Ordine #${ordine.idOrdine}</h1>

    <div class="order-info">
        <p><strong>Utente:</strong> ${ordine.idUtente}</p>
        <p><strong>Data ordine:</strong> ${ordine.dataOrdineFormattata}</p>
        <p><strong>Totale ordine:</strong> ${ordine.totale} €</p>
    </div>

    <table class="order-table">
        <thead>
        <tr>
            <th>ID Libro</th>
            <th>Titolo</th>
            <th>Autore</th>
            <th>Quantità</th>
            <th>Prezzo Unitario</th>
            <th>Totale Riga</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="dett" items="${dettagli}">
            <tr>
                <td data-label="ID Libro">${dett.idLibro}</td>
                <td data-label="Titolo">${dett.libro.titolo}</td>
                <td data-label="Autore">${dett.libro.autore}</td>
                <td data-label="Quantità">${dett.quantita}</td>
                <td data-label="Prezzo Unitario">${dett.prezzoUnitario} €</td>
                <td data-label="Totale Riga">${dett.prezzoUnitario * dett.quantita} €</td>
            </tr>
        </c:forEach>
        </tbody>
    </table>

    <a href="${pageContext.request.contextPath}/admin/ordini" class="back-link"> Torna alla lista ordini</a>
</div>

</body>
</html>

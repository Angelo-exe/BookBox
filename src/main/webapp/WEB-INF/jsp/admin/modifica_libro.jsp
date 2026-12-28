<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<html>
<head>
    <!-- CSS globale -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css?v=5">

    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/modifica_libro.css?v=8">
    <script src="${pageContext.request.contextPath}/js/admin/modifica_libro.js?v=5"></script>
    <title>Admin - Modifica/Nuovo Libro</title>

    <!-- Favicon -->
    <link rel="icon" href="${pageContext.request.contextPath}/img/icona.png" type="image/png">
</head>
<body>
<div class="admin-container">
    <h1><c:choose>
        <c:when test="${libro != null}">Modifica Libro</c:when>
        <c:otherwise>Nuovo Libro</c:otherwise>
    </c:choose></h1>

    <c:if test="${not empty messaggioErrore}">
        <div class="error-message">${messaggioErrore}</div>
    </c:if>
    <c:if test="${not empty messaggioSuccesso}">
        <div class="success-message">${messaggioSuccesso}</div>
    </c:if>

    <form method="post" enctype="multipart/form-data"
          onsubmit="return validaLibroForm();"
          action="${pageContext.request.contextPath}/admin/libri">

        <!-- Action: update o create -->
        <c:choose>
            <c:when test="${libro != null}">
                <input type="hidden" name="action" value="update">
            </c:when>
            <c:otherwise>
                <input type="hidden" name="action" value="create">
            </c:otherwise>
        </c:choose>

        <!-- ID libro nascosto per update -->
        <c:if test="${libro != null}">
            <input type="hidden" name="id" value="${libro.idLibro}">
        </c:if>

        <!-- Titolo -->
        <label for="titolo">Titolo:</label>
        <input type="text" id="titolo" name="titolo" value="${libro.titolo}">
        <div id="titolo-error" class="error-message"></div>

        <!-- Autore -->
        <label for="autore">Autore:</label>
        <input type="text" id="autore" name="autore" value="${libro.autore}">
        <div id="autore-error" class="error-message"></div>

        <!-- Prezzo -->
        <label for="prezzo">Prezzo:</label>
        <input type="number" step="0.01" id="prezzo" name="prezzo" value="${libro.prezzo}">
        <div id="prezzo-error" class="error-message"></div>

        <!-- Sconto (%) -->
        <label for="sconto">Sconto (%):</label>
        <input type="number" step="0.01" id="sconto" name="sconto"
               value="${scontoPercent != null ? scontoPercent : ''}">
        <div id="sconto-error" class="error-message"></div>

        <!-- ISBN -->
        <label for="isbn">ISBN:</label>
        <input type="text" id="isbn" name="isbn" value="${libro.isbn}">
        <div id="isbn-error" class="error-message"></div>

        <!-- Disponibilità -->
        <label for="disponibilita">Disponibilità:</label>
        <input type="number" id="disponibilita" name="disponibilita" value="${libro.disponibilita}">
        <div id="disponibilita-error" class="error-message"></div>

        <!-- Data di uscita -->
        <label for="dataUscita">Data di uscita:</label>
        <input type="date" id="dataUscita" name="dataUscita"
               value="<c:out value='${libro.dataUscita != null ? libro.dataUscita.toString() : ""}'/>">
        <div id="dataUscita-error" class="error-message"></div>



        <!-- Generi -->
        <label>Generi:</label>
        <div class="generi-container">
            <c:forEach var="genere" items="${generi}">
                <label>
                    <input type="checkbox" name="generi" value="${genere.idGenere}"
                           <c:if test="${fn:contains(libroGeneri, genere.idGenere)}">checked</c:if> />
                        ${genere.nomeGenere}
                </label>
            </c:forEach>
        </div>

        <!-- Consigliato dallo staff -->
        <label>
            <input type="checkbox" name="consigliatoStaff"
                   <c:if test="${libro != null && libro.consigliatoStaff}">checked</c:if> />
            Consigliato dallo staff
        </label>

        <!-- Immagine -->
        <label for="immagine">Immagine:</label>
        <input type="file" id="immagine" name="immagine" accept="image/*">
        <c:if test="${libro != null && libro.immagine != null}">
<%--            <img class="preview-img" src="${pageContext.request.contextPath}/${libro.immagine}" alt="Anteprima">--%>
            <img src="${pageContext.request.contextPath}/cover/${fn:substringAfter(libro.immagine,'/covers/')}"
                 alt="Arteprima di ${libro.titolo}" class="preview-img"/>
        </c:if>
        <div id="immagine-error" class="error-message"></div>

        <!-- Pulsanti -->
        <div class="form-buttons">
            <button type="submit"><c:choose>
                <c:when test='${libro != null}'>Aggiorna</c:when>
                <c:otherwise>Salva</c:otherwise>
            </c:choose></button>
            <a href="${pageContext.request.contextPath}/admin/libri">Annulla</a>
        </div>
    </form>
</div>
</body>
</html>

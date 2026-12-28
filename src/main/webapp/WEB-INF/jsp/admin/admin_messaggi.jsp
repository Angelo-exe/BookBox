<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page import="java.time.*, java.time.format.DateTimeFormatter" %>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <title>Admin - Messaggi Contatti</title>

    <!-- Favicon -->
    <link rel="icon" href="${pageContext.request.contextPath}/img/icona.png" type="image/png">

    <!-- CSS globale -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css?v=5">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/admin_messaggi.css?v=9">
    <script src="${pageContext.request.contextPath}/js/admin/admin_messaggi.js" defer></script>
</head>
<body>

<!-- HEADER ADMIN -->
<header class="admin-header">
    <h1>BookBox Admin</h1>
    <div>
        <a href="${pageContext.request.contextPath}/homepage" style="color:#ff9900; text-decoration:none;">
            Torna alla Homepage
        </a>
    </div>
</header>

<!-- CONTAINER PRINCIPALE (flex column per sticky footer) -->
<div class="admin-container">

    <!-- SIDEBAR -->
    <aside class="admin-sidebar" id="adminSidebar">
        <ul>
            <li><a href="${pageContext.request.contextPath}/admin">Dashboard</a></li>
            <li><a href="${pageContext.request.contextPath}/admin/libri">📚 Gestione Libri</a></li>
            <li><a href="${pageContext.request.contextPath}/admin/utenti">👤 Gestione Utenti</a></li>
            <li><a href="${pageContext.request.contextPath}/admin/ordini">🛒 Gestione Ordini</a></li>
            <li><a href="${pageContext.request.contextPath}/admin/messaggi" class="active">✉️ Messaggi Contatti</a></li>
        </ul>
    </aside>

    <!-- CONTENUTO ADMIN -->
    <main class="admin-content">
        <h2>Messaggi Contatti</h2>

        <!-- Pulsante svuota messaggi -->
        <form action="${pageContext.request.contextPath}/admin/svuota-messaggi" method="post"
              onsubmit="return confirm('Vuoi davvero svuotare tutti i messaggi?');">
            <button type="submit" class="btn-svuota">Svuota tutti i messaggi</button>
        </form>

        <c:if test="${empty messaggi}">
            <p class="info">Nessun messaggio presente.</p>
        </c:if>

        <ul class="messaggi-list">
            <%
                LocalDateTime adesso = LocalDateTime.now();
                List<String> messaggi = (List<String>) request.getAttribute("messaggi");

                if (messaggi != null) {
                    for (String riga : messaggi) {
                        if (riga != null && !riga.isEmpty()) {
                            String dataRaw = riga.substring(riga.indexOf("[")+1, riga.indexOf("]"));
                            LocalDateTime ldt = LocalDateTime.parse(dataRaw);
                            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd 'alle ore' HH:mm");
                            String dataFormattata = formatter.format(ldt);
                            String testoMessaggio = riga.substring(riga.indexOf("]")+1).trim();
                            boolean isNuovo = ldt.isAfter(adesso.minusDays(1));
            %>
            <li class="messaggio-item <%= isNuovo ? "nuovo" : "" %>">
                <strong><%= dataFormattata %></strong> - <%= testoMessaggio %>
            </li>
            <%
                        }
                    }
                }
            %>
        </ul>
    </main>

</div>


<!-- Footer -->
<jsp:include page="/WEB-INF/jsp/common/footer.jsp" />

</body>
</html>

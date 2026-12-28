<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>


<header class="menu-container">
    <!-- Logo / Titolo -->
    <div class="logo-title">
        <a href="${pageContext.request.contextPath}/homepage"
           style="color: white; font-size: 1.4em; font-weight: bold;">
            BookBox
        </a>
    </div>

    <!-- Navbar -->
    <nav class="navbar">
        <%-- &#9776; è l’entità HTML del simbolo ☰--%>
        <button class="hamburger" aria-label="Apri menu">&#9776;</button>

        <ul class="nav-links">
            <li>
                <a href="${pageContext.request.contextPath}/libri" class="nav-link">Libri</a>
                <ul>
                    <li><a href="${pageContext.request.contextPath}/libri?genere=Narrativa">Narrativa</a></li>
                    <li><a href="${pageContext.request.contextPath}/libri?genere=Fantasy">Fantasy</a></li>
                    <li><a href="${pageContext.request.contextPath}/libri?genere=Thriller">Thriller</a></li>
                    <li><a href="${pageContext.request.contextPath}/libri?genere=Saggistica">Saggistica</a></li>
                    <li><a href="${pageContext.request.contextPath}/libri?genere=Romance">Romance</a></li>
                    <li><a href="${pageContext.request.contextPath}/libri?genere=Horror">Horror</a></li>
                    <li><a href="${pageContext.request.contextPath}/libri?genere=Fantascienza">Fantascienza</a></li>
                    <li><a href="${pageContext.request.contextPath}/libri?genere=Biografia">Biografia</a></li>
                    <li><a href="${pageContext.request.contextPath}/libri?genere=Autoaiuto">Autoaiuto</a></li>
                    <li><a href="${pageContext.request.contextPath}/libri?genere=Tutti">Tutti libri</a></li>
                </ul>
            </li>

            <li>
                <a href="${pageContext.request.contextPath}/consigliati" class="nav-link">Consigliati</a>
                <ul>
                    <li><a href="${pageContext.request.contextPath}/consigliati?filtro=staff">dallo staff</a></li>
                    <li><a href="${pageContext.request.contextPath}/consigliati?filtro=vendite">dal numero di vendite</a></li>
                </ul>
            </li>

            <li>
                <a href="${pageContext.request.contextPath}/novita" class="nav-link">Novità</a>
                <ul>
                    <li><a href="${pageContext.request.contextPath}/novita?ordine=desc">Dal più recente</a></li>
                    <li><a href="${pageContext.request.contextPath}/novita?ordine=asc">Dal meno recente</a></li>
                </ul>
            </li>

            <li><a href="${pageContext.request.contextPath}/top10_libri" class="nav-link">Top 10</a></li>

            <li><a href="${pageContext.request.contextPath}/offerte" class="nav-link">Offerte</a></li>

            <li><a href="${pageContext.request.contextPath}/contatti" class="nav-link">Supporto</a></li>
        </ul>
    </nav>

    <!-- Barra di ricerca con suggerimenti -->
    <form class="search-form" action="${pageContext.request.contextPath}/ricerca" method="get" role="search" style="position: relative;">
        <input type="text" id="barra-ricerca" name="q" placeholder="Cerca un libro..." required aria-label="Cerca un libro">
        <button type="submit">Cerca</button>
        <div id="suggestions" class="suggestions-box"></div>
    </form>

    <!-- Pulsanti area utente / admin -->
    <div class="barra-ricerca">
        <!-- Mostra sempre il link Profilo se l'utente è loggato -->
        <c:if test="${not empty sessionScope.utente}">
            <a href="${pageContext.request.contextPath}/profilo" class="btn">Profilo</a>
        </c:if>

        <!-- Se è admin mostra anche il link Area Admin -->
        <c:if test="${not empty sessionScope.utente and sessionScope.utente.ruolo eq 'admin'}">
            <a href="${pageContext.request.contextPath}/admin" class="btn">Area Admin</a>
        </c:if>

        <!-- Carrello è sempre visibile -->
        <a href="${pageContext.request.contextPath}/carrello" class="btn">Carrello</a>

        <!-- Se non loggato -> Login -->
        <c:if test="${empty sessionScope.utente}">
            <a href="${pageContext.request.contextPath}/login" class="btn">Login</a>
        </c:if>

        <!-- Se loggato -> Logout -->
        <c:if test="${not empty sessionScope.utente}">
            <a href="${pageContext.request.contextPath}/logout" class="btn">Logout</a>
        </c:if>
    </div>

</header>


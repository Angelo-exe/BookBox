<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="it">
<head>
  <meta charset="UTF-8">
  <title>Login - BookBox</title>

    <!-- Favicon -->
    <link rel="icon" href="${pageContext.request.contextPath}/img/icona.png" type="image/png">

  <!-- CSS globale -->
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css?v=5">

  <!-- CSS specifico login -->
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/login.css?v=8.1">

  <!-- JS login -->
  <script src="${pageContext.request.contextPath}/js/login.js?v=3" defer></script>

</head>
<body class="login-page">

<main class="login-container">
  <h1>Login</h1>

    <!-- Messaggio da servlet ConfermaOrdineServlet ( tentativo conferma ordine da guest) -->
    <c:if test="${not empty sessionScope.messaggioErrore}">
        <p class="error-msg">${sessionScope.messaggioErrore}</p>
        <c:remove var="messaggioErrore" scope="session"/>
    </c:if>
  <c:if test="${not empty errore}">
    <p class="error-msg">${errore}</p>
  </c:if>

  <form action="${pageContext.request.contextPath}/login" method="post" onsubmit="return validaLoginForm()" novalidate>

    <label for="email">Email:</label>
    <input type="email" name="email" id="email" required autofocus>
    <div class="error-message" id="email-error"></div>

    <label for="password">Password:</label>
    <input type="password" name="password" id="password" required minlength="6" autocomplete="new-password">
    <div class="error-message" id="password-error"></div>

    <button type="submit">Accedi</button>
  </form>

  <p class="register-link">
    Non hai un account?
    <a href="${pageContext.request.contextPath}/registrazione">Registrati</a>
  </p>
</main>

</body>
</html>

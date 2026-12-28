<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <title>Registrazione - BookBox</title>

    <!-- Favicon -->
    <link rel="icon" href="${pageContext.request.contextPath}/img/icona.png" type="image/png">

    <!-- CSS globale -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css?v=5">

    <!-- CSS specifico registrazione -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/registrazione.css?v=5">

    <!-- JS validazione -->
    <script src="${pageContext.request.contextPath}/js/registrazione.js"></script>
</head>
<body class="register-page">

<div class="register-container">
    <h1>Registrazione</h1>

    <!-- Mostra eventuale errore lato server (Servlet) -->
    <c:if test="${not empty errore}">
        <p style="color: red;">${errore}</p>
    </c:if>

    <!-- Form di registrazione -->
    <!-- onsubmit richiama la funzione JS di validazione -->
    <!-- novalidate disattiva la validazione HTML5 nativa in modo che la gestisco io programmatore  -->
    <form action="${pageContext.request.contextPath}/registrazione" method="post" onsubmit="return validaForm()" novalidate>

        <!-- Username -->
        <label for="username">Username:</label>
        <input type="text" name="username" id="username" required>
        <div class="error-message" id="username-error"></div>

        <!-- Nome -->
        <label for="nome">Nome:</label>
        <input type="text" name="nome" id="nome" required>
        <div class="error-message" id="nome-error"></div>

        <!-- Cognome -->
        <label for="cognome">Cognome:</label>
        <input type="text" name="cognome" id="cognome" required>
        <div class="error-message" id="cognome-error"></div>

        <!-- Email -->
        <label for="email">Email:</label>
        <input type="email" name="email" id="email" required>
        <div class="error-message" id="email-error"></div>

        <!-- Numero di telefono -->
        <label for="numero_telefono">Telefono:</label>
        <input type="tel" name="numero_telefono" id="numero_telefono" required>
        <div class="error-message" id="numero_telefono-error"></div>

        <!-- Password -->
        <label for="password">Password:</label>
        <input type="password" name="password" id="password" required minlength="6" autocomplete="new-password">
        <div class="error-message" id="password-error"></div>

        <!-- Conferma Password -->
        <!--  IMPORTANTE: aggiunto name="confermaPassword" così la servlet lo riceve -->
        <label for="confermaPassword">Conferma Password:</label>
        <input type="password" name="confermaPassword" id="confermaPassword" required minlength="6" autocomplete="new-password">
        <div class="error-message" id="confermaPassword-error"></div>

        <!-- Pulsante submit -->
        <button type="submit">Registrati</button>
    </form>

    <!-- Link per utenti già registrati -->
    <p class="register-footer">
        Hai già un account?
        <a href="${pageContext.request.contextPath}/login">Accedi</a>
    </p>
</div>

</body>
</html>

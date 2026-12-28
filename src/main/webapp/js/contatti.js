document.addEventListener("DOMContentLoaded", () => {
    const form = document.getElementById("contattiForm");

    form.addEventListener("submit", (event) => {
        event.preventDefault(); // blocco invio per validare

        const nome = document.getElementById("nome");
        const email = document.getElementById("email");
        const messaggio = document.getElementById("messaggio");

        let valid = true;
        let errori = []; // array per messaggi specifici

        [nome, email, messaggio].forEach(input => input.classList.remove("errore", "successo"));

        // Controllo nome
        if (nome.value.trim() === "") {
            nome.classList.add("errore");
            valid = false;
            errori.push("Nome mancante");
        } else {
            nome.classList.add("successo");
        }

        // Controllo email
        const emailRegex = /^[^@\s]+@[^@\s]+\.[^@\s]+$/;
        if (email.value.trim() === "" || !emailRegex.test(email.value.trim())) {
            email.classList.add("errore");
            valid = false;
            if (email.value.trim() === "") {
                errori.push("Email mancante");
            } else {
                errori.push("Email non valida");
            }
        } else {
            email.classList.add("successo");
        }

        // Controllo messaggio
        if (messaggio.value.trim() === "") {
            messaggio.classList.add("errore");
            valid = false;
            errori.push("Messaggio mancante");
        } else {
            messaggio.classList.add("successo");
        }

        // Mostro alert personalizzato
        if (!valid) {
            alert("Correggi i seguenti errori:\n- " + errori.join("\n- "));
        } else {
            form.submit();
        }
    });
});

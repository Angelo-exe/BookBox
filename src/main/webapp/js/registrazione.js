function validaForm() {
    let formValido = true;

    // Resetta i messaggi di errore
    document.querySelectorAll('.error-message').forEach(msg => {
        msg.textContent = '';
    });

    // Seleziona tutti gli input obbligatori
    const requiredInputs = document.querySelectorAll('.register-container input[required]');
    requiredInputs.forEach(input => {
        let erroreCampo = false;
        let messaggioErrore = '';

        // Controllo vuoto
        if (!input.value.trim()) {
            erroreCampo = true;
            messaggioErrore = 'Questo campo è obbligatorio.';
        }

        // Controllo formato specifico
        if (!erroreCampo) {
            if (input.id === "email") {
                const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
                if (!emailRegex.test(input.value)) {
                    erroreCampo = true;
                    messaggioErrore = 'Inserisci un\'email valida.';
                }
            }
            if (input.id === "numero_telefono") {
                const telefono = input.value.trim();
                if (!/^[0-9]{9,12}$/.test(telefono)) {
                    erroreCampo = true;
                    messaggioErrore = 'Il numero di telefono deve avere tra 9 e 12 cifre.';
                }
            }
            if (input.id === "password") {
                if (input.value.length < 6) {
                    erroreCampo = true;
                    messaggioErrore = 'La password deve contenere almeno 6 caratteri.';
                }
            }
            if (input.id === "confermaPassword") {
                const pass = document.getElementById("password").value;
                if (input.value !== pass) {
                    erroreCampo = true;
                    messaggioErrore = 'Le password non coincidono.';
                }
            }
        }

        // Mostra o nascondi il messaggio di errore
        const errorElement = document.getElementById(input.id + '-error');
        if (erroreCampo) {
            input.classList.remove('valido');
            input.classList.add('errore');
            errorElement.textContent = messaggioErrore;
            formValido = false;
        } else {
            input.classList.remove('errore');
            input.classList.add('valido');
            errorElement.textContent = '';
        }
    });

    return formValido;
}

// Rimuove lo stato di errore/valido durante la digitazione
document.addEventListener("DOMContentLoaded", () => {
    document.querySelectorAll('.register-container input').forEach(input => {
        input.addEventListener('input', () => {
            input.classList.remove('errore', 'valido');
            const errorElement = document.getElementById(input.id + '-error');
            if (errorElement) errorElement.textContent = '';
        });
    });
});

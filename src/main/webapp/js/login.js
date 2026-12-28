// Funzione di validazione lato client
function validaLoginForm() {
    let formValido = true;

    // Resetta i messaggi di errore
    document.querySelectorAll('.error-message').forEach(msg => msg.textContent = '');
    document.querySelectorAll('.login-container input').forEach(input => {
        input.classList.remove('errore', 'valido');
    });

    // Seleziona tutti gli input obbligatori
    const inputs = document.querySelectorAll('.login-container input[required]');
    inputs.forEach(input => {
        let erroreCampo = false;
        let messaggio = '';

        // Controllo se vuoto
        if (!input.value.trim()) {
            erroreCampo = true;
            messaggio = 'Questo campo è obbligatorio.';
        }

        // Controlli specifici
        if (!erroreCampo) {
            if (input.id === 'email') {
                const regex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
                if (!regex.test(input.value)) {
                    erroreCampo = true;
                    messaggio = 'Inserisci un\'email valida.';
                }
            }
            if (input.id === 'password') {
                if (input.value.length < 6) {
                    erroreCampo = true;
                    messaggio = 'La password deve contenere almeno 6 caratteri.';
                }
            }
        }

        // Mostra errore o verde se corretto
        const errorEl = document.getElementById(input.id + '-error');
        if (erroreCampo) {
            input.classList.add('errore');
            if (errorEl) errorEl.textContent = messaggio;
            formValido = false;
        } else {
            input.classList.add('valido'); // Verde solo al submit
            if (errorEl) errorEl.textContent = '';
        }
    });

    return formValido;
}

// Rimuove rosso/verde al digitare
document.addEventListener('DOMContentLoaded', () => {
    document.querySelectorAll('.login-container input').forEach(input => {
        input.addEventListener('input', () => {
            input.classList.remove('errore', 'valido');
            const errorEl = document.getElementById(input.id + '-error');
            if (errorEl) errorEl.textContent = '';
        });
    });

    // Evidenzia campi se il server ha restituito "Credenziali non valide"
    const globalErrorEl = document.querySelector('.error-msg');
    if (globalErrorEl && globalErrorEl.textContent.trim() === 'Credenziali non valide') {
        // Applica rosso al messaggio globale
        globalErrorEl.classList.add('errore');

        // Evidenzia i campi email e password
        ['email', 'password'].forEach(id => {
            const input = document.getElementById(id);
            const errorEl = document.getElementById(id + '-error');
            if (input) input.classList.add('errore');
            if (errorEl) errorEl.textContent = 'Campo non corretto';
        });
    }

});

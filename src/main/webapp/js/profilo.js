function validaProfilo() {
    let formValido = true;

    // Resetta messaggi di errore e classi
    document.querySelectorAll('.error-message').forEach(msg => msg.textContent = '');
    document.querySelectorAll('.profile-container input').forEach(input => {
        input.classList.remove('errore', 'valido');
    });

    // Controllo campi
    const campi = ['nome', 'cognome', 'email', 'numero_telefono'];
    campi.forEach(id => {
        const input = document.getElementById(id);
        let erroreCampo = false;
        let messaggio = '';

        if (!input.value.trim()) {
            erroreCampo = true;
            messaggio = 'Questo campo è obbligatorio.';
        }

        if (!erroreCampo) {
            if (id === 'email') {
                const regex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
                if (!regex.test(input.value.trim())) {
                    erroreCampo = true;
                    messaggio = 'Inserisci un\'email valida.';
                }
            }
            if (id === 'numero_telefono') {
                if (!/^[0-9]{9,12}$/.test(input.value.trim())) {
                    erroreCampo = true;
                    messaggio = 'Il numero di telefono deve avere tra 9 e 12 cifre.';
                }
            }
        }

        const errorEl = document.getElementById(id + '-error');
        if (erroreCampo) {
            input.classList.add('errore');
            if (errorEl) errorEl.textContent = messaggio;
            formValido = false;
        } else {
            // Verde solo se il submit è riuscito per quel campo
            input.classList.add('valido');
            if (errorEl) errorEl.textContent = '';
        }
    });

    return formValido;
}

// Al caricamento DOM, NON imposto più il verde sui campi precompilati
document.addEventListener("DOMContentLoaded", () => {
    document.querySelectorAll('.profile-container input').forEach(input => {
        // Rimuove classi verdi/rosse iniziali
        input.classList.remove('valido', 'errore');

        // Rimuove rosso/verde durante la digitazione
        input.addEventListener('input', () => {
            input.classList.remove('errore', 'valido');
            const errorEl = document.getElementById(input.id + '-error');
            if (errorEl) errorEl.textContent = '';
        });
    });
});

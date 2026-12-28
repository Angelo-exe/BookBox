function validaUtenteForm() {
    let formValido = true;

    // Resetta messaggi e classi al submit
    document.querySelectorAll('.error-message').forEach(msg => msg.textContent = '');
    document.querySelectorAll('.form-admin input, .form-admin select').forEach(input => {
        input.classList.remove('errore', 'valido');
    });

    // Username
    const username = document.getElementById('username');
    if (!username.value.trim()) {
        document.getElementById('username-error').textContent = 'Username obbligatorio.';
        username.classList.add('errore');
        formValido = false;
    } else {
        username.classList.add('valido');
    }

    // Nome
    const nome = document.getElementById('nome');
    if (!nome.value.trim()) {
        document.getElementById('nome-error').textContent = 'Nome obbligatorio.';
        nome.classList.add('errore');
        formValido = false;
    } else {
        nome.classList.add('valido');
    }

    // Cognome
    const cognome = document.getElementById('cognome');
    if (!cognome.value.trim()) {
        document.getElementById('cognome-error').textContent = 'Cognome obbligatorio.';
        cognome.classList.add('errore');
        formValido = false;
    } else {
        cognome.classList.add('valido');
    }

    // Email
    const email = document.getElementById('email');
    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    if (!email.value.trim()) {
        document.getElementById('email-error').textContent = 'Email obbligatoria.';
        email.classList.add('errore');
        formValido = false;
    } else if (!emailRegex.test(email.value)) {
        document.getElementById('email-error').textContent = 'Email non valida.';
        email.classList.add('errore');
        formValido = false;
    } else {
        email.classList.add('valido');
    }

    // Telefono (opzionale, ma se presente deve essere numerico)
    const telefono = document.getElementById('numero_telefono');
    if (telefono.value.trim() && !/^[0-9]{9,12}$/.test(telefono.value.trim())) {
        document.getElementById('numero_telefono-error').textContent = 'Telefono deve avere 9-12 cifre.';
        telefono.classList.add('errore');
        formValido = false;
    } else if (telefono.value.trim()) {
        telefono.classList.add('valido');
    }

    // Ruolo
    const ruolo = document.getElementById('ruolo');
    if (!ruolo.value.trim()) {
        document.getElementById('ruolo-error').textContent = 'Seleziona un ruolo.';
        ruolo.classList.add('errore');
        formValido = false;
    } else {
        ruolo.classList.add('valido');
    }

    return formValido;
}

// Rimuove rosso/verde mentre digiti
document.addEventListener("DOMContentLoaded", () => {
    document.querySelectorAll('.form-admin input, .form-admin select').forEach(input => {
        input.addEventListener('input', () => {
            input.classList.remove('errore', 'valido');
            const errorEl = document.getElementById(input.id + '-error');
            if (errorEl) errorEl.textContent = '';
        });
    });
});

// JS VALIDAZIONE MODIFICA / NUOVO LIBRO
function validaLibroForm() {
    let formValido = true;

    // Reset messaggi e classi
    document.querySelectorAll('form input, form textarea').forEach(input => {
        input.classList.remove('errore', 'valido');
    });
    document.querySelectorAll('.error-message').forEach(msg => msg.textContent = '');

    // Titolo
    const titolo = document.getElementById('titolo');
    if (!titolo.value.trim()) {
        document.getElementById('titolo-error').textContent = 'Il titolo è obbligatorio.';
        titolo.classList.add('errore');
        formValido = false;
    } else {
        titolo.classList.add('valido');
    }

    // Autore
    const autore = document.getElementById('autore');
    if (!autore.value.trim()) {
        document.getElementById('autore-error').textContent = 'L\'autore è obbligatorio.';
        autore.classList.add('errore');
        formValido = false;
    } else {
        autore.classList.add('valido');
    }

    // Prezzo
    const prezzo = document.getElementById('prezzo');
    if (!prezzo.value.trim() || isNaN(prezzo.value) || Number(prezzo.value) <= 0) {
        document.getElementById('prezzo-error').textContent = 'Inserisci un prezzo valido.';
        prezzo.classList.add('errore');
        formValido = false;
    } else {
        prezzo.classList.add('valido');
    }

    // Sconto
    const sconto = document.getElementById('sconto');
    if (sconto.value) {
        const scontoVal = Number(sconto.value);
        if (isNaN(scontoVal) || scontoVal < 0 || scontoVal > 100) {
            document.getElementById('sconto-error').textContent = 'Inserisci un valore tra 0 e 100.';
            sconto.classList.add('errore');
            formValido = false;
        } else {
            sconto.classList.add('valido');
        }
    }

    // ISBN
    const isbn = document.getElementById('isbn');
    if (!isbn.value.trim()) {
        document.getElementById('isbn-error').textContent = 'L\'ISBN è obbligatorio.';
        isbn.classList.add('errore');
        formValido = false;
    } else {
        isbn.classList.add('valido');
    }

    // Disponibilità
    const disponibilita = document.getElementById('disponibilita');
    if (!disponibilita.value.trim() || isNaN(disponibilita.value) || Number(disponibilita.value) < 0) {
        document.getElementById('disponibilita-error').textContent = 'Inserisci una disponibilità valida.';
        disponibilita.classList.add('errore');
        formValido = false;
    } else {
        disponibilita.classList.add('valido');
    }

    // Data di uscita
    const dataUscita = document.getElementById('dataUscita');
    if (!dataUscita.value) {
        document.getElementById('dataUscita-error').textContent = 'La data di uscita è obbligatoria.';
        dataUscita.classList.add('errore');
        formValido = false;
    } else {
        dataUscita.classList.add('valido');
    }


    // Immagine
    const immagine = document.getElementById('immagine');
    if (immagine && immagine.files.length > 0) {
        const file = immagine.files[0];
        const allowedTypes = ["image/jpeg", "image/png", "image/gif"];
        if (!allowedTypes.includes(file.type)) {
            document.getElementById('immagine-error').textContent = 'Formato immagine non valido (solo JPG, PNG, GIF).';
            immagine.classList.add('errore');
            formValido = false;
        }
        if (file.size > 2 * 1024 * 1024) {
            document.getElementById('immagine-error').textContent = 'L\'immagine non deve superare i 2MB.';
            immagine.classList.add('errore');
            formValido = false;
        }
    }

    return formValido;
}

// Anteprima immagine in tempo reale e rimozione rosso/verde
document.addEventListener("DOMContentLoaded", () => {
    const immagineInput = document.getElementById('immagine');
    const preview = document.querySelector('.preview-img');
    if (immagineInput) {
        immagineInput.addEventListener('change', e => {
            const file = e.target.files[0];
            if (file) {
                const reader = new FileReader();
                reader.onload = function(ev) {
                    if (preview) preview.src = ev.target.result;
                }
                reader.readAsDataURL(file);
            }
        });
    }

    document.querySelectorAll('form input, form textarea').forEach(input => {
        input.addEventListener('input', () => {
            input.classList.remove('errore', 'valido');
            const errorEl = document.getElementById(input.id + '-error');
            if (errorEl) errorEl.textContent = '';
        });
    });
});

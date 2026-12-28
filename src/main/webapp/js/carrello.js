// Validazione quantità carrello lato client

function validaQuantita(form) {
    let input = form.querySelector('.quantita-input');
    let erroreEl = form.querySelector('.error-message');
    let valido = true;

    // Reset classi e testo
    input.classList.remove('errore', 'valido');
    erroreEl.textContent = '';
    erroreEl.classList.remove('errore');

    let valore = input.value.trim();
    let max = parseInt(input.dataset.max);

    // Quantità <1 o > disponibilità
    if (valore === '' || isNaN(valore) || Number(valore) < 1) {
        erroreEl.textContent = 'Inserisci una quantità valida (min 1).';
        erroreEl.classList.add('errore');
        input.classList.add('errore');
        valido = false;
    } else if (Number(valore) > max) {
        erroreEl.textContent = 'La quantità richiesta supera la disponibilità. Disponibili: ' + max;
        erroreEl.classList.add('errore');
        input.classList.add('errore');
        valido = false;
    }

    return valido;
}

// VALIDAZIONE LATO CLIENT - CONFERMA ORDINE

document.addEventListener("DOMContentLoaded", () => {

    // Input numerici eventuali
    const inputs = document.querySelectorAll(".order-container input[type='number']");

    inputs.forEach(input => {
        input.addEventListener("input", () => {
            input.classList.remove("errore", "valido");
            const errorEl = input.nextElementSibling;
            if (errorEl && errorEl.classList.contains("error-message")) {
                errorEl.textContent = '';
            }
        });
    });

    // Controllo form
    const form = document.querySelector("form");
    if (form) {
        form.addEventListener("submit", (e) => {
            let formValido = true;
            inputs.forEach(input => {
                const val = input.value.trim();
                if (!val || isNaN(val) || Number(val) < 0) {
                    let errorEl = input.nextElementSibling;
                    if (!errorEl || !errorEl.classList.contains("error-message")) {
                        errorEl = document.createElement("div");
                        errorEl.classList.add("error-message");
                        input.parentNode.insertBefore(errorEl, input.nextSibling);
                    }
                    errorEl.textContent = "Inserisci un valore valido";
                    input.classList.add("errore");
                    formValido = false;
                } else {
                    input.classList.add("valido");
                }
            });

            if (!formValido) e.preventDefault();
        });
    }

    // Controllo tabella ordini
    const orderTable = document.querySelector(".order-table tbody");
    if (orderTable && orderTable.children.length === 0) {
        alert("Il tuo ordine non contiene articoli. Verrai reindirizzato al carrello.");
        window.location.href = contextPath + "/carrello";
    }
});

// LIBRO SINGOLO - JS

document.addEventListener("DOMContentLoaded", () => {
    const form = document.getElementById("form-aggiungi");
    const quantitaInput = document.getElementById("quantita");
    const errorMessage = document.querySelector(".error-message");
    const availabilityDot = document.querySelector(".availability .dot");

    // VALIDAZIONE QUANTITÀ E AGGIORNAMENTO PALLINO
    if (form && quantitaInput) {
        // Funzione per aggiornare il pallino in base alla disponibilità
        const aggiornaPallino = () => {
            const disponibilita = parseInt(quantitaInput.dataset.disponibilita, 10) || 0;
            if (availabilityDot) {
                if (disponibilita > 0) {
                    availabilityDot.classList.add("available");
                    availabilityDot.classList.remove("unavailable");
                } else {
                    availabilityDot.classList.add("unavailable");
                    availabilityDot.classList.remove("available");
                }
            }
        };

        // Aggiorna subito al caricamento della pagina
        aggiornaPallino();

        // Aggiornamento pallino quando si cambia il valore di quantità (se vuoi renderlo dinamico)
        quantitaInput.addEventListener("input", aggiornaPallino);

        form.addEventListener("submit", (e) => {
            const disponibilita = parseInt(quantitaInput.dataset.disponibilita, 10) || 0;
            const quantita = parseInt(quantitaInput.value, 10);

            if (quantita < 1 || quantita > disponibilita) {
                e.preventDefault();
                quantitaInput.classList.add("errore");
                errorMessage.textContent = `La quantità deve essere compresa tra 1 e ${disponibilita}.`;
            } else {
                quantitaInput.classList.remove("errore");
                errorMessage.textContent = "";
            }
        });
    }

    // TOGGLE TAB DESCRIZIONE / DETTAGLI
    const tabButtons = document.querySelectorAll(".tab-buttons button");
    const tabContents = document.querySelectorAll(".tab-content");

    tabButtons.forEach(btn => {
        btn.addEventListener("click", () => {
            const target = btn.dataset.target;

            // Nasconde tutti i contenuti
            tabContents.forEach(tc => tc.classList.remove("active"));

            // Mostra quello selezionato
            const activeContent = document.getElementById(target);
            if (activeContent) {
                activeContent.classList.add("active");
            }
        });
    });
});

// GESTIONE TABS (aggiornamento classi active)
const tabButtons = document.querySelectorAll(".tab-buttons button");
const tabContents = document.querySelectorAll(".tab-content");

tabButtons.forEach(btn => {
    btn.addEventListener("click", () => {
        // rimuovi attivo da tutti
        tabButtons.forEach(b => b.classList.remove("active"));
        tabContents.forEach(tc => tc.classList.remove("active"));

        // aggiungi attivo al cliccato
        btn.classList.add("active");
        document.getElementById(btn.dataset.target).classList.add("active");
    });
});

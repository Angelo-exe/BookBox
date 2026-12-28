document.addEventListener("DOMContentLoaded", function() {
    // Seleziona tutti i contenitori delle righe di libri
    const rows = document.querySelectorAll(".book-row-container");

    rows.forEach(container => {
        const row = container.querySelector(".book-row");      // La riga con i libri
        const prevBtn = container.querySelector(".book-btn.prev"); // Bottone precedente
        const nextBtn = container.querySelector(".book-btn.next"); // Bottone successivo
        const scrollAmount = 220; // Quantità di scroll ad ogni click

        // Funzione per scorrere avanti
        nextBtn.addEventListener("click", () => {
            row.scrollBy({ left: scrollAmount, behavior: "smooth" });

            // Se raggiungiamo la fine, riportiamo all'inizio per effetto infinito
            setTimeout(() => {
                if (row.scrollLeft + row.clientWidth >= row.scrollWidth - 1) {
                    row.scrollLeft = 0;
                }
            }, 300);
        });

        // Funzione per scorrere indietro
        prevBtn.addEventListener("click", () => {
            row.scrollBy({ left: -scrollAmount, behavior: "smooth" });

            // Se raggiungiamo l'inizio, portiamo alla fine per effetto infinito
            setTimeout(() => {
                if (row.scrollLeft <= 1) {
                    row.scrollLeft = row.scrollWidth - row.clientWidth;
                }
            }, 300);
        });

        // Scroll manuale con mouse/touch
        row.addEventListener("scroll", () => {
            // Non disabilito più i bottoni, perché il carosello è infinito
        });

        // Inizializzazione: inizia all'inizio della riga
        row.scrollLeft = 0;
    });
});

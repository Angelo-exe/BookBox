// NOVITA - JS
// Filtraggio dinamico con AJAX e gestione copertina/placeholder

document.addEventListener("DOMContentLoaded", () => {

    // Recupero del form dei filtri (radio button)
    const filterForm = document.getElementById("filtersForm");
    if (!filterForm) return; // se non esiste il form esco

    // Recupero tutti i radio button del filtro
    const radioButtons = Array.from(filterForm.querySelectorAll("input[name='ordine']"));

    // Recupero il contenitore della griglia libri
    const bookGrid = document.querySelector(".book-grid");
    if (!bookGrid) return;

    // LISTENER SU RADIO BUTTON
    radioButtons.forEach(radio => {
        radio.addEventListener("change", () => {
            inviaFiltriAjax(); // invio AJAX al cambio radio
        });
    });

    // FUNZIONE INVIO AJAX
    function inviaFiltriAjax() {
        const formData = new FormData(filterForm);
        const params = new URLSearchParams();

        // Converto FormData in query string
        for (let pair of formData.entries()) {
            params.append(pair[0], pair[1]);
        }

        // Mostro animazione di caricamento
        bookGrid.innerHTML = '<p class="loading">Caricamento...</p>';

        // Fetch GET con parametro ajax=true
        fetch(`${filterForm.action}?ajax=true&${params.toString()}`, {
            method: "GET",
            headers: { "X-Requested-With": "XMLHttpRequest" }
        })
            .then(response => response.json())
            .then(libri => {
                if (libri.length > 0) {
                    // Ricreo le card dei libri dinamicamente
                    bookGrid.innerHTML = libri.map(libro => {
                        // GESTIONE IMMAGINE / PLACEHOLDER
                        let imgHtml = '';
                        if (libro.immagine) {
                            let imgPath = libro.immagine.includes('/covers/')
                                ? libro.immagine.split('/covers/')[1]
                                : libro.immagine;
                            imgHtml = `<img src="${window.contextPath}/cover/${imgPath}" 
                                   alt="Copertina di ${libro.titolo || ''}" class="book-cover"/>`;
                        } else {
                            imgHtml = `<div class="placeholder-img">Nessuna immagine disponibile</div>`;
                        }


                        // GESTIONE PREZZO E SCONTO

                        let prezzoHtml = "Non disponibile";
                        if (libro.prezzo) {
                            const prezzo = Number(libro.prezzo).toFixed(2);
                            if (libro.prezzoScontato && Number(libro.prezzoScontato) < Number(libro.prezzo)) {
                                const prezzoScontato = Number(libro.prezzoScontato).toFixed(2);
                                const percentuale = libro.percentualeSconto ? `${libro.percentualeSconto}%` : "";
                                prezzoHtml = `
                                <span class="original-price">€ ${prezzo}</span>
                                <span class="discount-percent">-${percentuale}</span>
                                <span class="discounted-price">€ ${prezzoScontato}</span>
                            `;
                            } else {
                                prezzoHtml = `€ ${prezzo}`;
                            }
                        }

                        // CREAZIONE CARD COMPLETA
                        return `
                    <div class="book-card">
                        ${imgHtml}
                        <h3>${libro.titolo || "Titolo non disponibile"}</h3>
                        <p class="autore">${libro.autore || "Autore sconosciuto"}</p>
                        <p class="price">${prezzoHtml}</p>
                        <div class="book-actions">
                            <a href="${filterForm.action.replace("/novita","/libri")}?id=${libro.idLibro}" class="btn-detail">Dettagli</a>
                            <form action="${filterForm.action.replace("/novita", "/carrello")}" method="post">
                                <input type="hidden" name="idLibro" value="${libro.idLibro}"/>
                                <button type="submit" class="btn-cart">Aggiungi</button>
                            </form>
                        </div>
                    </div>
                    `;
                    }).join("");
                } else {
                    bookGrid.innerHTML = '<p class="no-results">Nessun libro trovato con i filtri selezionati.</p>';
                }
            })
            .catch(err => {
                console.error("Errore caricamento novità:", err);
                bookGrid.innerHTML = '<p class="error">Errore nel caricamento dei libri.</p>';
            });
    }

    // CARICAMENTO INIZIALE
    // Eseguo subito AJAX al caricamento della pagina
    inviaFiltriAjax();

});

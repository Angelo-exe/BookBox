// CONSIGLIATI - JS
// Filtraggio dinamico con AJAX e gestione copertina/placeholder

document.addEventListener("DOMContentLoaded", () => {

    const filterForm = document.getElementById("filtersForm");
    if (!filterForm) return; // se non esiste il form filtri esco

    const radioButtons = Array.from(filterForm.querySelectorAll("input[name='filtro']"));
    const bookGrid = document.querySelector(".book-grid");

    if (!bookGrid) return;


    // LISTENER SU RADIO BUTTON FILTRO
    radioButtons.forEach(radio => {
        radio.addEventListener("change", () => {
            inviaFiltriAjax();
        });
    });


    // FUNZIONE INVIO FILTRI AJAX
    function inviaFiltriAjax() {
        const formData = new FormData(filterForm);
        const params = new URLSearchParams();

        // trasformo i dati in query string
        for (let pair of formData.entries()) {
            params.append(pair[0], pair[1]);
        }

        // animazione caricamento
        bookGrid.innerHTML = '<p class="loading">Caricamento...</p>';

        // fetch GET con parametro ajax=true
        fetch(`${filterForm.action}?ajax=true&${params.toString()}`, {
            method: "GET",
            headers: { "X-Requested-With": "XMLHttpRequest" }
        })
            .then(response => response.json())
            .then(libri => {
                if (libri.length > 0) {
                    // ricreo le card dinamicamente
                    bookGrid.innerHTML = libri.map(libro => {


                        // GESTIONE IMMAGINE / PLACEHOLDER
                        let imgHtml = '';
                        if (libro.immagine) {
                            // costruisco percorso corretto come in libri.js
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
                                <a href="${filterForm.action.replace("/consigliati","/libri")}?id=${libro.idLibro}" class="btn-detail">Dettagli</a>
                                <form action="${filterForm.action.replace("/consigliati", "/carrello")}" method="post">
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
                console.error("Errore caricamento libri consigliati:", err);
                bookGrid.innerHTML = '<p class="error">Errore nel caricamento dei libri.</p>';
            });
    }

});

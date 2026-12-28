//  LIBRI - JS
// Filtraggio dinamico con AJAX, gestione filtri e animazioni


document.addEventListener("DOMContentLoaded", () => {

    const filterForm = document.getElementById("filtersForm");
    if (!filterForm) return; // se non esiste il form filtri esco

    // INPUT FILTRI
    const prezzoInputs = Array.from(filterForm.querySelectorAll("input[name='prezzo']"));
    const genereInputs = Array.from(filterForm.querySelectorAll("input[name='genere']"));
    const ordinaInputs = Array.from(filterForm.querySelectorAll("input[name='ordina']"));

    const prezzoAny = filterForm.querySelector("input[name='prezzo'][value='any']");
    const genereTutti = filterForm.querySelector("input[name='genere'][value='Tutti']");
    const bookGrid = document.querySelector(".book-grid"); // griglia libri da aggiornare


    // GESTIONE DROPDOWN FILTRI
    const filterToggles = document.querySelectorAll(".filter-toggle");
    filterToggles.forEach(toggle => {
        toggle.addEventListener("click", () => {
            const options = toggle.nextElementSibling;
            const isOpen = options.classList.contains("open");

            // chiudo tutti i dropdown aperti
            document.querySelectorAll(".filter-options").forEach(o => o.classList.remove("open"));

            if (!isOpen) options.classList.add("open"); // apro quello cliccato
        });
    });

    // GESTIONE AUTOMATICA "Qualsiasi / Tutti"
    prezzoInputs.forEach(input => {
        input.addEventListener("change", () => {
            // se seleziono una checkbox diversa da "any", deseleziono "any"
            if (input.value !== "any") prezzoAny.checked = false;

            const checkedPrezzi = prezzoInputs.filter(i => i.checked && i.value !== "any");
            // se nessuna selezionata, seleziono automaticamente "any"
            if (checkedPrezzi.length === 0) prezzoAny.checked = true;

            inviaFiltriAjax(); // invio filtraggio dinamico
        });
    });

    genereInputs.forEach(input => {
        input.addEventListener("change", () => {
            // se seleziono una checkbox diversa da "Tutti", deseleziono "Tutti"
            if (input.value !== "Tutti") genereTutti.checked = false;

            const checkedGeneri = genereInputs.filter(i => i.checked && i.value !== "Tutti");
            // se nessuna selezionata, seleziono automaticamente "Tutti"
            if (checkedGeneri.length === 0) genereTutti.checked = true;

            inviaFiltriAjax(); // invio filtraggio dinamico
        });
    });

    // LISTENER RADIO BUTTON ORDINAMENTO
    ordinaInputs.forEach(input => {
        input.addEventListener("change", () => {
            inviaFiltriAjax(); // invio filtraggio quando cambia ordinamento
        });
    });

    // FUNZIONE INVIO FILTRI VIA AJAX
    function inviaFiltriAjax() {
        const formData = new FormData(filterForm); // prendo tutti i filtri
        const params = new URLSearchParams();

        // trasformo i valori multipli (checkbox) in query string
        for (let pair of formData.entries()) {
            params.append(pair[0], pair[1]);
        }

        // mostro animazione caricamento nella griglia
        bookGrid.innerHTML = '<p class="loading">Caricamento...</p>';

        // fetch GET con parametro ajax=true lato servlet
        fetch(`${filterForm.action}?ajax=true&${params.toString()}`, {
            method: "GET",
            headers: { "X-Requested-With": "XMLHttpRequest" }
        })
            .then(response => response.json()) // ricevo JSON dei libri
            .then(libri => {
                if (libri.length > 0) {
                    // ricreo le card dinamicamente
                    bookGrid.innerHTML = libri.map(libro => {
                        // gestione immagine o placeholder

                        let imgHtml = '';
                        if (libro.immagine) {
                            imgHtml = `<img src="${filterForm.action.replace("/libri","/cover")}/${libro.immagine.split('/covers/')[1]}"
                                        alt="Copertina di ${libro.titolo || ''}" class="book-cover"/>`;
                        } else {
                            imgHtml = `<div class="placeholder-img">Nessuna immagine disponibile</div>`;
                        }

                        // gestione prezzo e sconto

                        let prezzoHtml = "Non disponibile";
                        if (libro.prezzoScontato && libro.prezzoScontato < libro.prezzo) {
                            prezzoHtml = `
                            <span class="original-price">€ ${libro.prezzo.toFixed(2)}</span>
                            <span class="discount-percent">-${libro.percentualeSconto}%</span>
                            <span class="discounted-price">€ ${libro.prezzoScontato.toFixed(2)}</span>
                        `;
                        } else if (libro.prezzo) {
                            prezzoHtml = `€ ${libro.prezzo.toFixed(2)}`;
                        }


                        // ritorno card libro completa
                        return `
                        <div class="book-card">
                            ${imgHtml}
                            <h3>${libro.titolo || "Titolo non disponibile"}</h3>
                            <p class="autore">${libro.autore || "Autore sconosciuto"}</p>
                            <p class="price">${prezzoHtml}</p>
                            <div class="book-actions">
                                <a href="${filterForm.action}?id=${libro.idLibro}" class="btn-detail">Dettagli</a>
                                <form action="${filterForm.action.replace("/libri", "/carrello")}" method="post">
                                    <input type="hidden" name="idLibro" value="${libro.idLibro}"/>
                                    <button type="submit" class="btn-cart">Aggiungi</button>
                                </form>
                            </div>
                        </div>
                    `;
                    }).join("");
                } else {
                    // nessun libro trovato
                    bookGrid.innerHTML = '<p class="no-results">Nessun libro trovato con i filtri selezionati.</p>';
                }
            })
            .catch(err => {
                console.error("Errore caricamento libri:", err);
                bookGrid.innerHTML = '<p class="error">Errore nel caricamento dei libri.</p>';
            });
    }


});

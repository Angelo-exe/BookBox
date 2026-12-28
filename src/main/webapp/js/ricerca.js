// gestione dei suggerimenti AJAX per la barra di ricerca
document.addEventListener("DOMContentLoaded", () => {
    // Prendo gli elementi dal DOM
    const searchInput = document.getElementById("barra-ricerca");   // campo input
    const suggestionsBox = document.getElementById("suggestions");  // box dei suggerimenti

    // Se non trovo gli elementi, esco subito
    if (!searchInput || !suggestionsBox) return;

    // Funzione per svuotare i suggerimenti
    const clearSuggestions = () => {
        suggestionsBox.innerHTML = "";
    };

    // Evento ogni volta che l'utente scrive
    searchInput.addEventListener("input", function () {
        const query = this.value.trim(); // rimuovo spazi iniziali/finali

        // Se la query è troppo corta, pulisco i suggerimenti e non faccio nulla
        if (query.length < 2) {
            clearSuggestions();
            return;
        }

        // Chiamata AJAX al servlet dei suggerimenti
        fetch(`${window.contextPath || ""}/suggerimenti-ricerca?q=${encodeURIComponent(query)}`)
            .then(res => {
                if (!res.ok) throw new Error("Errore nella risposta del server");
                return res.json(); // ricevo i dati in formato JSON
            })
            .then(data => {
                // Pulisco i suggerimenti precedenti
                clearSuggestions();

                // Se non ci sono risultati, non faccio nulla
                if (!data || data.length === 0) return;

                // Creo un elemento div per ogni libro suggerito
                data.forEach(libro => {
                    const item = document.createElement("div");
                    item.className = "suggestion-item";
                    item.textContent = libro.titolo;

                    // Clic -> manda direttamente alla pagina dettaglio libro
                    item.onclick = () => {
                        // Imposto il titolo nell'input (in teoria è facoltativo)
                        searchInput.value = libro.titolo;
                        // Redirect diretto alla pagina libro-singolo con id
                        window.location.href = `${window.contextPath || ""}/libri?id=${libro.id}`;
                    };

                    // Aggiungo il div al box dei suggerimenti
                    suggestionsBox.appendChild(item);
                });
            })
            .catch(err => {
                console.error("Errore suggerimenti:", err);
                clearSuggestions();
            });
    });

    // Se l'utente clicca fuori dall'input o dal box dei suggerimenti, nascondo i suggerimenti
    document.addEventListener("click", (e) => {
        if (!searchInput.contains(e.target) && !suggestionsBox.contains(e.target)) {
            clearSuggestions();
        }
    });
});

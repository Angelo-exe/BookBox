// VALIDAZIONE LATO CLIENT - CONFERMA ELIMINAZIONE UTENTE
document.addEventListener("DOMContentLoaded", () => {

    // Recupero il form
    const form = document.querySelector(".form-admin");

    if (form) {
        form.addEventListener("submit", (e) => {
            // Chiedo conferma all'utente prima di procedere
            const conferma = confirm("Sei sicuro di voler eliminare questo utente? Questa operazione non può essere annullata.");

            if (!conferma) {
                // Blocca l'invio del form se l'utente annulla
                e.preventDefault();
                return false;
            }

            return true;
        });
    }
});

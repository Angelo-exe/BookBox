// VALIDAZIONE LATO CLIENT - CONFERMA ELIMINAZIONE LIBRO
document.addEventListener("DOMContentLoaded", () => {
    const form = document.getElementById("formEliminaLibro");

    if (form) {
        form.addEventListener("submit", (e) => {
            const conferma = confirm("Sei sicuro di voler eliminare questo libro? Questa operazione non può essere annullata.");

            if (!conferma) {
                e.preventDefault(); // blocca l'invio del form se l'utente annulla
            }
        });
    }
});

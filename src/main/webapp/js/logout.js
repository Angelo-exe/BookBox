
// LOGOUT PERSONALIZZATO CON MODALE
document.addEventListener("DOMContentLoaded", () => {
    // Seleziona il link che punta al logout
    const logoutLink = document.querySelector("a[href$='/logout']");

    // Seleziona la modale e i pulsanti interni
    const modal = document.getElementById("logoutModal");
    const confirmBtn = document.getElementById("confirmLogout");
    const cancelBtn = document.getElementById("cancelLogout");

    // Controlla che tutti gli elementi esistano prima di aggiungere eventi
    if (logoutLink && modal && confirmBtn && cancelBtn) {

        // Clic sul link "Logout"
        logoutLink.addEventListener("click", (e) => {
            e.preventDefault();        // Blocca il comportamento standard
            modal.classList.remove("hidden"); // Mostra la modale
        });

        // Clic sul pulsante "Annulla"
        cancelBtn.addEventListener("click", () => {
            modal.classList.add("hidden"); // Nasconde la modale
        });

        // Clic sul pulsante "Sì, esci"
        confirmBtn.addEventListener("click", () => {
            window.location.href = logoutLink.href; // Reindirizza al logout
        });
    }
});

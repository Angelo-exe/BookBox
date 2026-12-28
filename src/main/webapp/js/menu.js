// Script per gestire il menu responsive
document.addEventListener("DOMContentLoaded", function () {
    // Recupero bottone hamburger e lista menu
    const hamburger = document.querySelector(".hamburger");
    const navLinks = document.querySelector(".nav-links");

    // Al click sul bottone, attiva/disattiva la classe "active"
    // che mostra/nasconde il menu su mobile
    hamburger.addEventListener("click", () => {
        navLinks.classList.toggle("active");
    });
});

//   SCRIPT CAROSELLO AUTOMATICO + NAVIGAZIONE


// Seleziona elementi
const slides = document.querySelector('.slides');
const slideElements = document.querySelectorAll('.slide');
const prevBtn = document.querySelector('.carousel-btn.prev');
const nextBtn = document.querySelector('.carousel-btn.next');
const indicators = document.querySelectorAll('.carousel-indicators button');

let index = 0;

// Funzione per aggiornare slide
function updateCarousel() {
    slides.style.transform = `translateX(-${index * 100}%)`;
    indicators.forEach((btn, i) => {
        btn.classList.toggle('active', i === index);
    });
}

// Eventi frecce
prevBtn.addEventListener('click', () => {
    index = (index > 0) ? index - 1 : slideElements.length - 1;
    updateCarousel();
});

nextBtn.addEventListener('click', () => {
    index = (index < slideElements.length - 1) ? index + 1 : 0;
    updateCarousel();
});

// Eventi indicatori
indicators.forEach((btn, i) => {
    btn.addEventListener('click', () => {
        index = i;
        updateCarousel();
    });
});

// Avvio autoplay
setInterval(() => {
    index = (index < slideElements.length - 1) ? index + 1 : 0;
    updateCarousel();
}, 5000);

package it.bookbox.controller;

import it.bookbox.model.bean.Libro;
import it.bookbox.model.dao.LibroDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@WebServlet("/offerte")
public class OfferteServlet extends HttpServlet {

    private final LibroDAO libroDAO = new LibroDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Recupera tutti i libri attivi
        List<Libro> tuttiLibri = libroDAO.findAll();

        // Filtra solo libri in offerta (prezzoScontato < prezzo)
        List<Libro> libriOfferta = tuttiLibri.stream()
                .filter(libro -> libro.getPrezzoScontato() != null
                        && libro.getPrezzoScontato().compareTo(libro.getPrezzo()) < 0)
                .collect(Collectors.toList());

        // Calcola percentuale sconto per ciascun libro
        libriOfferta.forEach(this::calcolaPercentualeSconto);

        // Aggiungi lista come attributo della request
        request.setAttribute("libriOfferta", libriOfferta);

        // Forward alla JSP
        request.getRequestDispatcher("/WEB-INF/jsp/offerte.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response); // POST delega a GET
    }


    // CALCOLO PERCENTUALE SCONTO
    private void calcolaPercentualeSconto(Libro libro) {
        if (libro.getPrezzoScontato() != null && libro.getPrezzoScontato().compareTo(libro.getPrezzo()) < 0) {
            BigDecimal prezzo = libro.getPrezzo();
            BigDecimal prezzoScontato = libro.getPrezzoScontato();
            BigDecimal percentuale = prezzo.subtract(prezzoScontato)
                    .divide(prezzo, 2, BigDecimal.ROUND_HALF_UP)
                    .multiply(BigDecimal.valueOf(100));
            libro.setPercentualeSconto(percentuale.setScale(0, BigDecimal.ROUND_HALF_UP));
        }
    }
}

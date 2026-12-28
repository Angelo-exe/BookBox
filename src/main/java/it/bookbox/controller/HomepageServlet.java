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

@WebServlet("/homepage")
public class HomepageServlet extends HttpServlet {

    private final LibroDAO libroDAO = new LibroDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Tutti i libri (per sezione "I nostri libri")
        List<Libro> libri = libroDAO.findAll();
        libri.forEach(this::calcolaPercentualeSconto);

        // 2. Top 10 libri più venduti
        List<Libro> top10Libri = libroDAO.findTopVenduti(10);
        top10Libri.forEach(this::calcolaPercentualeSconto);

        // 3. Libri in offerta
        List<Libro> libriInOfferta = libri.stream()
                .filter(libro -> libro.getPrezzoScontato() != null
                        && libro.getPrezzoScontato().compareTo(libro.getPrezzo()) < 0)
                .collect(Collectors.toList());

        libriInOfferta.forEach(this::calcolaPercentualeSconto);



        // Passaggio dati alla JSP
        request.setAttribute("libri", libri);
        request.setAttribute("top10Libri", top10Libri);
        request.setAttribute("libriInOfferta", libriInOfferta);

        request.getRequestDispatcher("/homepage.jsp").forward(request, response);
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response); // POST delega a GET
    }

    // CALCOLO PERCENTUALE SCONTO
    private void calcolaPercentualeSconto(Libro libro) {
        if (libro.getPrezzoScontato() != null
                && libro.getPrezzo() != null
                && libro.getPrezzoScontato().compareTo(libro.getPrezzo()) < 0) {

            BigDecimal prezzo = libro.getPrezzo();
            BigDecimal prezzoScontato = libro.getPrezzoScontato();
            BigDecimal percentuale = prezzo.subtract(prezzoScontato)
                    .divide(prezzo, 2, BigDecimal.ROUND_HALF_UP)
                    .multiply(BigDecimal.valueOf(100));
            libro.setPercentualeSconto(percentuale.setScale(0, BigDecimal.ROUND_HALF_UP));
        }
    }
}

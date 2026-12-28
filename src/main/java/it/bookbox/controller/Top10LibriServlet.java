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

@WebServlet("/top10_libri") // URL per accedere alla Top 10
public class Top10LibriServlet extends HttpServlet {

    private final LibroDAO libroDAO = new LibroDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Recupera i primi 10 libri più venduti
        List<Libro> top10Libri = libroDAO.findTopVenduti(10);

        // Calcolo percentuale sconto per ciascun libro
        top10Libri.forEach(this::calcolaPercentualeSconto);

        // Aggiungi la lista come attributo della request
        request.setAttribute("top10Libri", top10Libri);

        // Forward alla JSP (mettila in /WEB-INF/jsp/ per sicurezza)
        request.getRequestDispatcher("/WEB-INF/jsp/top10_libri.jsp")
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

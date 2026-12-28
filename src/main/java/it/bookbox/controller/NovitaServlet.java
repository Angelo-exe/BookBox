package it.bookbox.controller;

import it.bookbox.model.bean.Libro;
import it.bookbox.model.dao.LibroDAO;
import com.google.gson.Gson;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;

@WebServlet("/novita")
public class NovitaServlet extends HttpServlet {

    private final LibroDAO libroDAO = new LibroDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Libro> tuttiLibri = libroDAO.findAll();

        // Lettura parametro radio "ordine"
        String ordine = request.getParameter("ordine");
        if ("asc".equals(ordine)) {
            tuttiLibri.sort(Comparator.comparing(Libro::getDataUscita));
        } else {
            tuttiLibri.sort(Comparator.comparing(Libro::getDataUscita).reversed());
            ordine = "desc"; // default
        }
        request.setAttribute("selectedOrdine", ordine);

        // Calcolo percentuale sconto se presente
        tuttiLibri.forEach(this::calcolaPercentualeSconto);

        // Gestione richiesta AJAX
        String ajaxParam = request.getParameter("ajax");
        if ("true".equalsIgnoreCase(ajaxParam)) {
            response.setContentType("application/json");
            response.setCharacterEncoding("UTF-8");
            String json = new Gson().toJson(tuttiLibri);
            response.getWriter().write(json);
            return;
        }

        // Forward alla JSP
        request.setAttribute("libriNovita", tuttiLibri);
        request.getRequestDispatcher("/WEB-INF/jsp/novita.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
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

package it.bookbox.controller;

import it.bookbox.model.bean.Libro;
import it.bookbox.model.dao.LibroDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.google.gson.Gson;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@WebServlet("/consigliati")
public class ConsigliatiServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        LibroDAO dao = new LibroDAO();
        List<Libro> libri;

        //Recupero filtro radio
        // "staff" o "vendite"
        String filtro = request.getParameter("filtro");
        if (filtro == null || filtro.isEmpty()) filtro = "staff";

        //Recupero libri filtrati
        if ("vendite".equals(filtro)) {
            libri = dao.findTopVenduti();  // tutti i consigliati per vendite
        } else {
            libri = dao.findConsigliatiDalloStaff();  // consigliati dallo staff
        }

        //Calcolo sconto/percentuale per ogni libro
        libri.forEach(this::calcolaPercentualeSconto);

        //Gestione richiesta AJAX
        String ajaxParam = request.getParameter("ajax");
        if ("true".equalsIgnoreCase(ajaxParam)) {
            response.setContentType("application/json");
            response.setCharacterEncoding("UTF-8");
            String json = new Gson().toJson(libri);
            response.getWriter().write(json);
            return;
        }

        //Forward alla JSP completa
        request.setAttribute("libri", libri);
        request.setAttribute("selectedFiltro", filtro);
        request.getRequestDispatcher("/WEB-INF/jsp/consigliati.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }

    // Calcolo percentuale sconto
    private void calcolaPercentualeSconto(Libro libro) {
        if (libro.getPrezzoScontato() != null && libro.getPrezzoScontato().compareTo(libro.getPrezzo()) < 0) {
            BigDecimal prezzo = libro.getPrezzo();
            BigDecimal prezzoScontato = libro.getPrezzoScontato();
            BigDecimal percentuale = prezzo.subtract(prezzoScontato)
                    .divide(prezzo, 2, RoundingMode.HALF_UP)
                    .multiply(BigDecimal.valueOf(100));
            libro.setPercentualeSconto(percentuale.setScale(0, RoundingMode.HALF_UP));
        }
    }
}

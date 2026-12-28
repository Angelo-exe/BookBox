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
import java.io.PrintWriter;
import java.util.List;
import java.util.stream.Collectors;

@WebServlet("/suggerimenti-ricerca")
public class SuggerimentiRicercaServlet extends HttpServlet {

    /**
     * Questo servlet riceve la query parziale e restituisce una lista di libri
     * in formato JSON con titolo e ID, per i suggerimenti in tempo reale.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1️.Recupero query dalla barra di ricerca
        String query = request.getParameter("q");
        if (query == null || query.trim().isEmpty()) {
            response.setContentType("application/json");
            response.getWriter().write("[]"); // Lista vuota se query nulla
            return;
        }
        query = query.trim();

        // 2. Ricerca nel DB tramite LibroDAO
        LibroDAO libroDAO = new LibroDAO();
        List<Libro> risultati = libroDAO.cerca(query);

        // 3.Mappo solo i campi necessari per il suggerimento (titolo + id)
        List<Suggestion> suggestions = risultati.stream()
                .map(libro -> new Suggestion(libro.getIdLibro(), libro.getTitolo()))
                .collect(Collectors.toList());

        // 4️. Imposto risposta JSON
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        // 5️. Converto lista in JSON usando Gson
        Gson gson = new Gson();
        String json = gson.toJson(suggestions);

        try (PrintWriter out = response.getWriter()) {
            out.write(json);
        }
    }

    // Classe interna per i suggerimenti (solo titolo e ID)
    private static class Suggestion {
        private final int id;
        private final String titolo;

        public Suggestion(int id, String titolo) {
            this.id = id;
            this.titolo = titolo;
        }
    }
}

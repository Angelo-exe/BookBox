package it.bookbox.controller;

import it.bookbox.model.bean.Libro;
import it.bookbox.model.dao.LibroDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/ricerca")
public class RicercaServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        //Prendo la query dalla barra di ricerca
        String query = request.getParameter("q");
        //Se la query è nulla o vuota, vado alla home o mostra un messaggio
        if (query == null || query.trim().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/homepage.jsp");
            return;
        }


        //Rimuove spazi iniziali/finali
        query = query.trim();

        //Eseguo la ricerca tramite LibroDAO
        LibroDAO libroDAO = new LibroDAO();
        List<Libro> risultati = libroDAO.cerca(query);

        //Imposta i risultati come attributo
        request.setAttribute("risultati", risultati);
        //utile per mostrarla nella JSP
        request.setAttribute("query",query);

        //Chiamo la foward alla pagina dei risultati
        request.getRequestDispatcher("/WEB-INF/jsp/risultati.jsp").forward(request, response);
    }
}

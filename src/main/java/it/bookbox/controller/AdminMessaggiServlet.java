package it.bookbox.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Servlet per visualizzare i messaggi contatti lato admin.
 * Legge i messaggi dal file /WEB-INF/messaggi_contatti.txt
 */
@WebServlet("/admin/messaggi")
public class AdminMessaggiServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String filePath = request.getServletContext().getRealPath("/WEB-INF/messaggi_contatti.txt");
        List<String> messaggiList = new ArrayList<>();

        try {
            //Legge tutte le righe del file
            List<String> righe = Files.readAllLines(Paths.get(filePath));
            messaggiList.addAll(righe);
        } catch (IOException e) {
            e.printStackTrace();
            //Messaggio di errore in caso di problema
            messaggiList.add("[2025-01-01T00:00:00] Errore nella lettura dei messaggi.");
        }

        //Passo la lista dei messaggi alla JSP
        request.setAttribute("messaggi", messaggiList);
        request.getRequestDispatcher("/WEB-INF/jsp/admin/admin_messaggi.jsp").forward(request, response);
    }
}

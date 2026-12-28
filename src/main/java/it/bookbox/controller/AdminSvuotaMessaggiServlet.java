package it.bookbox.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet per svuotare tutti i messaggi contatti
 */
@WebServlet("/admin/svuota-messaggi")
public class AdminSvuotaMessaggiServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String filePath = request.getServletContext().getRealPath("/WEB-INF/messaggi_contatti.txt");
        File file = new File(filePath);

        try (PrintWriter writer = new PrintWriter(file)) {
            writer.print(""); // Svuota il file
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Dopo lo svuotamento, reindirizza alla pagina messaggi
        response.sendRedirect(request.getContextPath() + "/admin/messaggi");
    }
}

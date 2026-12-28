package it.bookbox.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/chi-siamo")
public class ChiSiamoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        //Forward alla JSP che sta sotto WEB-INF
        request.getRequestDispatcher("/WEB-INF/jsp/chi-siamo.jsp").forward(request, response);
    }
}

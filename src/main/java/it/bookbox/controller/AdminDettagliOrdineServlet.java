package it.bookbox.controller;

import it.bookbox.model.bean.Utente;
import it.bookbox.model.bean.Ordine;
import it.bookbox.model.dao.OrdineDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.time.format.DateTimeFormatter;

/**
 * Servlet per visualizzare i dettagli di un ordine (solo admin).
 */
@WebServlet("/admin/ordini/dettagli")
public class AdminDettagliOrdineServlet extends HttpServlet {

    private final OrdineDAO ordineDAO = new OrdineDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Controllo accesso: solo admin
        HttpSession session = request.getSession(false);
        Utente utente = (session != null) ? (Utente) session.getAttribute("utente") : null;

        if (utente == null || !"admin".equalsIgnoreCase(utente.getRuolo())) {
            response.sendRedirect(request.getContextPath() + "/homepage");
            return;
        }

        // Recupero parametro ordine
        String idParam = request.getParameter("id");

        if (idParam == null || !idParam.matches("\\d+")) {
            request.getSession().setAttribute("messaggioErrore", "ID ordine non valido.");
            response.sendRedirect(request.getContextPath() + "/admin/ordini");
            return;
        }

        int idOrdine = Integer.parseInt(idParam);

        // Recupero ordine completo (con dettagli)
        Ordine ordine = ordineDAO.findById(idOrdine);

        if (ordine == null) {
            request.getSession().setAttribute("messaggioErrore", "Ordine non trovato.");
            response.sendRedirect(request.getContextPath() + "/admin/ordini");
            return;
        }

        // Formattazione data
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd 'alle ore' HH:mm:ss");
        ordine.setDataOrdineFormattata(ordine.getDataOrdine().format(formatter));

        // Passo i dati alla JSP
        request.setAttribute("ordine", ordine);
        request.setAttribute("dettagli", ordine.getDettagli());

        request.getRequestDispatcher("/WEB-INF/jsp/admin/dettagli_ordine.jsp").forward(request, response);
    }
}

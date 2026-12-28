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
import java.util.List;

/**
 * Servlet per la gestione degli ordini lato admin.
 * - Senza parametro id -> mostra la lista di tutti gli ordini
 * - Con parametro id  ->  mostra i dettagli di un ordine specifico
 */
@WebServlet("/admin/ordini")
public class AdminOrdiniServlet extends HttpServlet {

    private final OrdineDAO ordineDAO = new OrdineDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        //Controllo accesso: solo admin
        HttpSession session = request.getSession(false);
        Utente utente = (session != null) ? (Utente) session.getAttribute("utente") : null;

        if (utente == null || !"admin".equalsIgnoreCase(utente.getRuolo())) {
            response.sendRedirect(request.getContextPath() + "/homepage");
            return;
        }

        //Controllo parametro "id"
        String idParam = request.getParameter("id");

        if (idParam == null) {
            //Nessun id -> lista ordini
            List<Ordine> ordini = ordineDAO.findAll();

            //Formattazione data
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd 'alle ore' HH:mm:ss");
            for (Ordine ordine : ordini) {
                ordine.setDataOrdineFormattata(ordine.getDataOrdine().minusHours(2).format(formatter));
            }

            request.setAttribute("ordini", ordini);
            request.getRequestDispatcher("/WEB-INF/jsp/admin/ordini.jsp").forward(request, response);

        } else {
            //Id presente -> dettagli ordine
            if (!idParam.matches("\\d+")) {
                request.getSession().setAttribute("messaggioErrore", "ID ordine non valido.");
                response.sendRedirect(request.getContextPath() + "/admin/ordini");
                return;
            }

            int idOrdine = Integer.parseInt(idParam);
            Ordine ordine = ordineDAO.findById(idOrdine);

            if (ordine == null) {
                request.getSession().setAttribute("messaggioErrore", "Ordine non trovato.");
                response.sendRedirect(request.getContextPath() + "/admin/ordini");
                return;
            }

            request.setAttribute("idOrdine", idOrdine);
            request.setAttribute("dettagli", ordine.getDettagli());

            request.getRequestDispatcher("/WEB-INF/jsp/admin/dettagli_ordine.jsp").forward(request, response);
        }
    }
}

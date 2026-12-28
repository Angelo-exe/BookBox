package it.bookbox.controller;

import it.bookbox.model.bean.DettaglioOrdine;
import it.bookbox.model.bean.Libro;
import it.bookbox.model.bean.Ordine;
import it.bookbox.model.bean.Utente;
import it.bookbox.model.dao.LibroDAO;
import it.bookbox.model.dao.OrdineDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@WebServlet("/dettaglio-ordine")
public class DettaglioOrdineServlet extends HttpServlet {

    private final OrdineDAO ordineDAO = new OrdineDAO();
    private final LibroDAO libroDAO = new LibroDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("utente") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String idOrdineStr = request.getParameter("idOrdine");
        if (idOrdineStr == null) {
            response.sendRedirect(request.getContextPath() + "/storico-ordini");
            return;
        }

        int idOrdine;
        try {
            idOrdine = Integer.parseInt(idOrdineStr);
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/storico-ordini");
            return;
        }

        Ordine ordine = ordineDAO.findById(idOrdine);
        Utente utente = (Utente) session.getAttribute("utente");
        if (ordine == null || ordine.getIdUtente() != utente.getIdUtente()) {
            response.sendRedirect(request.getContextPath() + "/storico-ordini");
            return;
        }

        // Recupero dettagli ordine
        List<DettaglioOrdine> dettagli = ordine.getDettagli();

        // Imposto il libro completo e prezzo unitario per ciascun dettaglio
        for (DettaglioOrdine dett : dettagli) {
            Libro libroCompleto = libroDAO.findById(dett.getIdLibro());
            dett.setLibro(libroCompleto);

            if (libroCompleto.getPrezzoScontato() != null &&
                    libroCompleto.getPrezzoScontato().compareTo(BigDecimal.ZERO) > 0) {
                dett.setPrezzoUnitario(libroCompleto.getPrezzoScontato());
            } else {
                dett.setPrezzoUnitario(libroCompleto.getPrezzo());
            }
        }

        // Formattazione data
        // Il DB salva la data come DATETIME senza informazioni di fuso orario.
        // Per visualizzare correttamente l'orario locale, sottraiamo manualmente 2 ore.
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd 'alle ore' HH:mm:ss");
        String dataFormattata = ordine.getDataOrdine().minusHours(2).format(formatter);


        request.setAttribute("dataOrdine", dataFormattata);

        request.setAttribute("ordine", ordine);
        request.setAttribute("dettagli", dettagli);
        request.setAttribute("dataOrdine", dataFormattata);

        request.getRequestDispatcher("/WEB-INF/jsp/dettaglio-ordine.jsp").forward(request, response);
    }
}

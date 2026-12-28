package it.bookbox.controller;

import it.bookbox.model.bean.DettaglioOrdine;
import it.bookbox.model.bean.Ordine;
import it.bookbox.model.bean.Utente;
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
import java.util.ArrayList;
import java.util.List;

@WebServlet("/storico-ordini")
public class StoricoOrdiniServlet extends HttpServlet {

    private final OrdineDAO ordineDAO = new OrdineDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("utente") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        Utente utente = (Utente) session.getAttribute("utente");
        List<Ordine> ordini = ordineDAO.findByUtente(utente.getIdUtente());

        for (Ordine ordine : ordini) {
            if (ordine.getDettagli() == null) {
                ordine.setDettagli(new ArrayList<>());
            }

            // Formattazione data
            // Il DB salva la data come DATETIME senza informazioni di fuso orario.
            // Per visualizzare correttamente l'orario locale, sottraiamo manualmente 2 ore.
            if (ordine.getDataOrdine() != null) {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd 'alle ore' HH:mm:ss");
                ordine.setDataOrdineFormattata(ordine.getDataOrdine().minusHours(2).format(formatter));
            }


            // Assicurarsi che ogni prezzo unitario sia valorizzato
            for (DettaglioOrdine dett : ordine.getDettagli()) {
                if (dett.getPrezzoUnitario() == null) {
                    if (dett.getLibro() != null && dett.getLibro().getPrezzo() != null) {
                        dett.setPrezzoUnitario(dett.getLibro().getPrezzo());
                    } else {
                        dett.setPrezzoUnitario(BigDecimal.ZERO);
                    }
                }
            }
        }

        request.setAttribute("ordini", ordini);
        request.getRequestDispatcher("/WEB-INF/jsp/storico-ordini.jsp").forward(request, response);
    }
}

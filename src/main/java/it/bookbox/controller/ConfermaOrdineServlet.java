package it.bookbox.controller;

import it.bookbox.model.bean.*;
import it.bookbox.model.dao.CarrelloDAO;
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
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/confermaOrdine")
public class ConfermaOrdineServlet extends HttpServlet {

    private final CarrelloDAO carrelloDAO = new CarrelloDAO();
    private final OrdineDAO ordineDAO = new OrdineDAO();
    private final LibroDAO libroDAO = new LibroDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect(request.getContextPath() + "/carrello");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Utente utente = (Utente) session.getAttribute("utente");

        BigDecimal totale = BigDecimal.ZERO;
        int idOrdine;
        Ordine ordine;
        List<ItemCarrello> carrello = new ArrayList<>();

        if (utente != null) {
            carrello = carrelloDAO.getCarrello(utente.getIdUtente());

            if (carrello == null || carrello.isEmpty()) {
                response.sendRedirect(request.getContextPath() + "/carrello");
                return;
            }

            //Calcolo il totale usando getSubTotale()
            for (ItemCarrello item : carrello) {
                System.out.println("[ConfermaOrdine] item: idLibro=" + item.getLibro().getIdLibro() +
                        ", titolo=" + item.getLibro().getTitolo() +
                        ", quantita=" + item.getQuantita() +
                        ", prezzo=" + item.getPrezzo() +
                        ", subTotale=" + item.getSubTotale());
                totale = totale.add(item.getSubTotale());
            }

            //Inserisco ordine nel DB
            idOrdine = ordineDAO.inserisciOrdine(utente.getIdUtente(), totale, carrello);

            //Aggiorno disponibilità e copie vendute
            for (ItemCarrello item : carrello) {
                libroDAO.aggiornaDisponibilitaECopieVendute(item.getLibro().getIdLibro(), item.getQuantita());
            }

            //Svuoto il carrello utente
            carrelloDAO.svuotaCarrello(utente.getIdUtente());

            //Creo oggetto ordine da passare alla JSP
            ordine = new Ordine(idOrdine, utente.getIdUtente(), LocalDateTime.now(), totale);
            ordine.setDettagliFromItemCarrello(carrello);

            //Formatto la data
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd 'alle ore' HH:mm:ss");
            String dataFormattata = ordine.getDataOrdine().format(formatter);

            request.setAttribute("ordine", ordine);
            request.setAttribute("dettagli", ordine.toItemCarrelloList());
            request.setAttribute("dataOrdine", dataFormattata);

            request.getRequestDispatcher("/WEB-INF/jsp/conferma_ordine.jsp").forward(request, response);

        } else {
            session.setAttribute("messaggioErrore", "Devi effettuare il login per completare l'acquisto.");
            response.sendRedirect(request.getContextPath() + "/login");
        }
    }
}

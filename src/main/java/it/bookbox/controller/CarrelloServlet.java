package it.bookbox.controller;

import it.bookbox.model.bean.Carrello;
import it.bookbox.model.bean.ItemCarrello;
import it.bookbox.model.bean.Utente;
import it.bookbox.model.bean.Libro;
import it.bookbox.model.dao.CarrelloDAO;
import it.bookbox.model.dao.LibroDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Cookie;

import java.io.IOException;
import java.util.*;

@WebServlet("/carrello")
public class CarrelloServlet extends HttpServlet {

    /**
     * Visualizza il carrello.
     * Per utenti loggati: prende il carrello dal DB (inclusa disponibilità reale).
     * Per guest: prende il carrello dalla sessione.
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        Utente utente = (Utente) session.getAttribute("utente");

        List<ItemCarrello> items = new ArrayList<>();

        if (utente != null) {
            // Utente loggato: carrello dal DB
            CarrelloDAO cdao = new CarrelloDAO();
            // getCarrello ora usa LibroDAO.findById per leggere la disponibilità reale
            items = cdao.getCarrello(utente.getIdUtente());
        } else {
            // Guest: carrello dalla sessione
            Carrello carrello = getOrCreateCarrello(session);
            LibroDAO ldao = new LibroDAO();
            for (Map.Entry<Integer, Integer> entry : carrello.getLibri().entrySet()) {
                Libro libro = ldao.findById(entry.getKey()); // legge libro completo
                if (libro != null) {
                    ItemCarrello item = new ItemCarrello(libro, entry.getValue());
                    item.setPrezzo(libro.getPrezzoApplicato());
                    items.add(item);
                }
            }
        }

        // Passa la lista completa alla JSP
        req.setAttribute("carrello", items);
        req.getRequestDispatcher("/WEB-INF/jsp/carrello.jsp").forward(req, resp);
    }

    /**
     * Gestione azioni sul carrello: add, update, remove.
     * Include la verifica disponibilità reale per utenti registrati e guest.
     */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {

        String action = req.getParameter("action");
        if (action == null) action = "add";

        String idLibroParam = req.getParameter("idLibro");
        String quantitaParam = req.getParameter("quantita");

        int idLibro;
        int quantita = 1;

        // Validazione parametri
        try {
            if (idLibroParam == null || !idLibroParam.matches("\\d+")) {
                throw new NumberFormatException("ID libro non valido");
            }
            idLibro = Integer.parseInt(idLibroParam);

            if (quantitaParam != null && quantitaParam.matches("\\d+")) {
                quantita = Integer.parseInt(quantitaParam);
            }
        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Parametri non validi");
            return;
        }

        HttpSession session = req.getSession();
        Map<Integer, String> erroriQuantita = new HashMap<>();

        // Controllo quantità minima
        if (quantita < 1) {
            erroriQuantita.put(idLibro, "Inserisci una quantità valida (min 1).");
        }

        // Recupera il libro completo dal DB
        LibroDAO libroDAO = new LibroDAO();
        Libro libro = libroDAO.findById(idLibro);

        if (libro == null) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Libro non trovato");
            return;
        }

        // Controllo disponibilità reale
        if (quantita > libro.getDisponibilita()) {
            erroriQuantita.put(idLibro,
                    "La quantità richiesta supera la disponibilità. Disponibili: " + libro.getDisponibilita());
        }

        // Se ci sono errori, li salvo in sessione e reindirizzo
        if (!erroriQuantita.isEmpty()) {
            session.setAttribute("erroriQuantita", erroriQuantita);
            resp.sendRedirect(req.getContextPath() + "/carrello");
            return;
        }

        Utente utente = (Utente) session.getAttribute("utente");
        CarrelloDAO dao = new CarrelloDAO();

        switch (action) {
            case "add":
                if (utente != null) {
                    // Utente registrato: aggiunge al DB
                    dao.aggiungiLibro(utente.getIdUtente(), idLibro, quantita);
                } else {
                    // Guest: aggiunge alla sessione
                    Carrello carrello = getOrCreateCarrello(session);
                    carrello.aggiungiLibro(idLibro, quantita);
                    session.setAttribute("carrello", carrello);
                }
                break;

            case "update":
                if (utente != null) {
                    // Utente registrato: aggiorna quantità nel DB
                    dao.aggiornaQuantita(utente.getIdUtente(), idLibro, quantita);
                } else {
                    // Guest: aggiorna quantità in sessione
                    Carrello carrello = getOrCreateCarrello(session);
                    if (quantita == 0) {
                        carrello.rimuoviLibro(idLibro);
                    } else {
                        carrello.aggiornaQuantita(idLibro, quantita);
                    }
                    session.setAttribute("carrello", carrello);
                }
                break;

            case "remove":
                if (utente != null) {
                    dao.rimuoviLibro(utente.getIdUtente(), idLibro);
                } else {
                    Carrello carrello = getOrCreateCarrello(session);
                    carrello.rimuoviLibro(idLibro);
                    session.setAttribute("carrello", carrello);
                }
                break;

            default:
                resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Azione non valida");
                return;
        }

        // Pulizia eventuali errori lato server
        session.removeAttribute("erroriQuantita");
        resp.sendRedirect(req.getContextPath() + "/carrello");
    }

    /** Recupera il carrello guest dalla sessione o lo crea se assente */
    private Carrello getOrCreateCarrello(HttpSession session) {
        Carrello c = (Carrello) session.getAttribute("carrello");
        if (c == null) {
            c = new Carrello();
            session.setAttribute("carrello", c);
        }
        return c;
    }

    /** Recupera cartId dal cookie o lo crea se non presente */
    private String getOrCreateCartId(HttpServletRequest req, HttpServletResponse resp) {
        Cookie[] cookies = req.getCookies();
        if (cookies != null) {
            for (Cookie c : cookies) {
                if ("cartId".equals(c.getName())) {
                    return c.getValue();
                }
            }
        }
        String cartId = UUID.randomUUID().toString();
        Cookie c = new Cookie("cartId", cartId);
        c.setHttpOnly(true);
        c.setSecure(true);
        c.setPath("/");
        c.setMaxAge(7 * 24 * 60 * 60); // 7 giorni
        resp.addCookie(c);
        return cartId;
    }
}

package it.bookbox.controller;

import it.bookbox.model.bean.Utente;
import it.bookbox.model.dao.UtenteDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * Servlet per la gestione del profilo utente:
 * - GET: mostra la pagina profilo con i dati attuali dell'utente
 * - POST: aggiorna i dati del profilo utente
 */
@WebServlet("/profilo")
public class ProfiloServlet extends HttpServlet {
    private final UtenteDAO utenteDAO = new UtenteDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        Utente utente = (session != null) ? (Utente) session.getAttribute("utente") : null;

        if (utente == null) {
            response.sendRedirect(request.getContextPath() + "/login?errore=deviaccedere");
            return;
        }

        Utente u = utenteDAO.findById(utente.getIdUtente());
        request.setAttribute("utente", u);
        request.getRequestDispatcher("WEB-INF/jsp/profilo.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        Utente utente = (session != null) ? (Utente) session.getAttribute("utente") : null;

        if (utente == null) {
            response.sendRedirect(request.getContextPath() + "/login?errore=deviaccedere");
            return;
        }

        String nome = request.getParameter("nome");
        String cognome = request.getParameter("cognome");
        String email = request.getParameter("email");
        String telefono = request.getParameter("numero_telefono");

        // Validazione lato server
        if (nome == null || nome.trim().isEmpty() ||
                cognome == null || cognome.trim().isEmpty() ||
                email == null || email.trim().isEmpty() ||
                telefono == null || telefono.trim().isEmpty()) {

            request.setAttribute("errore", "Tutti i campi sono obbligatori.");
            request.setAttribute("utente", utente);
            request.getRequestDispatcher("WEB-INF/jsp/profilo.jsp").forward(request, response);
            return;
        }

        if (!email.matches("^[^\\s@]+@[^\s@]+\\.[^\\s@]+$")) {
            request.setAttribute("errore", "Inserisci un'email valida.");
            request.setAttribute("utente", utente);
            request.getRequestDispatcher("WEB-INF/jsp/profilo.jsp").forward(request, response);
            return;
        }

        if (!telefono.matches("^[0-9]{9,12}$")) {
            request.setAttribute("errore", "Il numero di telefono deve avere tra 9 e 12 cifre.");
            request.setAttribute("utente", utente);
            request.getRequestDispatcher("WEB-INF/jsp/profilo.jsp").forward(request, response);
            return;
        }

        // Aggiorno dati
        utente.setNome(nome);
        utente.setCognome(cognome);
        utente.setEmail(email);
        utente.setNumero_telefono(telefono);

        boolean ok = utenteDAO.update(utente);
        if (ok) {
            session.setAttribute("utente", utente);
            request.setAttribute("messaggio", "Profilo aggiornato con successo");
        } else {
            request.setAttribute("errore", "Errore nell'aggiornamento del profilo");
        }

        request.setAttribute("utente", utente);
        request.getRequestDispatcher("WEB-INF/jsp/profilo.jsp").forward(request, response);
    }
}

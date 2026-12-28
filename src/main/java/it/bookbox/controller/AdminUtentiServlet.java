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
import java.util.List;

/**
 * Servlet per la gestione degli utenti lato admin.
 * Permette di visualizzare, modificare ed eliminare utenti.
 * Ora con validazioni lato server sui parametri.
 */
@WebServlet("/admin/utenti")
public class AdminUtentiServlet extends HttpServlet {

    private final UtenteDAO utenteDAO = new UtenteDAO();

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

        // Gestione delle azioni (list, edit, delete)
        String action = request.getParameter("action");

        if ("edit".equalsIgnoreCase(action)) {
            String idStr = request.getParameter("id");
            if (idStr == null || !idStr.matches("\\d+")) {
                request.getSession().setAttribute("messaggioErrore", "ID utente non valido.");
                response.sendRedirect(request.getContextPath() + "/admin/utenti");
                return;
            }

            int id = Integer.parseInt(idStr);
            Utente u = utenteDAO.findById(id);
            if (u == null) {
                request.getSession().setAttribute("messaggioErrore", "Utente inesistente.");
                response.sendRedirect(request.getContextPath() + "/admin/utenti");
                return;
            }

            request.setAttribute("utente", u);
            request.getRequestDispatcher("/WEB-INF/jsp/admin/modifica_utente.jsp").forward(request, response);
            return;
        }

        if ("delete".equalsIgnoreCase(action)) {
            String idStr = request.getParameter("id");
            if (idStr == null || !idStr.matches("\\d+")) {
                request.getSession().setAttribute("messaggioErrore", "ID utente non valido.");
                response.sendRedirect(request.getContextPath() + "/admin/utenti");
                return;
            }

            int id = Integer.parseInt(idStr);
            boolean eliminato = utenteDAO.delete(id);

            if (eliminato) {
                request.getSession().setAttribute("messaggioSuccesso", "Utente eliminato correttamente.");
            } else {
                request.getSession().setAttribute("messaggioErrore", "Impossibile eliminare l'utente: ha ordini associati.");
            }

            response.sendRedirect(request.getContextPath() + "/admin/utenti");
            return;
        }

        // Default -> elenco utenti
        List<Utente> utenti = utenteDAO.findAll();
        request.setAttribute("utenti", utenti);
        request.getRequestDispatcher("/WEB-INF/jsp/admin/utenti.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("update".equalsIgnoreCase(action)) {
            String idStr = request.getParameter("id");
            String username = request.getParameter("username");
            String nome = request.getParameter("nome");
            String cognome = request.getParameter("cognome");
            String email = request.getParameter("email");
            String telefono = request.getParameter("numero_telefono");
            String ruolo = request.getParameter("ruolo");

            // Validazioni lato server
            if (idStr == null || !idStr.matches("\\d+")) {
                request.getSession().setAttribute("messaggioErrore", "ID utente non valido.");
                response.sendRedirect(request.getContextPath() + "/admin/utenti");
                return;
            }
            int id = Integer.parseInt(idStr);

            if (username == null || username.trim().isEmpty()) {
                request.getSession().setAttribute("messaggioErrore", "Username obbligatorio.");
                response.sendRedirect(request.getContextPath() + "/admin/utenti");
                return;
            }
            if (nome == null || nome.trim().isEmpty()) {
                request.getSession().setAttribute("messaggioErrore", "Nome obbligatorio.");
                response.sendRedirect(request.getContextPath() + "/admin/utenti");
                return;
            }
            if (cognome == null || cognome.trim().isEmpty()) {
                request.getSession().setAttribute("messaggioErrore", "Cognome obbligatorio.");
                response.sendRedirect(request.getContextPath() + "/admin/utenti");
                return;
            }
            if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
                request.getSession().setAttribute("messaggioErrore", "Email non valida.");
                response.sendRedirect(request.getContextPath() + "/admin/utenti");
                return;
            }
            if (telefono != null && !telefono.isEmpty() && !telefono.matches("^[0-9+\\- ]{5,20}$")) {
                request.getSession().setAttribute("messaggioErrore", "Numero di telefono non valido.");
                response.sendRedirect(request.getContextPath() + "/admin/utenti");
                return;
            }

            // Normalizza ruolo
            if (ruolo == null) {
                ruolo = "registrato";
            } else {
                ruolo = ruolo.toLowerCase();
                if (!ruolo.equals("admin") && !ruolo.equals("registrato")) {
                    ruolo = "registrato";
                }
            }

            Utente u = new Utente();
            u.setIdUtente(id);
            u.setUsername(username.trim());
            u.setNome(nome.trim());
            u.setCognome(cognome.trim());
            u.setEmail(email.trim());
            u.setNumero_telefono(telefono != null ? telefono.trim() : null);
            u.setRuolo(ruolo);

            utenteDAO.update(u);
            request.getSession().setAttribute("messaggioSuccesso", "Utente aggiornato correttamente.");
        }

        response.sendRedirect(request.getContextPath() + "/admin/utenti");
    }
}

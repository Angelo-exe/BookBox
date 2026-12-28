package it.bookbox.controller;

import it.bookbox.model.bean.Carrello;
import it.bookbox.model.bean.Utente;
import it.bookbox.model.dao.CarrelloDAO;
import it.bookbox.model.dao.UtenteDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        System.out.println("[LoginServlet - doGet] Entrato in /login");
        request.getRequestDispatcher("/WEB-INF/jsp/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        System.out.println("[LoginServlet - doPost] Entrato in /login");

        // 1. Recupero parametri dal form
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        System.out.println("[LoginServlet - doPost] Parametri ricevuti: email=" + email + ", password=(nascosta)");


        // Controllo campi vuoti e formato
        if (email == null || email.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            req.setAttribute("errore", "Email e password sono obbligatorie");
            req.getRequestDispatcher("/WEB-INF/jsp/login.jsp").forward(req, resp);
            return;
        }

        // Controllo formato email
        if (!email.matches("^[^\\s@]+@[^\s@]+\\.[^\\s@]+$")) {
            req.setAttribute("errore", "Inserisci un'email valida.");
            req.getRequestDispatcher("/WEB-INF/jsp/login.jsp").forward(req, resp);
            return;
        }

        // Controllo lunghezza password
        if (password.length() < 6) {
            req.setAttribute("errore", "La password deve contenere almeno 6 caratteri.");
            req.getRequestDispatcher("/WEB-INF/jsp/login.jsp").forward(req, resp);
            return;
        }

        // 2. Verifica credenziali tramite DAO
        UtenteDAO dao = new UtenteDAO();
        Utente u = dao.checkLogin(email, toHash(password));

        if (u != null) {
            System.out.println("[LoginServlet - doPost] Login riuscito per utente id=" + u.getIdUtente());


            // 3. Login riuscito -> salvo in sessione
            HttpSession session = req.getSession();
            session.setAttribute("utente", u);

            // Merge carrello guest → DB
            Carrello guestCarrello = (Carrello) session.getAttribute("carrello");
            if (guestCarrello != null) {
                System.out.println("[LoginServlet - doPost] Carrello guest trovato, inizio merge con DB");
                CarrelloDAO cdao = new CarrelloDAO();
                for (Map.Entry<Integer, Integer> entry : guestCarrello.getLibri().entrySet()) {
                    System.out.println("[LoginServlet - doPost] Aggiungo al DB: idLibro="
                            + entry.getKey() + ", quantita=" + entry.getValue());
                    cdao.aggiungiLibro(u.getIdUtente(), entry.getKey(), entry.getValue());
                }
                session.removeAttribute("carrello");
                System.out.println("[LoginServlet - doPost] Merge completato, carrello guest rimosso dalla sessione");
            } else {
                System.out.println("[LoginServlet - doPost] Nessun carrello guest trovato in sessione");
            }

            // Reindirizzo alla home
            resp.sendRedirect(req.getContextPath() + "/homepage");

        } else {
            System.out.println("[LoginServlet - doPost] Credenziali errate per email=" + email);
            req.setAttribute("errore", "Credenziali non valide");
            req.getRequestDispatcher("/WEB-INF/jsp/login.jsp").forward(req, resp);
        }
    }

    // metodo di conversione della password tramite SHA-512
    private String toHash(String password) {
        StringBuilder hashString = new StringBuilder();
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-512");
            byte[] hash = md.digest(password.getBytes(StandardCharsets.UTF_8));
            for (byte b : hash) {
                hashString.append(String.format("%02x", b));
            }
        } catch (NoSuchAlgorithmException e) {
            System.out.println("[LoginServlet - toHash] Errore algoritmo: " + e.getMessage());
        }
        return hashString.toString();
    }
}

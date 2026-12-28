package it.bookbox.controller;

import it.bookbox.model.bean.Utente;
import it.bookbox.model.dao.UtenteDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

@WebServlet("/registrazione")
public class RegistrazioneServlet extends HttpServlet {

    private final UtenteDAO utenteDAO = new UtenteDAO();

    // Gestione della richiesta GET per mostrare la pagina di registrazione
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/jsp/registrazione.jsp").forward(request, response);
    }

    // Gestione della richiesta POST per la registrazione
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String nome = request.getParameter("nome");
        String cognome = request.getParameter("cognome");
        String email = request.getParameter("email");
        String numero_telefono = request.getParameter("numero_telefono");
        String password = request.getParameter("password");

        // Controllo che tutti i campi obbligatori siano compilati
        if (username == null || nome == null || cognome == null || email == null || password == null
                || username.trim().isEmpty() || nome.trim().isEmpty() || cognome.trim().isEmpty()
                || email.trim().isEmpty() || password.trim().isEmpty()) {
            request.setAttribute("errore", "Tutti i campi obbligatori devono essere compilati!");
            request.getRequestDispatcher("/WEB-INF/jsp/registrazione.jsp").forward(request, response);
            return;
        }

        // Controllo formato email
        if (!email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            request.setAttribute("errore", "Inserisci un'email valida.");
            request.getRequestDispatcher("/WEB-INF/jsp/registrazione.jsp").forward(request, response);
            return;
        }

        // Controllo telefono (opzionale ma se presente deve avere 9-12 cifre)
        if (numero_telefono != null && !numero_telefono.trim().isEmpty() &&
                !numero_telefono.matches("^[0-9]{9,12}$")) {
            request.setAttribute("errore", "Il numero di telefono deve avere tra 9 e 12 cifre.");
            request.getRequestDispatcher("/WEB-INF/jsp/registrazione.jsp").forward(request, response);
            return;
        }

        // Controllo lunghezza minima password
        if (password.length() < 6) {
            request.setAttribute("errore", "La password deve contenere almeno 6 caratteri.");
            request.getRequestDispatcher("/WEB-INF/jsp/registrazione.jsp").forward(request, response);
            return;
        }

        // Controllo conferma password
        String confermaPassword = request.getParameter("confermaPassword");
        if (confermaPassword == null || !confermaPassword.equals(password)) {
            request.setAttribute("errore", "Le password non coincidono.");
            request.getRequestDispatcher("/WEB-INF/jsp/registrazione.jsp").forward(request, response);
            return;
        }


        // Creo un nuovo oggetto Utente e setto i valori
        Utente utenteNuovo = new Utente();
        utenteNuovo.setUsername(username);
        utenteNuovo.setNome(nome);
        utenteNuovo.setCognome(cognome);
        utenteNuovo.setEmail(email);
        utenteNuovo.setNumero_telefono(numero_telefono);
        utenteNuovo.setPasswordHash(toHash(password)); // fatto tramite l'algoritmo SHA-512
        utenteNuovo.setRuolo("registrato");

        // Inserimento nuovo utente nel database, ricevo il numero di righe inserite
        int result = utenteDAO.insert(utenteNuovo);

        if (result > 0) {
            // Registrazione avvenuta con successo, reindirizzo al login con messaggio OK
            response.sendRedirect(request.getContextPath() + "/login?registrazione=ok");
        } else {
            // Registrazione fallita (es. email o username già utilizzati)
            request.setAttribute("errore", "Registrazione fallita! Email o username potrebbero essere già utilizzati.");
            request.getRequestDispatcher("/WEB-INF/jsp/registrazione.jsp").forward(request, response);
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
            System.out.println(e);
        }
        return hashString.toString();
    }
}

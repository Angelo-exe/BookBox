package it.bookbox.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Paths;

@WebServlet("/contatti")
public class ContattiServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        //Mostro la pagina JSP con il form di contatto
        request.getRequestDispatcher("/WEB-INF/jsp/contatti.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        //Recupero i dati inviati dall'utente
        String nome = request.getParameter("nome");
        String email = request.getParameter("email");
        String messaggio = request.getParameter("messaggio");

        // VALIDAZIONE CAMPi
        if (nome == null || nome.trim().isEmpty() ||
                email == null || email.trim().isEmpty() ||
                messaggio == null || messaggio.trim().isEmpty()) {
            request.setAttribute("messaggioErrore", "Tutti i campi sono obbligatori.");
            request.getRequestDispatcher("/WEB-INF/jsp/contatti.jsp").forward(request, response);
            return;
        }

        if (!email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            request.setAttribute("messaggioErrore", "Inserisci un indirizzo email valido.");
            request.getRequestDispatcher("/WEB-INF/jsp/contatti.jsp").forward(request, response);
            return;
        }

        // SALVATAGGIO DEL MESSAGGIO IN FILE
        // Recupero il path reale del file nella cartella WEB-INF
        String filePath = request.getServletContext().getRealPath("/WEB-INF/messaggi_contatti.txt");

        // Scrivo il messaggio in modalità append
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, true))) {
            writer.write("[" + java.time.LocalDateTime.now() + "] "); // timestamp
            writer.write("Nome: " + nome + ", Email: " + email + ", Messaggio: " + messaggio);
            writer.newLine(); // salto di riga tra messaggi
        } catch (IOException e) {
            e.printStackTrace();
            // Se c'è un errore di scrittura, mostro messaggio lato utente
            request.setAttribute("messaggioErrore", "Errore nel salvataggio del messaggio. Riprova più tardi.");
            request.getRequestDispatcher("/WEB-INF/jsp/contatti.jsp").forward(request, response);
            return;
        }

        // CONFERMA LATO UTENTE
        request.setAttribute("messaggioConferma", "Grazie per averci contattato, " + nome + "! Ti risponderemo presto.");
        request.getRequestDispatcher("/WEB-INF/jsp/contatti.jsp").forward(request, response);
    }
}

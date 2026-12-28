package it.bookbox.controller;

import it.bookbox.model.bean.Libro;
import it.bookbox.model.bean.Utente;
import it.bookbox.model.bean.Genere;
import it.bookbox.model.bean.LibroGenere;
import it.bookbox.model.dao.LibroDAO;
import it.bookbox.model.dao.GenereDAO;
import it.bookbox.model.dao.LibroGenereDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@WebServlet("/admin/libri")
@MultipartConfig
public class AdminLibroServlet extends HttpServlet {

    private final LibroDAO libroDAO = new LibroDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        Utente utente = (session != null) ? (Utente) session.getAttribute("utente") : null;

        if (utente == null || !"admin".equalsIgnoreCase(utente.getRuolo())) {
            response.sendRedirect(request.getContextPath() + "/homepage");
            return;
        }

        String action = request.getParameter("action");

        if (action == null || action.equals("list")) {
            List<Libro> libri = libroDAO.findAll();
            request.setAttribute("libri", libri);
            request.getRequestDispatcher("/WEB-INF/jsp/admin/libri.jsp").forward(request, response);

        } else if (action.equals("edit")) {
            String idStr = request.getParameter("id");
            if (idStr == null || !idStr.matches("\\d+")) {
                session.setAttribute("libroErrore", "ID libro non valido.");
                response.sendRedirect(request.getContextPath() + "/admin/libri");
                return;
            }
            int id = Integer.parseInt(idStr);
            Libro libro = libroDAO.findById(id);
            if (libro == null) {
                session.setAttribute("libroErrore", "Libro inesistente.");
                response.sendRedirect(request.getContextPath() + "/admin/libri");
                return;
            }
            request.setAttribute("libro", libro);

            //Recupero tutti i generi e quelli associati al libro
            GenereDAO genereDAO = new GenereDAO();
            request.setAttribute("generi", genereDAO.doRetrieveAll());

            List<Integer> libroGeneriIds = new LibroGenereDAO()
                    .doRetrieveGeneriByLibroId(libro.getIdLibro())
                    .stream()
                    .map(Genere::getIdGenere)
                    .collect(Collectors.toList());
            request.setAttribute("libroGeneri", libroGeneriIds);

            // Calcolo sconto percentuale
            if (libro.getPrezzoScontato() != null && libro.getPrezzo() != null && libro.getPrezzo().compareTo(BigDecimal.ZERO) > 0) {
                BigDecimal differenza = libro.getPrezzo().subtract(libro.getPrezzoScontato());
                BigDecimal scontoPercent = differenza
                        .divide(libro.getPrezzo(), 2, BigDecimal.ROUND_HALF_UP)
                        .multiply(new BigDecimal("100"));
                request.setAttribute("scontoPercent", scontoPercent);
            } else {
                request.setAttribute("scontoPercent", null);
            }

            request.getRequestDispatcher("/WEB-INF/jsp/admin/modifica_libro.jsp").forward(request, response);

        } else if (action.equals("new")) {
            GenereDAO genereDAO = new GenereDAO();
            request.setAttribute("generi", genereDAO.doRetrieveAll());
            request.setAttribute("libroGeneri", List.of());
            request.setAttribute("scontoPercent", null);
            request.getRequestDispatcher("/WEB-INF/jsp/admin/modifica_libro.jsp").forward(request, response);

        } else if (action.equals("delete")) {
            String idStr = request.getParameter("id");
            if (idStr == null || !idStr.matches("\\d+")) {
                session.setAttribute("libroErrore", "ID libro non valido.");
                response.sendRedirect(request.getContextPath() + "/admin/libri");
                return;
            }
            int id = Integer.parseInt(idStr);
            Libro libro = libroDAO.findById(id);
            if (libro == null) {
                session.setAttribute("libroErrore", "Libro inesistente.");
                response.sendRedirect(request.getContextPath() + "/admin/libri");
                return;
            }
            request.setAttribute("libro", libro);
            request.getRequestDispatcher("/WEB-INF/jsp/admin/conferma_elimina_libro.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        Utente utente = (session != null) ? (Utente) session.getAttribute("utente") : null;

        if (utente == null || !"admin".equalsIgnoreCase(utente.getRuolo())) {
            response.sendRedirect(request.getContextPath() + "/homepage");
            return;
        }

        String action = request.getParameter("action");

        if ("update".equals(action)) {
            aggiornaLibro(request, response, session);
        } else if ("create".equals(action)) {
            creaLibro(request, response, session);
        } else if ("confirmDelete".equals(action)) {
            eliminaLibro(request, response, session);
        } else {
            response.sendRedirect(request.getContextPath() + "/admin/libri");
        }
    }


    // Aggiornamento Libro
    private void aggiornaLibro(HttpServletRequest request, HttpServletResponse response, HttpSession session)
            throws IOException, ServletException {

        String idStr = request.getParameter("id");
        if (idStr == null || !idStr.matches("\\d+")) {
            session.setAttribute("messaggioErrore", "ID libro non valido.");
            response.sendRedirect(request.getContextPath() + "/admin/libri");
            return;
        }

        int id = Integer.parseInt(idStr);
        Libro libro = libroDAO.findById(id);
        if (libro == null) {
            session.setAttribute("messaggioErrore", "Libro inesistente.");
            response.sendRedirect(request.getContextPath() + "/admin/libri");
            return;
        }

        String titolo = request.getParameter("titolo");
        String autore = request.getParameter("autore");
        String descrizione = request.getParameter("descrizione");
        String prezzoStr = request.getParameter("prezzo");
        String scontoStr = request.getParameter("sconto");
        String isbn = request.getParameter("isbn");
        String disponibilitaStr = request.getParameter("disponibilita");

        if (titolo == null || titolo.trim().isEmpty()) {
            session.setAttribute("messaggioErrore", "Titolo obbligatorio.");
            response.sendRedirect(request.getContextPath() + "/admin/libri");
            return;
        }
        if (autore == null || autore.trim().isEmpty()) {
            session.setAttribute("messaggioErrore", "Autore obbligatorio.");
            response.sendRedirect(request.getContextPath() + "/admin/libri");
            return;
        }

        BigDecimal prezzo;
        try {
            prezzo = new BigDecimal(prezzoStr);
            if (prezzo.compareTo(BigDecimal.ZERO) < 0) throw new NumberFormatException();
        } catch (Exception e) {
            session.setAttribute("messaggioErrore", "Prezzo non valido.");
            response.sendRedirect(request.getContextPath() + "/admin/libri");
            return;
        }

        BigDecimal prezzoScontato = null;
        if (scontoStr != null && !scontoStr.isBlank()) {
            try {
                double perc = Double.parseDouble(scontoStr);
                if (perc < 0 || perc > 100) throw new NumberFormatException();
                prezzoScontato = prezzo.subtract(prezzo.multiply(BigDecimal.valueOf(perc / 100)));
            } catch (Exception e) {
                session.setAttribute("messaggioErrore", "Valore sconto non valido.");
                response.sendRedirect(request.getContextPath() + "/admin/libri");
                return;
            }
        }

        int disponibilita;
        try {
            disponibilita = Integer.parseInt(disponibilitaStr);
            if (disponibilita < 0) throw new NumberFormatException();
        } catch (Exception e) {
            session.setAttribute("messaggioErrore", "Disponibilità non valida.");
            response.sendRedirect(request.getContextPath() + "/admin/libri");
            return;
        }

        // UPLOAD immagine
        Part filePart = request.getPart("immagine");
        if (filePart != null && filePart.getSize() > 0) {
            String contentType = filePart.getContentType();
            if (!contentType.startsWith("image/")) {
                session.setAttribute("messaggioErrore", "Formato immagine non valido.");
                response.sendRedirect(request.getContextPath() + "/admin/libri");
                return;
            }

            String uploadPath = "C:\\Users\\angel\\IdeaProjects\\BookBoxProject\\images\\covers";
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) uploadDir.mkdirs();

            String fileName = System.currentTimeMillis() + "_" + filePart.getSubmittedFileName();
            filePart.write(uploadPath + File.separator + fileName);

            libro.setImmagine("images/covers/" + fileName);
        }

        //Aggiorno i campi libro
        libro.setTitolo(titolo.trim());
        libro.setAutore(autore.trim());
        libro.setDescrizione(descrizione);
        libro.setPrezzo(prezzo);
        libro.setPrezzoScontato(prezzoScontato);
        libro.setIsbn((isbn != null && !isbn.isBlank()) ? isbn.trim() : libro.getIsbn());
        libro.setDisponibilita(disponibilita);


        // Data di uscita
        String dataUscitaParam = request.getParameter("dataUscita");
        if (dataUscitaParam != null && !dataUscitaParam.isBlank()) {
            try {
                libro.setDataUscita(Date.valueOf(dataUscitaParam));
            } catch (IllegalArgumentException e) {
                session.setAttribute("messaggioErrore", "Data di uscita non valida.");
                response.sendRedirect(request.getContextPath() + "/admin/libri");
                return;
            }
        }


        // Consigliato dallo staff
        String consigliatoStaffParam = request.getParameter("consigliatoStaff");
        libro.setConsigliatoStaff(consigliatoStaffParam != null);

        libroDAO.update(libro);


        // Aggiornamento Genere
        String[] generiSelezionati = request.getParameterValues("generi");
        LibroGenereDAO libroGenereDAO = new LibroGenereDAO();
        libroGenereDAO.doDeleteByLibro(libro.getIdLibro());
        if (generiSelezionati != null) {
            for (String idGen : generiSelezionati) {
                try {
                    int idGenere = Integer.parseInt(idGen);
                    libroGenereDAO.doSave(new LibroGenere(libro.getIdLibro(), idGenere));
                } catch (NumberFormatException ignored) {
                }
            }
        }

        session.setAttribute("libroSuccesso", "Libro aggiornato correttamente.");
        response.sendRedirect(request.getContextPath() + "/admin/libri");
    }


    // Creazione Libro
    private void creaLibro(HttpServletRequest request, HttpServletResponse response, HttpSession session)
            throws IOException, ServletException {

        Libro libro = new Libro();

        // Recupero parametri dal form
        String titolo = request.getParameter("titolo");
        String autore = request.getParameter("autore");
        String descrizione = request.getParameter("descrizione");
        String prezzoStr = request.getParameter("prezzo");
        String scontoStr = request.getParameter("sconto");
        String isbn = request.getParameter("isbn");
        String disponibilitaStr = request.getParameter("disponibilita");
        String dataUscitaParam = request.getParameter("dataUscita");

        // Validazione titoli e autore
        if (titolo == null || titolo.trim().isEmpty()) {
            session.setAttribute("messaggioErrore", "Titolo obbligatorio.");
            response.sendRedirect(request.getContextPath() + "/admin/libri");
            return;
        }
        if (autore == null || autore.trim().isEmpty()) {
            session.setAttribute("messaggioErrore", "Autore obbligatorio.");
            response.sendRedirect(request.getContextPath() + "/admin/libri");
            return;
        }


        // Validazione prezzo
        BigDecimal prezzo;
        try {
            prezzo = new BigDecimal(prezzoStr);
            if (prezzo.compareTo(BigDecimal.ZERO) < 0) throw new NumberFormatException();
        } catch (Exception e) {
            session.setAttribute("messaggioErrore", "Prezzo non valido.");
            response.sendRedirect(request.getContextPath() + "/admin/libri");
            return;
        }

        // Calcolo prezzo scontato
        BigDecimal prezzoScontato = null;
        if (scontoStr != null && !scontoStr.isBlank()) {
            try {
                double perc = Double.parseDouble(scontoStr);
                if (perc < 0 || perc > 100) throw new NumberFormatException();
                prezzoScontato = prezzo.subtract(prezzo.multiply(BigDecimal.valueOf(perc / 100)));
            } catch (Exception e) {
                session.setAttribute("messaggioErrore", "Valore sconto non valido.");
                response.sendRedirect(request.getContextPath() + "/admin/libri");
                return;
            }
        }

        // Validazione disponibilità
        int disponibilita = 0;
        if (disponibilitaStr != null && !disponibilitaStr.isBlank()) {
            try {
                disponibilita = Integer.parseInt(disponibilitaStr);
                if (disponibilita < 0) throw new NumberFormatException();
            } catch (Exception e) {
                session.setAttribute("messaggioErrore", "Disponibilità non valida.");
                response.sendRedirect(request.getContextPath() + "/admin/libri");
                return;
            }
        }

        // Imposto campi libro
        libro.setTitolo(titolo.trim());
        libro.setAutore(autore.trim());
        libro.setDescrizione(descrizione);
        libro.setPrezzo(prezzo);
        libro.setPrezzoScontato(prezzoScontato);

        if (isbn == null || isbn.isBlank()) {
            isbn = "ISBN-" + System.currentTimeMillis();
        }
        libro.setIsbn(isbn.trim());


        // Upload immagine
        Part filePart = request.getPart("immagine");
        if (filePart != null && filePart.getSize() > 0) {
            String contentType = filePart.getContentType();
            if (!contentType.startsWith("image/")) {
                session.setAttribute("messaggioErrore", "Formato immagine non valido.");
                response.sendRedirect(request.getContextPath() + "/admin/libri");
                return;
            }

            String uploadPath = "C:\\Users\\angel\\IdeaProjects\\BookBoxProject\\images\\covers";
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) uploadDir.mkdirs();

            String fileName = System.currentTimeMillis() + "_" + filePart.getSubmittedFileName();
            filePart.write(uploadPath + File.separator + fileName);

            libro.setImmagine("images/covers/" + fileName);
        }

        libro.setDisponibilita(disponibilita);
        libro.setCopieVendute(0);

        // Data di uscita
        if (dataUscitaParam != null && !dataUscitaParam.isBlank()) {
            try {
                libro.setDataUscita(Date.valueOf(dataUscitaParam));
            } catch (IllegalArgumentException e) {
                libro.setDataUscita(Date.valueOf(LocalDate.now()));
            }
        } else {
            libro.setDataUscita(Date.valueOf(LocalDate.now()));
        }

        libro.setAttivo(true);

        // Consigliato dallo staff
        String consigliatoStaffParam = request.getParameter("consigliatoStaff");
        libro.setConsigliatoStaff(consigliatoStaffParam != null);

        // Inserimento libro e recupero ID generato
        int idLibroInserito = libroDAO.insertAndReturnId(libro);
        libro.setIdLibro(idLibroInserito);

        // Salvo associazioni libro-genere
        String[] generiSelezionati = request.getParameterValues("generi");
        if (generiSelezionati != null) {
            LibroGenereDAO libroGenereDAO = new LibroGenereDAO();
            for (String idGen : generiSelezionati) {
                try {
                    int idGenere = Integer.parseInt(idGen);
                    libroGenereDAO.doSave(new LibroGenere(libro.getIdLibro(), idGenere));
                } catch (NumberFormatException ignored) {
                }
            }
        }

        // Messaggio di successo e redirect
        session.setAttribute("libroSuccesso", "Libro creato correttamente.");
        response.sendRedirect(request.getContextPath() + "/admin/libri");
    }


    // Eliminazione Libro
    private void eliminaLibro(HttpServletRequest request, HttpServletResponse response, HttpSession session)
            throws IOException {
        String idStr = request.getParameter("id");
        if (idStr == null || !idStr.matches("\\d+")) {
            session.setAttribute("libroErrore", "ID libro non valido.");
            response.sendRedirect(request.getContextPath() + "/admin/libri");
            return;
        }
        int id = Integer.parseInt(idStr);

        // Recupero il libro dal DB
        Libro libro = libroDAO.findById(id);
        if (libro == null) {
            session.setAttribute("libroErrore", "Libro inesistente.");
            response.sendRedirect(request.getContextPath() + "/admin/libri");
            return;
        }

        // Se il libro ha copie vendute > 0 faccio eliminazione logica e azzero disponibilità
        boolean eliminato;
        if (libro.getCopieVendute() > 0) {
            libro.setAttivo(false);             // disattivo
            libro.setDisponibilita(0);          // azzero le copie disponibili
            eliminato = libroDAO.update(libro); // aggiorno
            session.setAttribute("libroSuccessoElimina", "Libro disattivato e disponibilità azzerata.");
        } else {
            eliminato = libroDAO.delete(id); // elimina fisicamente
            session.setAttribute("libroSuccessoElimina", "Libro eliminato correttamente.");
        }

        if (!eliminato) {
            session.setAttribute("libroErrore", "Errore durante l'eliminazione del libro.");
        }

        response.sendRedirect(request.getContextPath() + "/admin/libri");
    }
}

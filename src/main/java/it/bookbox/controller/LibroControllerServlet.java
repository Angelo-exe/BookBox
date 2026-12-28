package it.bookbox.controller;

import it.bookbox.model.bean.Libro;
import it.bookbox.model.bean.Genere;
import it.bookbox.model.bean.LibroGenere;
import it.bookbox.model.dao.LibroDAO;
import it.bookbox.model.dao.LibroGenereDAO;
import it.bookbox.model.dao.GenereDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.google.gson.Gson;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@WebServlet("/libri")
public class LibroControllerServlet extends HttpServlet {

    private final LibroDAO libroDAO = new LibroDAO();
    private final LibroGenereDAO lgDAO = new LibroGenereDAO();
    private final GenereDAO genereDAO = new GenereDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // DAO per accedere ai dati dei libri
        List<Libro> libri;

        // Parametri della richiesta (dettaglio o ricerca)
        String idParam = request.getParameter("id");       // ID libro per il dettaglio
        String titoloParam = request.getParameter("titolo"); // Ricerca per titolo

        // Parametri filtri
        String ordinaParam = request.getParameter("ordina");        // Ordinamento (default, a-z, z-a)
        String[] prezzoParams = request.getParameterValues("prezzo"); // Filtri prezzo multipli
        String[] genereParams = request.getParameterValues("genere"); // Filtri genere multipli

        // CASO DETTAGLIO LIBRO
        if (idParam != null) {
            try {
                int id = Integer.parseInt(idParam); // Converte ID a intero
                Libro libro = libroDAO.findById(id);     // Recupera libro tramite DAO

                if (libro == null) {
                    response.sendRedirect(request.getContextPath() + "/libri");
                    return;
                }

                libro.setAttivo(libro.getDisponibilita() > 0);


                calcolaPercentualeSconto(libro);

                // Recupera generi associati
                List<Genere> generiLibro = lgDAO.doRetrieveGeneriByLibroId(libro.getIdLibro());
                request.setAttribute("generiLibro", generiLibro);

                request.setAttribute("libro", libro);
                request.getRequestDispatcher("/WEB-INF/jsp/libro-singolo.jsp").forward(request, response);
                return;

            } catch (NumberFormatException e) {
                response.sendRedirect(request.getContextPath() + "/libri");
                return;
            }
        }

        // RECUPERO LIBRI PER CATALOGO
        if (titoloParam != null && !titoloParam.trim().isEmpty()) {
            libri = libroDAO.searchByTitolo(titoloParam);
        } else {
            libri = libroDAO.findAll();
        }

        // PREPARAZIONE FILTRI
        List<String> selectedPrezzi = prezzoParams != null ? Arrays.asList(prezzoParams) : List.of("any");
        List<String> selectedGeneri = genereParams != null ? Arrays.asList(genereParams) : List.of("Tutti");

        // FILTRAGGIO E ORDINAMENTO
        libri = libri.stream()
                .filter(libro -> filtraPrezzo(libro, selectedPrezzi))
                .filter(libro -> filtraGenere(libro, selectedGeneri, libroDAO))
                .sorted((l1, l2) -> ordinaLibri(l1, l2, ordinaParam))
                .collect(Collectors.toList());

        libri.forEach(this::calcolaPercentualeSconto);

        // GESTIONE RICHIESTA AJAX
        String ajaxParam = request.getParameter("ajax");
        if ("true".equalsIgnoreCase(ajaxParam)) {
            response.setContentType("application/json");
            response.setCharacterEncoding("UTF-8");
            String json = new Gson().toJson(libri);
            response.getWriter().write(json);
            return;
        }

        // PASSAGGIO FILTRI E LIBRI ALLA JSP
        request.setAttribute("selectedOrdina", ordinaParam);
        request.setAttribute("selectedPrezzi", prezzoParams);
        request.setAttribute("selectedGeneri", genereParams);
        request.setAttribute("libri", libri);
        request.getRequestDispatcher("/WEB-INF/jsp/libri.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Recupero dati dal form (esempio admin)
        String idLibroStr = request.getParameter("id_libro");
        String titolo = request.getParameter("titolo");
        String autore = request.getParameter("autore");
        String descrizione = request.getParameter("descrizione");
        BigDecimal prezzo = new BigDecimal(request.getParameter("prezzo"));
        String isbn = request.getParameter("isbn");
        String immagine = request.getParameter("immagine");
        int disponibilita = Integer.parseInt(request.getParameter("disponibilita"));
        boolean consigliatoStaff = "on".equalsIgnoreCase(request.getParameter("consigliatoStaff"));
        BigDecimal prezzoScontato = request.getParameter("prezzoScontato") != null && !request.getParameter("prezzoScontato").isEmpty()
                ? new BigDecimal(request.getParameter("prezzoScontato"))
                : null;

        // Recupero generi selezionati
        String[] generiIds = request.getParameterValues("generi");

        Libro libro = new Libro();
        libro.setTitolo(titolo);
        libro.setAutore(autore);
        libro.setDescrizione(descrizione);
        libro.setPrezzo(prezzo);
        libro.setIsbn(isbn);
        libro.setImmagine(immagine);
        libro.setDisponibilita(disponibilita);
        libro.setConsigliatoStaff(consigliatoStaff);
        libro.setPrezzoScontato(prezzoScontato);

        if (idLibroStr == null || idLibroStr.isEmpty()) {

            // INSERIMENTO NUOVO LIBRO
            int idLibro = libroDAO.insertAndReturnId(libro);
            if (idLibro != -1 && generiIds != null) {
                for (String gid : generiIds) {
                    int idGenere = Integer.parseInt(gid);
                    lgDAO.doSave(new LibroGenere(idLibro, idGenere));
                }
            }
        } else {

            // AGGIORNAMENTO LIBRO ESISTENTE
            int idLibro = Integer.parseInt(idLibroStr);
            libro.setIdLibro(idLibro);
            libroDAO.update(libro);

            // Aggiorna generi: cancella vecchi e salva nuovi
            lgDAO.doDeleteByLibro(idLibro);
            if (generiIds != null) {
                for (String gid : generiIds) {
                    int idGenere = Integer.parseInt(gid);
                    lgDAO.doSave(new LibroGenere(idLibro, idGenere));
                }
            }
        }

        // Redirect alla lista dei libri admin dopo inserimento/aggiornamento
        response.sendRedirect(request.getContextPath() + "/libri-admin");
    }

    // FILTRO PREZZO
    private boolean filtraPrezzo(Libro libro, List<String> selectedPrezzi) {
        if (selectedPrezzi.contains("any")) return true;

        BigDecimal prezzo = libro.getPrezzo() != null ? libro.getPrezzo() : BigDecimal.ZERO;

        for (String p : selectedPrezzi) {
            switch (p) {
                case "0": if (prezzo.compareTo(BigDecimal.ZERO) == 0) return true; break;
                case "5": if (prezzo.compareTo(BigDecimal.valueOf(5)) < 0) return true; break;
                case "5-10": if (prezzo.compareTo(BigDecimal.valueOf(5)) >= 0 && prezzo.compareTo(BigDecimal.valueOf(10)) <= 0) return true; break;
                case "10-20": if (prezzo.compareTo(BigDecimal.valueOf(10)) >= 0 && prezzo.compareTo(BigDecimal.valueOf(20)) <= 0) return true; break;
                case "20-40": if (prezzo.compareTo(BigDecimal.valueOf(20)) >= 0 && prezzo.compareTo(BigDecimal.valueOf(40)) <= 0) return true; break;
                case ">40": if (prezzo.compareTo(BigDecimal.valueOf(40)) > 0) return true; break;
            }
        }
        return false;
    }

    // FILTRO GENERE
    private boolean filtraGenere(Libro libro, List<String> selectedGeneri, LibroDAO dao) {
        if (selectedGeneri.contains("Tutti")) return true;

        List<String> generiLibro = dao.getGeneriLibro(libro.getIdLibro());
        if (generiLibro == null) generiLibro = List.of();

        for (String g : selectedGeneri) {
            if (generiLibro.contains(g)) return true;
        }
        return false;
    }

    // ORDINAMENTO LIBRI
    private int ordinaLibri(Libro l1, Libro l2, String ordinaParam) {
        String t1 = l1.getTitolo() != null ? l1.getTitolo() : "";
        String t2 = l2.getTitolo() != null ? l2.getTitolo() : "";

        if ("a-z".equalsIgnoreCase(ordinaParam)) return t1.compareToIgnoreCase(t2);
        else if ("z-a".equalsIgnoreCase(ordinaParam)) return t2.compareToIgnoreCase(t1);
        return 0;
    }


    // CALCOLO PERCENTUALE SCONTO
    private void calcolaPercentualeSconto(Libro libro) {
        if (libro.getPrezzoScontato() != null && libro.getPrezzoScontato().compareTo(libro.getPrezzo()) < 0) {
            BigDecimal prezzo = libro.getPrezzo();
            BigDecimal prezzoScontato = libro.getPrezzoScontato();
            BigDecimal percentuale = prezzo.subtract(prezzoScontato)
                    .divide(prezzo, 2, BigDecimal.ROUND_HALF_UP)
                    .multiply(BigDecimal.valueOf(100));
            libro.setPercentualeSconto(percentuale.setScale(0, BigDecimal.ROUND_HALF_UP));
        }
    }
}

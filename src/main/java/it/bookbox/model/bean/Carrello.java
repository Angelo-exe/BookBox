package it.bookbox.model.bean;

import it.bookbox.model.dao.LibroDAO;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Classe Carrello:
 * - Usata SOLO per utenti non autenticati (guest).
 * - Tiene i dati in sessione, non nel DB.
 */
public class Carrello implements Serializable {

    // Mappa che associa idLibro -> quantità
    private Map<Integer, Integer> libri = new HashMap<>();

    // Aggiunge una certa quantità di un libro
    public void aggiungiLibro(int idLibro, int quantita) {
        libri.put(idLibro, libri.getOrDefault(idLibro, 0) + quantita);
    }

    // Aggiorna la quantità (se < 1 rimuove il libro)
    public void aggiornaQuantita(int idLibro, int quantita) {
        if (quantita < 1) {
            rimuoviLibro(idLibro);
        } else {
            libri.put(idLibro, quantita);
        }
    }

    // Rimuove un libro
    public void rimuoviLibro(int idLibro) {
        libri.remove(idLibro);
    }

    // Svuota completamente il carrello
    public void svuota() {
        libri.clear();
    }

    // Restituisce la mappa interna (idLibro -> quantità)
    public Map<Integer, Integer> getLibri() {
        return libri;
    }

    // Verifica se il carrello è vuoto
    public boolean isVuoto() {
        return libri.isEmpty();
    }

    // Calcola il totale (prezzo * quantità) di tutti i libri
    public BigDecimal calcolaTotale() {
        LibroDAO libroDAO = new LibroDAO();
        BigDecimal totale = BigDecimal.ZERO;
        for (Map.Entry<Integer, Integer> entry : libri.entrySet()) {
            var libro = libroDAO.findById(entry.getKey());
            if (libro != null) {
                totale = totale.add(libro.getPrezzo().multiply(BigDecimal.valueOf(entry.getValue())));
            }
        }
        return totale;
    }

    // Restituisce i libri con dettagli completi (Libro -> quantità)
    public Map<Libro, Integer> getLibriConDettagli() {
        LibroDAO libroDAO = new LibroDAO();
        Map<Libro, Integer> dettagliLibri = new HashMap<>();
        for (Map.Entry<Integer, Integer> entry : libri.entrySet()) {
            Libro libro = libroDAO.findById(entry.getKey());
            if (libro != null) {
                dettagliLibri.put(libro, entry.getValue());
            }
        }
        return dettagliLibri;
    }

    // Converte il carrello in una lista di ItemCarrello
    public List<ItemCarrello> toItemCarrelloList() {
        LibroDAO libroDAO = new LibroDAO();
        List<ItemCarrello> lista = new ArrayList<>();

        for (Map.Entry<Integer, Integer> entry : libri.entrySet()) {
            Libro libro = libroDAO.findById(entry.getKey());
            if (libro != null) {
                ItemCarrello item = new ItemCarrello(
                        libro,
                        entry.getValue()
                );
                // il prezzo viene già impostato dal costruttore in base al libro
                lista.add(item);

            }
        }
        return lista;
    }

}

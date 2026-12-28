package it.bookbox.model.bean;

import it.bookbox.model.dao.LibroDAO;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Ordine {

    private int idOrdine;
    private int idUtente;
    private LocalDateTime dataOrdine;
    private BigDecimal totale;
    private List<DettaglioOrdine> dettagli;
    private String dataOrdineFormattata;

    public Ordine() {}

    public Ordine(int idOrdine, int idUtente, LocalDateTime dataOrdine, BigDecimal totale) {
        this.idOrdine = idOrdine;
        this.idUtente = idUtente;
        this.dataOrdine = dataOrdine;
        this.totale = totale;
    }

    /**
     * Converte una lista di ItemCarrello in lista di DettaglioOrdine
     * e la assegna all'ordine.
     */
    public void setDettagliFromItemCarrello(List<ItemCarrello> items) {
        this.dettagli = new ArrayList<>();
        for (ItemCarrello item : items) {
            DettaglioOrdine dett = new DettaglioOrdine();
            dett.setIdOrdine(this.idOrdine);
            dett.setIdLibro(item.getLibro().getIdLibro());
            dett.setQuantita(item.getQuantita());
            dett.setPrezzoUnitario(item.getPrezzo());
            this.dettagli.add(dett);
        }
    }

    /**
     * Converte i dettagli ordine in lista di ItemCarrello
     * recuperando i dati completi del libro dal DB.
     */
    public List<ItemCarrello> toItemCarrelloList() {
        List<ItemCarrello> items = new ArrayList<>();
        if (this.dettagli != null) {
            LibroDAO libroDAO = new LibroDAO(); // recupera libri completi
            for (DettaglioOrdine dett : dettagli) {
                Libro libro = libroDAO.doRetrieveById(dett.getIdLibro()); // titolo, prezzo, autore

                ItemCarrello item = new ItemCarrello(libro, dett.getQuantita(), dett.getPrezzoUnitario());
                items.add(item);
            }
        }
        return items;
    }


    // Getters e Setters
    public int getIdOrdine() { return idOrdine; }
    public void setIdOrdine(int idOrdine) { this.idOrdine = idOrdine; }

    public int getIdUtente() { return idUtente; }
    public void setIdUtente(int idUtente) { this.idUtente = idUtente; }

    public LocalDateTime getDataOrdine() { return dataOrdine; }
    public void setDataOrdine(LocalDateTime dataOrdine) { this.dataOrdine = dataOrdine; }

    public BigDecimal getTotale() { return totale; }
    public void setTotale(BigDecimal totale) { this.totale = totale; }

    public List<DettaglioOrdine> getDettagli() { return dettagli; }
    public void setDettagli(List<DettaglioOrdine> dettagli) { this.dettagli = dettagli; }

    public String getDataOrdineFormattata() { return dataOrdineFormattata; }
    public void setDataOrdineFormattata(String dataOrdineFormattata) { this.dataOrdineFormattata = dataOrdineFormattata; }
}

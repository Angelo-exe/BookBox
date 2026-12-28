package it.bookbox.model.bean;

import java.math.BigDecimal;

/**
 * ItemCarrello rappresenta un singolo libro presente nel carrello,
 * con la quantità scelta dall'utente e il prezzo unitario del libro.
 */
public class ItemCarrello {

    private Libro libro;       // Riferimento al libro
    private int quantita;      // Quantità scelta dall'utente
    private BigDecimal prezzo; // Prezzo unitario del libro

    // Costruttori
    public ItemCarrello(Libro libro, int quantita) {
        this.libro = libro;
        this.quantita = quantita;

        // inizializzo il prezzo prendendolo direttamente dal libro
        if (libro != null) {
            this.prezzo = (libro.getPrezzoScontato() != null) ? libro.getPrezzoScontato() : libro.getPrezzo();
        }
    }

    public ItemCarrello(Libro libro, int quantita, BigDecimal prezzoUnitario) {
        this.libro = libro;
        this.quantita = quantita;
        this.prezzo = prezzoUnitario; // qui uso il prezzo passato, non quello del libro
    }


    public ItemCarrello() {
        // costruttore vuoto (necessario per certe librerie/DAO)
    }


    // Getter & Setter
    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;

        //  Se il libro ha un prezzo scontato, lo uso; altrimenti il prezzo normale
        if (libro != null) {
            this.prezzo = (libro.getPrezzoScontato() != null) ? libro.getPrezzoScontato() : libro.getPrezzo();
        }
    }


    public int getQuantita() {
        return quantita;
    }

    public void setQuantita(int quantita) {
        this.quantita = quantita;
    }

    /**
     * Restituisce il prezzo effettivo da usare nel carrello:
     * se il libro ha un prezzo scontato valido (>0), lo utilizza,
     * altrimenti usa il prezzo normale.
     */
    public BigDecimal getPrezzo() {
        if (libro != null && libro.getPrezzoScontato() != null && libro.getPrezzoScontato().compareTo(BigDecimal.ZERO) > 0) {
            return libro.getPrezzoScontato();
        }
        return prezzo;
    }


    public void setPrezzo(BigDecimal prezzo) {
        this.prezzo = prezzo;
    }



    /**
     * Calcola il subtotale (prezzo * quantità) considerando eventuale prezzo scontato.
     */
    public BigDecimal getSubTotale() {
        BigDecimal prezzoEffettivo = getPrezzo();
        if (prezzoEffettivo == null) return BigDecimal.ZERO;
        return prezzoEffettivo.multiply(BigDecimal.valueOf(quantita));
    }

    @Override
    public String toString() {
        return "ItemCarrello{" +
                "libro=" + (libro != null ? libro.getTitolo() : "null") +
                ", quantita=" + quantita +
                ", prezzo=" + prezzo +
                '}';
    }

}

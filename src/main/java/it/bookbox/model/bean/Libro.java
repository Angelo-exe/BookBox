package it.bookbox.model.bean;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.List;

public class Libro {

    private int idLibro;
    private String titolo;
    private String autore;
    private String descrizione;
    private BigDecimal prezzo;
    private String isbn;
    private String immagine;
    private int disponibilita;
    private boolean attivo;
    private int copieVendute;
    private Date dataUscita;

    // Nuovi campi
    private boolean consigliatoStaff;    // indica se il libro è consigliato dallo staff
    private BigDecimal prezzoScontato;   // prezzo scontato, opzionale

    private BigDecimal percentualeSconto;
    // Nuovo campo
    private List<Genere> generi;


    // Costruttore vuoto
    public Libro() {
        this.disponibilita = 0;
        this.attivo = false;
        this.copieVendute = 0;
        this.consigliatoStaff = false;
    }

    // Costruttore completo
    public Libro(int idLibro, String titolo, String autore, String descrizione,
                 BigDecimal prezzo, String isbn, String immagine, int disponibilita,
                 int copieVendute, Date dataUscita, boolean consigliatoStaff, BigDecimal prezzoScontato) {
        this.idLibro = idLibro;
        this.titolo = titolo;
        this.autore = autore;
        this.descrizione = descrizione;
        this.prezzo = prezzo;
        this.isbn = isbn;
        this.immagine = immagine;
        this.disponibilita = disponibilita;
        this.attivo = disponibilita > 0;
        this.copieVendute = copieVendute;
        this.dataUscita = dataUscita;
        this.consigliatoStaff = consigliatoStaff;
        this.prezzoScontato = prezzoScontato;
    }

    // Getter e Setter
    public int getIdLibro() {
        return idLibro;
    }

    public void setIdLibro(int idLibro) {
        this.idLibro = idLibro;
    }

    public String getTitolo() {
        return titolo;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    public String getAutore() {
        return autore;
    }

    public void setAutore(String autore) {
        this.autore = autore;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public BigDecimal getPrezzo() {
        return prezzo;
    }

    public void setPrezzo(BigDecimal prezzo) {
        this.prezzo = prezzo;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getImmagine() {
        return immagine;
    }

    public void setImmagine(String immagine) {
        this.immagine = immagine;
    }

    public int getDisponibilita() {
        return disponibilita;
    }

    public void setDisponibilita(int disponibilita) {
        this.disponibilita = disponibilita;
        this.attivo = disponibilita > 0;
    }

    public boolean isAttivo() {
        return attivo;
    }

    public void setAttivo(boolean attivo) {
        this.attivo = attivo;
    }

    public int getCopieVendute() {
        return copieVendute;
    }

    public void setCopieVendute(int copieVendute) {
        this.copieVendute = copieVendute;
    }

    public Date getDataUscita() {
        return dataUscita;
    }

    public void setDataUscita(Date dataUscita) {
        this.dataUscita = dataUscita;
    }

    public boolean isConsigliatoStaff() {
        return consigliatoStaff;
    }

    public void setConsigliatoStaff(boolean consigliatoStaff) {
        this.consigliatoStaff = consigliatoStaff;
    }

    public BigDecimal getPrezzoScontato() {
        return prezzoScontato;
    }

    public void setPrezzoScontato(BigDecimal prezzoScontato) {
        this.prezzoScontato = prezzoScontato;
    }


    public BigDecimal getPercentualeSconto() {
        return percentualeSconto;
    }

    public void setPercentualeSconto(BigDecimal percentualeSconto) {
        this.percentualeSconto = percentualeSconto;
    }


    // Restituisce il prezzo applicato (scontato se presente, altrimenti prezzo normale)
    public BigDecimal getPrezzoApplicato() {
        if (prezzoScontato != null && prezzoScontato.compareTo(BigDecimal.ZERO) > 0) {
            return prezzoScontato;
        }
        return prezzo;
    }


    // Getter e Setter
    public List<Genere> getGeneri() {
        return generi;
    }

    public void setGeneri(List<Genere> generi) {
        this.generi = generi;
    }
}

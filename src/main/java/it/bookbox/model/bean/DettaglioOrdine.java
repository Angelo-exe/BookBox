package it.bookbox.model.bean;

import java.math.BigDecimal;

public class DettaglioOrdine {

    private int idOrdine;
    private int idLibro;
    private int quantita;
    private BigDecimal prezzoUnitario;
    private Libro libro;


    //costruttore vuoto
    public DettaglioOrdine() {}

    //costruttore pieno
    public DettaglioOrdine(int idOrdine, int idLibro, int quantita, BigDecimal prezzoUnitario) {
        this.idOrdine = idOrdine;
        this.idLibro = idLibro;
        this.quantita = quantita;
        this.prezzoUnitario = prezzoUnitario;
    }

    //Getters e Setters
    public int getIdOrdine() {
        return idOrdine;
    }

    public void setIdOrdine(int idOrdine) {
        this.idOrdine = idOrdine;
    }

    public int getIdLibro() {
        return idLibro;
    }

    public void setIdLibro(int idLibro) {
        this.idLibro = idLibro;
    }

    public int getQuantita() {
        return quantita;
    }

    public void setQuantita(int quantita) {
        this.quantita = quantita;
    }

    public BigDecimal getPrezzoUnitario() {
        return prezzoUnitario;
    }

    public void setPrezzoUnitario(BigDecimal prezzoUnitario) {
        this.prezzoUnitario = prezzoUnitario;
    }

    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
        if(libro != null) {
            this.idLibro = libro.getIdLibro();
        }
    }

}

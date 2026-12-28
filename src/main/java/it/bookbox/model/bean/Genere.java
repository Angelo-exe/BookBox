package it.bookbox.model.bean;

public class Genere {

    private int idGenere;
    private String nomeGenere;

    //costruttore vuoto
    public Genere() {}

    //costruttore pieno
    public Genere(int idGenere, String nomeGenere) {
        this.idGenere = idGenere;
        this.nomeGenere = nomeGenere;
    }

    // Getters e Setters
    public int getIdGenere() {
        return idGenere;
    }

    public void setIdGenere(int idGenere) {
        this.idGenere = idGenere;
    }

    public String getNomeGenere() {
        return nomeGenere;
    }

    public void setNomeGenere(String nomeGenere) {
        this.nomeGenere = nomeGenere;
    }

    @Override
    public String toString() {
        return nomeGenere;
    }
}

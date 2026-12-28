package it.bookbox.model.bean;

public class LibroGenere {

    private int idLibro;
    private int idGenere;

    //costruttore vuoto
    public LibroGenere() {}

    //costruttore pieno
    public LibroGenere(int idLibro, int idGenere) {
        this.idLibro = idLibro;
        this.idGenere = idGenere;
    }

    //Getters e Setters
    public int getIdLibro() {
        return idLibro;
    }

    public void setIdLibro(int idLibro) {
        this.idLibro = idLibro;
    }

    public int getIdGenere() {
        return idGenere;
    }

    public void setIdGenere(int idGenere) {
        this.idGenere = idGenere;
    }
}

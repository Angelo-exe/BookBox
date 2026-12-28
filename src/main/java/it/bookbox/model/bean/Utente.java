package it.bookbox.model.bean;

import java.time.LocalDateTime;

public class Utente {

    private int idUtente;
    private String username;
    private String nome;
    private String cognome;
    private String email;
    private String numero_telefono;
    private String passwordHash;
    private String ruolo; // registrato o admin
    private LocalDateTime dataRegistrazione;

    //costruttore vuoto
    public Utente() {}

    //costruttore pieno
    public Utente(int idUtente, String username, String nome, String cognome,
                  String email, String numero_telefono,  String passwordHash, String ruolo, LocalDateTime dataRegistrazione) {
        this.idUtente = idUtente;
        this.username = username;
        this.nome = nome;
        this.cognome = cognome;
        this.email = email;
        this.numero_telefono = numero_telefono;
        this.passwordHash = passwordHash;
        this.ruolo = ruolo;
        this.dataRegistrazione = dataRegistrazione;
    }

    // Getters e Setters
    public int getIdUtente() {
        return idUtente;
    }

    public void setIdUtente(int idUtente) {
        this.idUtente = idUtente;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNumero_telefono() {
        return numero_telefono;
    }

    public void setNumero_telefono(String numero_telefono) {
        this.numero_telefono = numero_telefono;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getRuolo() {
        return ruolo;
    }

    public void setRuolo(String ruolo) {
        this.ruolo = ruolo;
    }

    public LocalDateTime getDataRegistrazione() {
        return dataRegistrazione;
    }

    public void setDataRegistrazione(LocalDateTime dataRegistrazione) {
        this.dataRegistrazione = dataRegistrazione;
    }
}

package it.bookbox.model.dao;

import it.bookbox.model.DBConnection;
import it.bookbox.model.bean.*;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class OrdineDAO {

    //Nota: ho messo finally che rimette setAutoCommit(true) e chiude la connessione
    // -> importante per non lasciare connessioni “sporche” nel pool.

    /** Inserisce un ordine per un utente loggato. */
    public int inserisciOrdine(int idUtente, BigDecimal totale, List<ItemCarrello> carrello) {
        String sqlOrdine = "INSERT INTO Ordine (id_utente, totale) VALUES (?, ?)";
        String sqlDettaglio = "INSERT INTO DettaglioOrdine (id_ordine, id_libro, quantita, prezzo_unitario) VALUES (?, ?, ?, ?)";

        //Lo dichiaro fuori
        Connection con = null;
        try {
            con = DBConnection.getConnection();
            con.setAutoCommit(false); // inizio transazione

            int idOrdine = -1;
            try (PreparedStatement psOrdine = con.prepareStatement(sqlOrdine, Statement.RETURN_GENERATED_KEYS)) {
                // 1. Inserimento ordine
                psOrdine.setInt(1, idUtente);
                psOrdine.setBigDecimal(2, totale);
                psOrdine.executeUpdate();

                try (ResultSet rs = psOrdine.getGeneratedKeys()) {
                    if (rs.next()) {
                        idOrdine = rs.getInt(1);
                    }
                }
            }

            try (PreparedStatement psDett = con.prepareStatement(sqlDettaglio)) {
                // 2. Inserimento dettagli ordine (batch)
                for (ItemCarrello item : carrello) {
                    psDett.setInt(1, idOrdine);
                    psDett.setInt(2, item.getLibro().getIdLibro());
                    psDett.setInt(3, item.getQuantita());
                    psDett.setBigDecimal(4, item.getLibro().getPrezzo());
                    psDett.addBatch();
                }
                psDett.executeBatch();
            }

            con.commit(); // confermo transazione
            return idOrdine;

        } catch (SQLException e) {
            // rollback in caso di errore
            try {
                if (con != null) con.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            throw new RuntimeException("Errore durante l’inserimento dell’ordine", e);
        } finally {
            try {
                if (con != null) con.setAutoCommit(true);
                if (con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    /** Inserisce un ordine partendo da un carrello in sessione (guest). */
    public int inserisciOrdineGuest(int idUtente, BigDecimal totale, Carrello carrello) {
        String sqlOrdine = "INSERT INTO Ordine (id_utente, totale) VALUES (?, ?)";
        String sqlDettaglio = "INSERT INTO DettaglioOrdine (id_ordine, id_libro, quantita, prezzo_unitario) VALUES (?, ?, ?, ?)";

        Connection con = null;
        try {
            con = DBConnection.getConnection();
            con.setAutoCommit(false); // inizio transazione

            int idOrdine = -1;
            try (PreparedStatement psOrdine = con.prepareStatement(sqlOrdine, Statement.RETURN_GENERATED_KEYS)) {
                // 1. Inserimento ordine
                psOrdine.setInt(1, idUtente);
                psOrdine.setBigDecimal(2, totale);
                psOrdine.executeUpdate();

                try (ResultSet rs = psOrdine.getGeneratedKeys()) {
                    if (rs.next()) {
                        idOrdine = rs.getInt(1);
                    }
                }
            }

            try (PreparedStatement psDett = con.prepareStatement(sqlDettaglio)) {
                // 2. Inserimento dettagli ordine (batch)
                for (Map.Entry<Libro, Integer> entry : carrello.getLibriConDettagli().entrySet()) {
                    Libro libro = entry.getKey();
                    int quantita = entry.getValue();

                    psDett.setInt(1, idOrdine);
                    psDett.setInt(2, libro.getIdLibro());
                    psDett.setInt(3, quantita);
                    psDett.setBigDecimal(4, libro.getPrezzo());
                    psDett.addBatch();
                }
                psDett.executeBatch();
            }

            con.commit(); // confermo transazione
            return idOrdine;

        } catch (SQLException e) {
            // rollback in caso di errore
            try {
                if (con != null) con.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            throw new RuntimeException("Errore durante l’inserimento dell’ordine (guest)", e);
        } finally {
            try {
                if (con != null) con.setAutoCommit(true);
                if (con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }


    /**
     * Recupera tutti gli ordini presenti nel database.
     * Utilizzato per la gestione lato admin.
     */
    public List<Ordine> findAll() {
        String sql = "SELECT id_ordine, id_utente, totale, data_ordine " +
                "FROM Ordine ORDER BY data_ordine DESC";

        List<Ordine> ordini = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Ordine ordine = new Ordine();
                ordine.setIdOrdine(rs.getInt("id_ordine"));
                ordine.setIdUtente(rs.getInt("id_utente"));
                ordine.setTotale(rs.getBigDecimal("totale"));
                ordine.setDataOrdine(rs.getTimestamp("data_ordine").toLocalDateTime());

                ordini.add(ordine);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Errore nel recupero ordini", e);
        }

        return ordini;
    }
    /**
     * Recupera i dettagli di un ordine.
     */
    public List<DettaglioOrdine> findDettagliByOrdine(int idOrdine) {
        String sql = "SELECT do.id_ordine, do.id_libro, do.quantita, do.prezzo_unitario, " +
                "l.titolo, l.autore " +
                "FROM DettaglioOrdine do " +
                "JOIN Libro l ON do.id_libro = l.id_libro " +
                "WHERE do.id_ordine = ?";

        List<DettaglioOrdine> dettagli = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idOrdine);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    DettaglioOrdine dettaglio = new DettaglioOrdine();
                    dettaglio.setIdOrdine(rs.getInt("id_ordine"));
                    dettaglio.setIdLibro(rs.getInt("id_libro"));
                    dettaglio.setQuantita(rs.getInt("quantita"));
                    dettaglio.setPrezzoUnitario(rs.getBigDecimal("prezzo_unitario"));

                    // Creo il libro minimale da associare al dettaglio
                    Libro libro = new Libro();
                    libro.setIdLibro(rs.getInt("id_libro"));
                    libro.setTitolo(rs.getString("titolo"));
                    libro.setAutore(rs.getString("autore"));
                    dettaglio.setLibro(libro);

                    dettagli.add(dettaglio);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Errore nel recupero dettagli ordine con id=" + idOrdine, e);
        }

        return dettagli;
    }

    /**
     * Recupera un ordine completo di dettagli a partire dall'id.
     */
    public Ordine findById(int idOrdine) {
        String sql = "SELECT id_ordine, id_utente, totale, data_ordine " +
                "FROM Ordine WHERE id_ordine = ?";

        Ordine ordine = null;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idOrdine);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    ordine = new Ordine();
                    ordine.setIdOrdine(rs.getInt("id_ordine"));
                    ordine.setIdUtente(rs.getInt("id_utente"));
                    ordine.setTotale(rs.getBigDecimal("totale"));
                    ordine.setDataOrdine(rs.getTimestamp("data_ordine").toLocalDateTime());

                    // carico i dettagli usando già il metodo esistente
                    List<DettaglioOrdine> dettagli = findDettagliByOrdine(idOrdine);
                    ordine.setDettagli(dettagli);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Errore nel recupero ordine con id=" + idOrdine, e);
        }

        return ordine;
    }


    public List<Ordine> findByUtente(int idUtente) {
        String sql = "SELECT id_ordine, id_utente, totale, data_ordine " +
                "FROM Ordine WHERE id_utente = ? ORDER BY data_ordine DESC";

        List<Ordine> ordini = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idUtente);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Ordine ordine = new Ordine();
                ordine.setIdOrdine(rs.getInt("id_ordine"));
                ordine.setIdUtente(rs.getInt("id_utente"));
                ordine.setTotale(rs.getBigDecimal("totale"));
                ordine.setDataOrdine(rs.getTimestamp("data_ordine").toLocalDateTime());
                ordini.add(ordine);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Errore nel recupero ordini utente con id=" + idUtente, e);
        }

        return ordini;
    }


}

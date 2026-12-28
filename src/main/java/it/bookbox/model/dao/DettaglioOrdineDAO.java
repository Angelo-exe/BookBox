package it.bookbox.model.dao;

import it.bookbox.model.DBConnection;
import it.bookbox.model.bean.DettaglioOrdine;
import it.bookbox.model.bean.Libro;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DettaglioOrdineDAO {

    // Inserisce un nuovo dettaglio ordine
    public boolean inserisciDettaglio(DettaglioOrdine dettaglio) {
        String sql = "INSERT INTO DettaglioOrdine (id_ordine, id_libro, quantita, prezzo_unitario) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, dettaglio.getIdOrdine());
            ps.setInt(2, dettaglio.getIdLibro());
            ps.setInt(3, dettaglio.getQuantita());
            ps.setBigDecimal(4, dettaglio.getPrezzoUnitario());

            boolean inserted = ps.executeUpdate() > 0;

            if (inserted) {
                aggiornaCopieVendute(dettaglio.getIdLibro(), dettaglio.getQuantita());
            }

            return inserted;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Aggiorna quantità e prezzo unitario di un dettaglio esistente
    public boolean aggiornaDettaglio(DettaglioOrdine dettaglio) {
        String sql = "UPDATE DettaglioOrdine SET quantita = ?, prezzo_unitario = ? WHERE id_ordine = ? AND id_libro = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, dettaglio.getQuantita());
            ps.setBigDecimal(2, dettaglio.getPrezzoUnitario());
            ps.setInt(3, dettaglio.getIdOrdine());
            ps.setInt(4, dettaglio.getIdLibro());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Elimina un dettaglio di un ordine specifico
    public boolean eliminaDettaglio(int idOrdine, int idLibro) {
        String sql = "DELETE FROM DettaglioOrdine WHERE id_ordine = ? AND id_libro = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idOrdine);
            ps.setInt(2, idLibro);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Recupera tutti i dettagli con dati libro inclusi per un dato ordine
    public List<DettaglioOrdine> trovaDettagliPerOrdine(int idOrdine) {
        List<DettaglioOrdine> dettagli = new ArrayList<>();
        String sql = """
            SELECT d.*, 
                   l.id_libro, l.titolo, l.autore, l.descrizione, l.prezzo AS prezzo_libro,
                   l.isbn, l.immagine, l.disponibilita, l.attivo,
                   l.copie_vendute, l.data_uscita
            FROM DettaglioOrdine d
            JOIN Libro l ON d.id_libro = l.id_libro
            WHERE d.id_ordine = ?
        """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idOrdine);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                DettaglioOrdine dett = new DettaglioOrdine();
                dett.setIdOrdine(idOrdine);
                dett.setIdLibro(rs.getInt("id_libro"));
                dett.setQuantita(rs.getInt("quantita"));
                dett.setPrezzoUnitario(rs.getBigDecimal("prezzo_unitario"));

                Libro libro = new Libro();
                libro.setIdLibro(rs.getInt("id_libro"));
                libro.setTitolo(rs.getString("titolo"));
                libro.setAutore(rs.getString("autore"));
                libro.setDescrizione(rs.getString("descrizione"));
                libro.setPrezzo(rs.getBigDecimal("prezzo_libro"));
                libro.setIsbn(rs.getString("isbn"));
                libro.setImmagine(rs.getString("immagine"));
                libro.setDisponibilita(rs.getInt("disponibilita"));
                libro.setAttivo(rs.getBoolean("attivo"));
                libro.setCopieVendute(rs.getInt("copie_vendute"));
                libro.setDataUscita(Date.valueOf(rs.getDate("data_uscita").toLocalDate()));

                dett.setLibro(libro);

                dettagli.add(dett);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return dettagli;
    }

    // Metodo che controlla esistenza delle righe (PK composta)
    public boolean exists(int idOrdine, int idLibro) {
        String sql = "SELECT 1 FROM DettaglioOrdine WHERE id_ordine = ? AND id_libro = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idOrdine);
            ps.setInt(2, idLibro);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Aggiorna il numero di copie vendute di un libro (dopo ogni inserimento ordine)
    private void aggiornaCopieVendute(int idLibro, int quantitaVenduta) {
        String sql = "UPDATE Libro SET copie_vendute = copie_vendute + ? WHERE id_libro = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, quantitaVenduta);
            ps.setInt(2, idLibro);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

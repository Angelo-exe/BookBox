package it.bookbox.model.dao;

import it.bookbox.model.DBConnection;
import it.bookbox.model.bean.Carrello;
import it.bookbox.model.bean.ItemCarrello;
import it.bookbox.model.bean.Libro;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CarrelloDAO {

// Recupera il carrello dal DB per un utente

public List<ItemCarrello> getCarrello(int idUtente) {
    List<ItemCarrello> carrello = new ArrayList<>();

    // Legge id_libro e quantità dal carrello dell'utente
    String sql = "SELECT cd.id_libro, cd.quantita " +
            "FROM Carrello c " +
            "JOIN Carrello_Dettaglio cd ON c.id_carrello = cd.id_carrello " +
            "WHERE c.id_utente = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, idUtente);
        try (ResultSet rs = ps.executeQuery()) {
            LibroDAO ldao = new LibroDAO();
            while (rs.next()) {
                int idLibro = rs.getInt("id_libro");
                int quantita = rs.getInt("quantita");

                // Recupera il libro completo dal DB con disponibilità reale
                Libro libro = ldao.findById(idLibro);
                if (libro != null) {
                    ItemCarrello item = new ItemCarrello(libro, quantita);

                    // Imposta il prezzo applicato considerando eventuale sconto
                    item.setPrezzo(libro.getPrezzoApplicato());

                    carrello.add(item);
                }
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    System.out.println("[getCarrello] Carrello restituito con " + carrello.size() + " elementi per utente " + idUtente);
    return carrello;
}


    // Crea un carrello vuoto per l'utente
    public void creaCarrello(int idUtente) {
        String sql = "INSERT INTO Carrello (id_utente) VALUES (?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idUtente);
            ps.executeUpdate();
            System.out.println("[creaCarrello] Creato nuovo carrello per utente=" + idUtente);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Aggiunge un libro al carrello
    public void aggiungiLibro(int idUtente, int idLibro, int quantita) {
        System.out.println("[aggiungiLibro] utente=" + idUtente + ", libro=" + idLibro + ", quantita=" + quantita);

        String sqlCarrello = "SELECT id_carrello FROM Carrello WHERE id_utente = ?";
        String sqlCheck = "SELECT quantita FROM Carrello_Dettaglio WHERE id_carrello = ? AND id_libro = ?";
        String sqlInsert = "INSERT INTO Carrello_Dettaglio (id_carrello, id_libro, quantita) VALUES (?, ?, ?)";
        String sqlUpdate = "UPDATE Carrello_Dettaglio SET quantita = quantita + ? WHERE id_carrello = ? AND id_libro = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement psCarrello = con.prepareStatement(sqlCarrello)) {

            psCarrello.setInt(1, idUtente);
            try (ResultSet rsCarrello = psCarrello.executeQuery()) {
                if (rsCarrello.next()) {
                    int idCarrello = rsCarrello.getInt("id_carrello");
                    System.out.println("[aggiungiLibro] Carrello trovato con id=" + idCarrello);

                    try (PreparedStatement psCheck = con.prepareStatement(sqlCheck)) {
                        psCheck.setInt(1, idCarrello);
                        psCheck.setInt(2, idLibro);
                        try (ResultSet rsCheck = psCheck.executeQuery()) {
                            if (rsCheck.next()) {
                                int oldQuantita = rsCheck.getInt("quantita");
                                System.out.println("[aggiungiLibro] Libro già presente (quantita attuale=" + oldQuantita + "), incremento di " + quantita);
                                try (PreparedStatement psUpdate = con.prepareStatement(sqlUpdate)) {
                                    psUpdate.setInt(1, quantita);
                                    psUpdate.setInt(2, idCarrello);
                                    psUpdate.setInt(3, idLibro);
                                    psUpdate.executeUpdate();
                                }
                            } else {
                                System.out.println("[aggiungiLibro] Libro non presente, lo inserisco con quantita=" + quantita);
                                try (PreparedStatement psInsert = con.prepareStatement(sqlInsert)) {
                                    psInsert.setInt(1, idCarrello);
                                    psInsert.setInt(2, idLibro);
                                    psInsert.setInt(3, quantita);
                                    psInsert.executeUpdate();
                                }
                            }
                        }
                    }
                } else {
                    System.out.println("[aggiungiLibro] Nessun carrello per utente=" + idUtente + ", creo nuovo e reinserisco");
                    creaCarrello(idUtente);
                    aggiungiLibro(idUtente, idLibro, quantita);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Rimuove un libro dal carrello
    public void rimuoviLibro(int idUtente, int idLibro) {
        System.out.println("[rimuoviLibro] utente=" + idUtente + ", libro=" + idLibro);

        String sqlCarrello = "SELECT id_carrello FROM Carrello WHERE id_utente = ?";
        String sqlDelete = "DELETE FROM Carrello_Dettaglio WHERE id_carrello = ? AND id_libro = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement psCarrello = con.prepareStatement(sqlCarrello)) {
            psCarrello.setInt(1, idUtente);
            try (ResultSet rsCarrello = psCarrello.executeQuery()) {
                if (rsCarrello.next()) {
                    int idCarrello = rsCarrello.getInt("id_carrello");
                    System.out.println("[rimuoviLibro] Rimuovo libro da carrello id=" + idCarrello);
                    try (PreparedStatement psDelete = con.prepareStatement(sqlDelete)) {
                        psDelete.setInt(1, idCarrello);
                        psDelete.setInt(2, idLibro);
                        psDelete.executeUpdate();
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Aggiorna la quantità
    public void aggiornaQuantita(int idUtente, int idLibro, int nuovaQuantita) {
        System.out.println("[aggiornaQuantita] utente=" + idUtente + ", libro=" + idLibro + ", nuovaQuantita=" + nuovaQuantita);

        String sqlCarrello = "SELECT id_carrello FROM Carrello WHERE id_utente = ?";
        String sqlUpdate = "UPDATE Carrello_Dettaglio SET quantita = ? WHERE id_carrello = ? AND id_libro = ?";
        String sqlDelete = "DELETE FROM Carrello_Dettaglio WHERE id_carrello = ? AND id_libro = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement psCarrello = con.prepareStatement(sqlCarrello)) {

            psCarrello.setInt(1, idUtente);
            try (ResultSet rsCarrello = psCarrello.executeQuery()) {
                if (rsCarrello.next()) {
                    int idCarrello = rsCarrello.getInt("id_carrello");
                    if (nuovaQuantita > 0) {
                        System.out.println("[aggiornaQuantita] Aggiorno quantita libro nel carrello id=" + idCarrello);
                        try (PreparedStatement psUpdate = con.prepareStatement(sqlUpdate)) {
                            psUpdate.setInt(1, nuovaQuantita);
                            psUpdate.setInt(2, idCarrello);
                            psUpdate.setInt(3, idLibro);
                            psUpdate.executeUpdate();
                        }
                    } else {
                        System.out.println("[aggiornaQuantita] Quantita <= 0 → elimino libro dal carrello id=" + idCarrello);
                        try (PreparedStatement psDelete = con.prepareStatement(sqlDelete)) {
                            psDelete.setInt(1, idCarrello);
                            psDelete.setInt(2, idLibro);
                            psDelete.executeUpdate();
                        }
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Svuota il carrello
    public void svuotaCarrello(int idUtente) {
        System.out.println("[svuotaCarrello] utente=" + idUtente);

        String sqlCarrello = "SELECT id_carrello FROM Carrello WHERE id_utente = ?";
        String sqlDelete = "DELETE FROM Carrello_Dettaglio WHERE id_carrello = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement psCarrello = con.prepareStatement(sqlCarrello)) {
            psCarrello.setInt(1, idUtente);
            try (ResultSet rsCarrello = psCarrello.executeQuery()) {
                if (rsCarrello.next()) {
                    int idCarrello = rsCarrello.getInt("id_carrello");
                    System.out.println("[svuotaCarrello] Cancello tutti i libri dal carrello id=" + idCarrello);
                    try (PreparedStatement psDelete = con.prepareStatement(sqlDelete)) {
                        psDelete.setInt(1, idCarrello);
                        psDelete.executeUpdate();
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

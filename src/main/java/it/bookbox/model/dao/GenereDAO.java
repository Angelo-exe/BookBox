package it.bookbox.model.dao;

import it.bookbox.model.DBConnection;
import it.bookbox.model.bean.Genere;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

//Con GenereDAO:
//1.Recuperao tutti i generi in una JSP con un menu a tendina
//2.Trovo il genere di un libro
//3.Aggiungo generi lato admin

public class GenereDAO {

    //trova un genere per ID
    public Genere doRetrieveById(int id) {
        String sql = "SELECT * FROM Genere WHERE id_genere = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return estraiGenere(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    //trova un genere per nome
    public Genere doRetrieveByName(String nome) {
        String sql = "SELECT * FROM Genere WHERE nome_genere = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nome);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return estraiGenere(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    //ritorna tutti i generi
    public List<Genere> doRetrieveAll() {
        List<Genere> generi = new ArrayList<>();
        String sql = "SELECT * FROM Genere ORDER BY nome_genere";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                generi.add(estraiGenere(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return generi;
    }

    //inserisce un nuovo genere
    public boolean doSave(Genere g) {
        String sql = "INSERT INTO Genere (nome_genere) VALUES (?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, g.getNomeGenere());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    //metodo privato per mappare i dati
    private Genere estraiGenere(ResultSet rs) throws SQLException {
        Genere g = new Genere();
        g.setIdGenere(rs.getInt("id_genere"));
        g.setNomeGenere(rs.getString("nome_genere"));
        return g;
    }

    //metodo che assegna un genere ad un libro
    public boolean assegnaGenereLibro(int idLibro, int idGenere) {
        String sql = "INSERT INTO Libro_Genere (id_libro, id_genere) VALUES (?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idLibro);
            ps.setInt(2, idGenere);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    //metodo che rimuove un genere ad un libro
    public boolean rimuoviGenereDaLibro(int idLibro, int idGenere) {
        String sql = "DELETE FROM Libro_Genere WHERE id_libro = ? AND id_genere = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idLibro);
            ps.setInt(2, idGenere);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

}

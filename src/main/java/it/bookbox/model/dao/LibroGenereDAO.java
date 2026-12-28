package it.bookbox.model.dao;

import it.bookbox.model.DBConnection;
import it.bookbox.model.bean.Genere;
import it.bookbox.model.bean.LibroGenere;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LibroGenereDAO {

    // Recupera tutte le associazioni libro-genere
    public List<LibroGenere> doRetrieveAll() {
        List<LibroGenere> lista = new ArrayList<>();
        String sql = "SELECT * FROM Libro_Genere";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                LibroGenere lg = new LibroGenere();
                lg.setIdLibro(rs.getInt("id_libro"));
                lg.setIdGenere(rs.getInt("id_genere"));
                lista.add(lg);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // Recupera tutte le associazioni di un dato libro
    public List<LibroGenere> doRetrieveByLibroId(int idLibro) {
        List<LibroGenere> lista = new ArrayList<>();
        String sql = "SELECT * FROM Libro_Genere WHERE id_libro = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idLibro);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                LibroGenere lg = new LibroGenere();
                lg.setIdLibro(rs.getInt("id_libro"));
                lg.setIdGenere(rs.getInt("id_genere"));
                lista.add(lg);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // Recupera tutte le associazioni di un dato genere
    public List<LibroGenere> doRetrieveByGenereId(int idGenere) {
        List<LibroGenere> lista = new ArrayList<>();
        String sql = "SELECT * FROM Libro_Genere WHERE id_genere = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idGenere);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                LibroGenere lg = new LibroGenere();
                lg.setIdLibro(rs.getInt("id_libro"));
                lg.setIdGenere(rs.getInt("id_genere"));
                lista.add(lg);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // Recupera tutti i generi associati a un libro (oggetti Genere completi)
    public List<Genere> doRetrieveGeneriByLibroId(int idLibro) {
        List<Genere> generi = new ArrayList<>();
        String sql = """
            SELECT g.*
            FROM Genere g
            JOIN Libro_Genere lg ON g.id_genere = lg.id_genere
            WHERE lg.id_libro = ?
        """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idLibro);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Genere g = new Genere();
                g.setIdGenere(rs.getInt("id_genere"));
                g.setNomeGenere(rs.getString("nome_genere"));
                generi.add(g);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return generi;
    }

    // Inserisce una nuova associazione libro-genere (solo se non già presente)
    public boolean doSave(LibroGenere lg) {
        if (exists(lg.getIdLibro(), lg.getIdGenere())) {
            return false;
        }

        String sql = "INSERT INTO Libro_Genere (id_libro, id_genere) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, lg.getIdLibro());
            ps.setInt(2, lg.getIdGenere());
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Elimina una specifica associazione
    public boolean doDelete(LibroGenere lg) {
        String sql = "DELETE FROM Libro_Genere WHERE id_libro = ? AND id_genere = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, lg.getIdLibro());
            ps.setInt(2, lg.getIdGenere());
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Elimina tutte le associazioni di un dato libro
    public boolean doDeleteByLibro(int idLibro) {
        String sql = "DELETE FROM Libro_Genere WHERE id_libro = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idLibro);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Elimina tutte le associazioni di un dato genere
    public boolean doDeleteByGenere(int idGenere) {
        String sql = "DELETE FROM Libro_Genere WHERE id_genere = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idGenere);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Verifica se esiste già una specifica associazione
    public boolean exists(int idLibro, int idGenere) {
        String sql = "SELECT 1 FROM Libro_Genere WHERE id_libro = ? AND id_genere = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idLibro);
            ps.setInt(2, idGenere);
            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

}

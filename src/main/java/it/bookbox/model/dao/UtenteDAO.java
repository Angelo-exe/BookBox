package it.bookbox.model.dao;

import it.bookbox.model.DBConnection;
import it.bookbox.model.bean.Utente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UtenteDAO {

    public Utente findByEmail(String email) {
        String sql = "SELECT * FROM Utente WHERE email = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return estraiUtente(rs);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Recupera la lista completa degli utenti (usato per l'admin)
    public List<Utente> findAll() {
        List<Utente> utenti = new ArrayList<>();
        String sql = "SELECT * FROM Utente";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                utenti.add(estraiUtente(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return utenti;
    }

    public Utente findById(int idUtente) {
        String sql = "SELECT * FROM Utente WHERE id_utente = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idUtente);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return estraiUtente(rs);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public Utente login(String email, String passwordHash) {
        String sql = "SELECT * FROM Utente WHERE email = ? AND password_hash = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setString(2, passwordHash);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return estraiUtente(rs);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Inserisce un nuovo utente nel DB e restituisce l'id generato, oppure -1 se fallisce.
     */
    public int insert(Utente u) {
        String sql = "INSERT INTO Utente (username, nome, cognome, email, numero_telefono, password_hash, ruolo) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, u.getUsername());
            ps.setString(2, u.getNome());
            ps.setString(3, u.getCognome());
            ps.setString(4, u.getEmail());
            ps.setString(5, u.getNumero_telefono());
            ps.setString(6, u.getPasswordHash());
            ps.setString(7, u.getRuolo());

            int affectedRows = ps.executeUpdate();
            if (affectedRows == 0) return -1;

            try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    int id = generatedKeys.getInt(1);
                    u.setIdUtente(id);
                    return id;
                } else {
                    return -1;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    public boolean update(Utente u) {
        String sql = "UPDATE Utente SET username = ?, nome = ?, cognome = ?, email = ?, numero_telefono = ?, ruolo = ? WHERE id_utente = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, u.getUsername());
            ps.setString(2, u.getNome());
            ps.setString(3, u.getCognome());
            ps.setString(4, u.getEmail());
            ps.setString(5, u.getNumero_telefono());

            // Normalizzazione ruolo
            String ruolo = u.getRuolo();
            if (ruolo == null) {
                ruolo = "registrato";
            } else {
                ruolo = ruolo.toLowerCase();
                if (!ruolo.equals("admin") && !ruolo.equals("registrato")) {
                    ruolo = "registrato";
                }
            }
            ps.setString(6, ruolo);

            ps.setInt(7, u.getIdUtente());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }


    private Utente estraiUtente(ResultSet rs) throws SQLException {
        Utente u = new Utente();
        u.setIdUtente(rs.getInt("id_utente"));
        u.setUsername(rs.getString("username"));
        u.setNome(rs.getString("nome"));
        u.setCognome(rs.getString("cognome"));
        u.setEmail(rs.getString("email"));
        u.setNumero_telefono(rs.getString("numero_telefono"));
        u.setPasswordHash(rs.getString("password_hash"));
        u.setRuolo(rs.getString("ruolo"));

        Timestamp ts = rs.getTimestamp("data_registrazione");
        if (ts != null) {
            u.setDataRegistrazione(ts.toLocalDateTime());
        } else {
            u.setDataRegistrazione(null);
        }

        return u;
    }

    // Modifica ruolo utente
    public boolean updateRuolo(int idUtente, String nuovoRuolo) {
        String sql = "UPDATE Utente SET ruolo = ? WHERE id_utente = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nuovoRuolo);
            ps.setInt(2, idUtente);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Verifica le credenziali di accesso di un utente tramite email e password hash.
     *
     * @param email        email inserita dall'utente
     * @param passwordHash password già cifrata (hash)
     * @return Utente se le credenziali sono corrette, altrimenti null
     */
    public Utente checkLogin(String email, String passwordHash) {
        String sql = "SELECT * FROM utente WHERE email = ? AND password_hash = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);          // uso l'email invece dello username
            ps.setString(2, passwordHash);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return estraiUtente(rs);     // costruisce l'oggetto Utente dal ResultSet
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null; // credenziali non valide
    }

    /**
     * Elimina un utente dal DB dato il suo id.
     * - Se l'utente ha ordini associati, NON viene eliminato (ritorna false).
     * - Se non ha ordini, viene eliminato normalmente.
     */
    public boolean delete(int idUtente) {
        String checkSql = "SELECT COUNT(*) FROM Ordine WHERE id_utente = ?";
        String deleteSql = "DELETE FROM Utente WHERE id_utente = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement checkPs = con.prepareStatement(checkSql)) {

            // 1. Verifico se l'utente ha ordini
            checkPs.setInt(1, idUtente);
            try (ResultSet rs = checkPs.executeQuery()) {
                if (rs.next() && rs.getInt(1) > 0) {
                    // L'utente ha ordini → non posso eliminarlo
                    System.out.println("Impossibile eliminare l'utente: esistono ordini associati.");
                    return false;
                }
            }

            // 2. Se non ha ordini -> elimino l'utente
            try (PreparedStatement ps = con.prepareStatement(deleteSql)) {
                ps.setInt(1, idUtente);
                return ps.executeUpdate() > 0; // ritorna true se almeno 1 riga eliminata
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }





}

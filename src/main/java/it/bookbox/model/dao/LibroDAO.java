package it.bookbox.model.dao;

import it.bookbox.model.DBConnection;
import it.bookbox.model.bean.Libro;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.stream.Collectors;

public class LibroDAO {

    // Recupera tutti i libri
    public List<Libro> findAll() {
        List<Libro> libri = new ArrayList<>();
        String query = "SELECT * FROM Libro";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                libri.add(mappaLibro(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return libri;
    }

    // Trova un libro tramite ID
    public Libro findById(int idLibro) {
        String query = "SELECT * FROM Libro WHERE id_libro = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, idLibro);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mappaLibro(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Ricerca libri per titolo
    public List<Libro> searchByTitolo(String titolo) {
        List<Libro> libri = new ArrayList<>();
        String query = "SELECT * FROM Libro WHERE titolo LIKE ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, "%" + titolo + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    libri.add(mappaLibro(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return libri;
    }

    // Ricerca libera su titolo e autore, solo libri attivi
    public List<Libro> cerca(String query) {
        List<Libro> risultati = new ArrayList<>();
        String sql = "SELECT * FROM Libro WHERE attivo = true AND (titolo LIKE ? OR autore LIKE ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            String likePattern = "%" + query + "%";
            ps.setString(1, likePattern);
            ps.setString(2, likePattern);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    risultati.add(mappaLibro(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return risultati;
    }

    // Aggiorna la disponibilità e lo stato attivo
    public boolean updateDisponibilita(int idLibro, int nuovaDisponibilita) {
        String query = "UPDATE Libro SET disponibilita = ?, attivo = ? WHERE id_libro = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, nuovaDisponibilita);
            ps.setBoolean(2, nuovaDisponibilita > 0);
            ps.setInt(3, idLibro);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Eliminazione logica del libro (attivo = false)
    public boolean deleteLogico(int idLibro) {
        String query = "UPDATE Libro SET attivo = false WHERE id_libro = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, idLibro);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Aggiorna le copie vendute di un libro
    public boolean aggiornaCopieVendute(int idLibro, int copieAggiuntive) {
        String query = "UPDATE Libro SET copie_vendute = copie_vendute + ? WHERE id_libro = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, copieAggiuntive);
            ps.setInt(2, idLibro);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Recupera i libri più venduti per la ricerca del TOP 10
    public List<Libro> findTopVenduti(int limit) {
        List<Libro> libri = new ArrayList<>();
        String query = "SELECT * FROM Libro WHERE attivo = true ORDER BY copie_vendute DESC LIMIT ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, limit);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    libri.add(mappaLibro(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return libri;
    }

    // Recupera tutti i libri ordinati per copie vendute (senza limite) per i consigliati
    public List<Libro> findTopVenduti() {
        List<Libro> libri = new ArrayList<>();
        String query = "SELECT * FROM Libro WHERE attivo = true ORDER BY copie_vendute DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                libri.add(mappaLibro(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return libri;
    }

    // Inserisce un nuovo libro
    public boolean inserisciLibro(Libro libro) {
        String query = """
            INSERT INTO Libro (titolo, autore, descrizione, prezzo, isbn, immagine, disponibilita, copie_vendute, data_uscita, attivo, consigliato_staff, prezzo_scontato)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, libro.getTitolo());
            ps.setString(2, libro.getAutore());
            ps.setString(3, libro.getDescrizione());
            ps.setBigDecimal(4, libro.getPrezzo());
            ps.setString(5, libro.getIsbn());
            ps.setString(6, libro.getImmagine());
            ps.setInt(7, libro.getDisponibilita());
            ps.setInt(8, libro.getCopieVendute());
            ps.setDate(9, libro.getDataUscita());
            ps.setBoolean(10, libro.isAttivo());
            ps.setBoolean(11, libro.isConsigliatoStaff());
            ps.setBigDecimal(12, libro.getPrezzoScontato());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Metodo privato per mappare un resultSet a un oggetto Libro
    private Libro mappaLibro(ResultSet rs) throws SQLException {
        Libro libro = new Libro();
        libro.setIdLibro(rs.getInt("id_libro"));
        libro.setTitolo(rs.getString("titolo"));
        libro.setAutore(rs.getString("autore"));
        libro.setDescrizione(rs.getString("descrizione"));
        libro.setPrezzo(rs.getBigDecimal("prezzo"));
        libro.setIsbn(rs.getString("isbn"));
        libro.setImmagine(rs.getString("immagine"));
        libro.setDisponibilita(rs.getInt("disponibilita"));
        libro.setAttivo(rs.getBoolean("attivo"));

        // Nuovi campi aggiunti
        libro.setCopieVendute(rs.getInt("copie_vendute"));
        libro.setDataUscita(rs.getDate("data_uscita"));
        libro.setConsigliatoStaff(rs.getBoolean("consigliato_staff"));
        libro.setPrezzoScontato(rs.getBigDecimal("prezzo_scontato"));

        return libro;
    }

    /**
     * Recupera un libro dal DB tramite il suo id.
     * @param idLibro l'identificativo del libro
     * @return il bean Libro, oppure null se non trovato
     */
    public Libro doRetrieveById(int idLibro) {
        String sql = "SELECT id_libro, titolo, autore, prezzo, disponibilita " +
                "FROM Libro WHERE id_libro = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idLibro);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Libro libro = new Libro();
                    libro.setIdLibro(rs.getInt("id_libro"));
                    libro.setTitolo(rs.getString("titolo"));
                    libro.setAutore(rs.getString("autore"));
                    libro.setPrezzo(rs.getBigDecimal("prezzo"));

                    int disponibilita = rs.getInt("disponibilita");
                    boolean disponibilitaIsNull = rs.wasNull();

                    System.out.println("[DEBUG doRetrieveById] id=" + idLibro +
                            " disponibilita=" + disponibilita +
                            " (wasNull=" + disponibilitaIsNull + ")");

                    libro.setDisponibilita(disponibilita);
                    return libro;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }



    //metodo che aggiorna la disponibilità e le copie vendute.
    public void aggiornaDisponibilitaECopieVendute(int idLibro, int quantita) {
        final String sql =
                "UPDATE Libro " +
                        "SET disponibilita = GREATEST(disponibilita - ?, 0), " +
                        "    copie_vendute = copie_vendute + ? " +
                        "WHERE id_libro = ?";

        System.out.println("[LibroDAO - aggiornaDisponibilitaECopieVendute] idLibro=" + idLibro + ", quantita=" + quantita);

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, quantita);   // decremento disponibilità
            ps.setInt(2, quantita);   // incremento copie vendute
            ps.setInt(3, idLibro);    // filtro per id_libro

            int updated = ps.executeUpdate();
            System.out.println("[LibroDAO - aggiornaDisponibilitaECopieVendute] righe aggiornate=" + updated);

            if (updated == 0) {
                throw new RuntimeException("Nessun libro aggiornato (id_libro=" + idLibro + ")");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Errore durante aggiornamento disponibilità e copie vendute per libro id=" + idLibro, e);
        }
    }

    //metodi CRUD: insert, update e delete
    public boolean insert(Libro libro) {
        String checkSql = "SELECT COUNT(*) FROM Libro WHERE isbn = ?";
        String sql = "INSERT INTO Libro (titolo, autore, descrizione, prezzo, isbn, immagine, disponibilita, copie_vendute, data_uscita, attivo, consigliato_staff, prezzo_scontato) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement checkPs = con.prepareStatement(checkSql)) {

            // controllo ISBN duplicato
            checkPs.setString(1, libro.getIsbn());
            try (ResultSet rs = checkPs.executeQuery()) {
                if (rs.next() && rs.getInt(1) > 0) {
                    System.err.println("ISBN duplicato: " + libro.getIsbn());
                    return false; // oppure lancia eccezione personalizzata
                }
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, libro.getTitolo());
                ps.setString(2, libro.getAutore());
                ps.setString(3, libro.getDescrizione());
                ps.setBigDecimal(4, libro.getPrezzo());
                ps.setString(5, libro.getIsbn());
                ps.setString(6, libro.getImmagine());
                ps.setInt(7, libro.getDisponibilita());
                ps.setInt(8, libro.getCopieVendute());
                ps.setDate(9, libro.getDataUscita());
                ps.setBoolean(10, libro.isAttivo());
                ps.setBoolean(11, libro.isConsigliatoStaff());
                ps.setBigDecimal(12, libro.getPrezzoScontato());
                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Versione vecchia commentata del metodo update
//    public boolean update(Libro libro) {
//        String sql = "UPDATE Libro SET titolo=?, autore=?, prezzo=?, disponibilita=? WHERE id_libro=?";
//        try (Connection con = DBConnection.getConnection();
//             PreparedStatement ps = con.prepareStatement(sql)) {
//            ps.setString(1, libro.getTitolo());
//            ps.setString(2, libro.getAutore());
//            ps.setBigDecimal(3, libro.getPrezzo());
//            ps.setInt(4, libro.getDisponibilita());
//            ps.setInt(5, libro.getIdLibro());
//            return ps.executeUpdate() > 0;
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return false;
//    }

    public boolean update(Libro libro) {
        boolean aggiornaImmagine = libro.getImmagine() != null && !libro.getImmagine().isEmpty();
        String sql;

        if (aggiornaImmagine) {
            sql = "UPDATE Libro SET titolo=?, autore=?, prezzo=?, disponibilita=?, data_uscita=?, immagine=?, consigliato_staff=?, prezzo_scontato=? WHERE id_libro=?";
        } else {
            sql = "UPDATE Libro SET titolo=?, autore=?, prezzo=?, disponibilita=?, data_uscita=?, consigliato_staff=?, prezzo_scontato=? WHERE id_libro=?";
        }

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, libro.getTitolo());
            ps.setString(2, libro.getAutore());
            ps.setBigDecimal(3, libro.getPrezzo());
            ps.setInt(4, libro.getDisponibilita());
            ps.setDate(5, libro.getDataUscita()); // <-- aggiunto

            if (aggiornaImmagine) {
                ps.setString(6, libro.getImmagine());
                ps.setBoolean(7, libro.isConsigliatoStaff());
                ps.setBigDecimal(8, libro.getPrezzoScontato());
                ps.setInt(9, libro.getIdLibro());
            } else {
                ps.setBoolean(6, libro.isConsigliatoStaff());
                ps.setBigDecimal(7, libro.getPrezzoScontato());
                ps.setInt(8, libro.getIdLibro());
            }

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }


    // Eliminazione del libro con gestione transazioni
    public boolean delete(int idLibro) {
        String deleteLibroGenere = "DELETE FROM Libro_Genere WHERE id_libro = ?";
        String deleteCarrelloDettaglio = "DELETE FROM Carrello_Dettaglio WHERE id_libro = ?";
        String deleteDettaglioOrdine = "DELETE FROM DettaglioOrdine WHERE id_libro = ?";
        String deleteLibro = "DELETE FROM Libro WHERE id_libro = ?";

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false); // Avvio transazione

            try (PreparedStatement ps1 = con.prepareStatement(deleteLibroGenere);
                 PreparedStatement ps2 = con.prepareStatement(deleteCarrelloDettaglio);
                 PreparedStatement ps3 = con.prepareStatement(deleteDettaglioOrdine);
                 PreparedStatement ps4 = con.prepareStatement(deleteLibro)) {

                ps1.setInt(1, idLibro);
                ps1.executeUpdate();

                ps2.setInt(1, idLibro);
                ps2.executeUpdate();

                ps3.setInt(1, idLibro);
                ps3.executeUpdate();

                ps4.setInt(1, idLibro);
                int rows = ps4.executeUpdate();

                con.commit(); // Confermo transazione
                return rows > 0;

            } catch (SQLException e) {
                con.rollback();
                e.printStackTrace();
            } finally {
                con.setAutoCommit(true);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Recupera i generi associati a un libro
    public List<String> getGeneriLibro(int idLibro) {
        List<String> generi = new ArrayList<>();
        String sql = """
        SELECT g.nome_genere
        FROM Genere g
        JOIN Libro_Genere lg ON g.id_genere = lg.id_genere
        WHERE lg.id_libro = ?
    """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idLibro);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    generi.add(rs.getString("nome_genere"));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return generi;
    }

    // Filtra e ordina la lista dei libri
    public List<Libro> filtraELOrdina(List<Libro> libri, String[] prezzi, String[] generiSelezionati, String ordina) {
        return libri.stream().filter(libro -> {
            boolean matchPrezzo = (prezzi == null || Arrays.asList(prezzi).contains("any"));
            if (!matchPrezzo) {
                BigDecimal prezzo = libro.getPrezzo() != null ? libro.getPrezzo() : BigDecimal.ZERO;
                for (String p : prezzi) {
                    switch (p) {
                        case "0": if (prezzo.compareTo(BigDecimal.ZERO) == 0) matchPrezzo = true; break;
                        case "5": if (prezzo.compareTo(BigDecimal.valueOf(5)) < 0) matchPrezzo = true; break;
                        case "5-10": if (prezzo.compareTo(BigDecimal.valueOf(5)) >= 0 && prezzo.compareTo(BigDecimal.valueOf(10)) <= 0) matchPrezzo = true; break;
                        case "10-20": if (prezzo.compareTo(BigDecimal.valueOf(10)) >= 0 && prezzo.compareTo(BigDecimal.valueOf(20)) <= 0) matchPrezzo = true; break;
                        case "20-40": if (prezzo.compareTo(BigDecimal.valueOf(20)) >= 0 && prezzo.compareTo(BigDecimal.valueOf(40)) <= 0) matchPrezzo = true; break;
                        case ">40": if (prezzo.compareTo(BigDecimal.valueOf(40)) > 0) matchPrezzo = true; break;
                    }
                }
            }
            if (!matchPrezzo) return false;

            if (generiSelezionati == null || Arrays.asList(generiSelezionati).contains("Tutti")) return true;
            List<String> generiLibro = getGeneriLibro(libro.getIdLibro());
            for (String g : generiSelezionati) {
                if (generiLibro.contains(g)) return true;
            }
            return false;

        }).sorted((l1, l2) -> {
            if ("a-z".equalsIgnoreCase(ordina)) return l1.getTitolo().compareToIgnoreCase(l2.getTitolo());
            else if ("z-a".equalsIgnoreCase(ordina)) return l2.getTitolo().compareToIgnoreCase(l1.getTitolo());
            return 0;
        }).collect(Collectors.toList());
    }

    // Inserisce un libro e restituisce l'ID generato
    public int insertAndReturnId(Libro libro) {
        String sql = """
        INSERT INTO Libro (titolo, autore, descrizione, prezzo, isbn, immagine,
                           disponibilita, copie_vendute, data_uscita, attivo, consigliato_staff, prezzo_scontato)
        VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
    """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, libro.getTitolo());
            ps.setString(2, libro.getAutore());
            ps.setString(3, libro.getDescrizione());
            ps.setBigDecimal(4, libro.getPrezzo());
            ps.setString(5, libro.getIsbn());
            ps.setString(6, libro.getImmagine());
            ps.setInt(7, libro.getDisponibilita());
            ps.setInt(8, libro.getCopieVendute());
            ps.setDate(9, libro.getDataUscita());
            ps.setBoolean(10, libro.isAttivo());
            ps.setBoolean(11, libro.isConsigliatoStaff());
            ps.setBigDecimal(12, libro.getPrezzoScontato());

            int rows = ps.executeUpdate();
            if (rows > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        return rs.getInt(1); // restituisce l'id_libro
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1; // errore
    }

    // Recupera i libri consigliati dallo staff
    public List<Libro> findConsigliatiDalloStaff() {
        List<Libro> libri = new ArrayList<>();
        String query = "SELECT * FROM Libro WHERE attivo = true AND consigliato_staff = true";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                libri.add(mappaLibro(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return libri;
    }

    // Metodo nel DAO per cercare solo titoli (autocomplete)
    public List<Libro> suggerimenti(String query, int limit) {
        List<Libro> suggerimenti = new ArrayList<>();

        // Query che cerca solo i libri attivi il cui titolo contiene la query
        String sql = "SELECT id_libro, titolo FROM Libro " +
                "WHERE attivo = true AND titolo LIKE ? LIMIT ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            // Aggiungo %query% per cercare in mezzo al titolo
            ps.setString(1, "%" + query + "%");
            ps.setInt(2, limit);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    // Creo un oggetto Libro con solo id e titolo
                    Libro libro = new Libro();
                    libro.setIdLibro(rs.getInt("id_libro"));
                    libro.setTitolo(rs.getString("titolo"));
                    suggerimenti.add(libro);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return suggerimenti;
    }

    // Recupera tutti i libri che hanno un prezzo scontato valido (prezzo_scontato < prezzo) (non la utilizzo)
    public List<Libro> findLibriInOfferta() {
        List<Libro> libri = new ArrayList<>();
        String query = "SELECT * FROM Libro WHERE attivo = true AND prezzo_scontato IS NOT NULL AND prezzo_scontato < prezzo";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                libri.add(mappaLibro(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return libri;
    }





}

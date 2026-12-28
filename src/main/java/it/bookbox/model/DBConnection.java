package it.bookbox.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import java.io.InputStream;

public class DBConnection {

    private static Connection connection;

    private DBConnection() {
    }

    private static Properties loadProperties() {

        Properties properties = new Properties();

        try (InputStream input = DBConnection.class
                .getClassLoader()
                .getResourceAsStream("db.properties")) {

            if (input == null) {
                System.err.println("ERRORE: db.properties NON TROVATO!");
                return null;
            }

            properties.load(input);
            System.out.println("File db.properties caricato correttamente!");

            return properties;

        } catch (Exception e) {
            System.err.println("ERRORE LETTURA PROPERTIES:");
            e.printStackTrace();
            return null;
        }
    }
    public static Connection getConnection() {

        try {
            if (connection == null || connection.isClosed()) {

                Properties properties = loadProperties();

                String url = properties.getProperty("db.url");
                String user = properties.getProperty("db.user");
                String password = properties.getProperty("db.password");

                Class.forName("com.mysql.cj.jdbc.Driver");

                connection = DriverManager.getConnection(url, user, password);

                System.out.println("CONNESSIONE MYSQL RIUSCITA!");
            }

        } catch (Exception e) {
            System.err.println("ERRORE CONNESSIONE MYSQL:");
            e.printStackTrace();
        }

        return connection;
    }

    public static void disconnect() {

        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                connection = null;
                System.out.println("Connessione chiusa.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
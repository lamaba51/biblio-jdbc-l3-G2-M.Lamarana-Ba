package sn.isi.biblio.config;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;


    public class DatabaseConnection {

        private static String URL;
        private static String USER;
        private static String PASSWORD;

        static {
            Properties props = new Properties();
            try (InputStream in = DatabaseConnection.class.getClassLoader().getResourceAsStream("db.properties")) {
                if (in == null) {
                    throw new RuntimeException("Fichier db.properties introuvable dans src/main/resources");
                }
                props.load(in);
                URL = props.getProperty("db.url");
                USER = props.getProperty("db.user");
                PASSWORD = props.getProperty("db.password");
            } catch (Exception e) {
                System.err.println("Erreur lors du chargement de db.properties");
                e.printStackTrace();
            }
        }

        public static Connection getConnection() throws SQLException {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        }
    }


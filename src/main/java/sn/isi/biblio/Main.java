package sn.isi.biblio;

import java.sql.Connection;
import sn.isi.biblio.config.DatabaseConnection;
import java.sql.ResultSet;
import java.sql.Statement;

    public class Main {
        public static void main(String[] args) {
            System.out.println("--- TEST DE CONNEXION JDBC ---");

            try (Connection cnx = DatabaseConnection.getConnection()) {
                System.out.println(" Connexion réussie à la base de données !");

                try (Statement stmt = cnx.createStatement();
                     ResultSet rs = stmt.executeQuery("SELECT * FROM category")) {

                    System.out.println("\nListe des catégories :");
                    while (rs.next()) {
                        System.out.println("- " + rs.getInt("id") + " : " + rs.getString("label"));
                    }
                }
            } catch (Exception e) {
                System.out.println(" Erreur :");
                e.printStackTrace();
            }
        }
    }


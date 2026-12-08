package sn.isi.biblio.config;

import java.sql.*;

public class DatabaseConnection {
    private static final String URL = "jdbc:postgresql://localhost:5432/biblio_l3";
    private static final String USER = "postgres";
    private static final String PASSWORD = "passer"; //  mot de passe

    public static Connection getConnection() {
        Connection cnx = null;
        try {
            cnx = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connexion réussie");
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return cnx;
    }
}
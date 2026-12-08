package sn.isi.biblio.dao;

import sn.isi.biblio.config.DatabaseConnection;
import sn.isi.biblio.exception.DaoException;
import java.sql.*;

public class LoanDaoImpl {

    public void borrow(int studentId, int bookId) {
        String stock = "UPDATE book SET available_copies = available_copies - 1 "
                + "WHERE id = ? AND available_copies > 0";
        String loan = "INSERT INTO loan (student_id, book_id, due_date) "
                + "VALUES (?, ?, CURRENT_DATE + 14)";

        try (Connection cnx = DatabaseConnection.getConnection()) {
            cnx.setAutoCommit(false);        // début de la transaction
            try {
                PreparedStatement p1 = cnx.prepareStatement(stock);
                p1.setInt(1, bookId);
                if (p1.executeUpdate() == 0) {
                    throw new DaoException("Aucun exemplaire disponible");
                }

                PreparedStatement p2 = cnx.prepareStatement(loan);
                p2.setInt(1, studentId);
                p2.setInt(2, bookId);
                p2.executeUpdate();

                cnx.commit();                // tout a réussi : on valide
                System.out.println("Emprunt enregistré");
            } catch (SQLException | DaoException e) {
                cnx.rollback();              // un problème : on annule tout
                throw e;
            }
        } catch (SQLException e) {
            throw new DaoException("Emprunt impossible : " + e.getMessage());
        }
    }
    private void checkStudent(Connection cnx, int studentId) throws SQLException {
        String sql = "SELECT COUNT(*) AS en_cours, "
                + "COUNT(*) FILTER (WHERE due_date < CURRENT_DATE) AS en_retard "
                + "FROM loan WHERE student_id = ? AND return_date IS NULL";
        PreparedStatement pstm = cnx.prepareStatement(sql);
        pstm.setInt(1, studentId);
        ResultSet rs = pstm.executeQuery();
        rs.next();
        if (rs.getInt("en_cours") >= 3) {
            throw new DaoException("Refusé : 3 emprunts déjà en cours");
        }
        if (rs.getInt("en_retard") > 0) {
            throw new DaoException("Refusé : un emprunt est en retard");
        }
    }
}
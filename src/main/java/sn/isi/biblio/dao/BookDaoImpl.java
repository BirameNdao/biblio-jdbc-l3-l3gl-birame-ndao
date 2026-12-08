package sn.isi.biblio.dao;

import sn.isi.biblio.config.DatabaseConnection;
import sn.isi.biblio.exception.DaoException;
import sn.isi.biblio.model.Book;
import java.sql.*;

public class BookDaoImpl {

    public void save(Book book) {
        String sql = "INSERT INTO book (isbn, title, publication_year, publisher, page_count, "
                + "total_copies, available_copies, category_id, author_id) "
                + "VALUES (?,?,?,?,?,?,?,?,?)";
        try (Connection cnx = DatabaseConnection.getConnection()) {
            PreparedStatement pstm = cnx.prepareStatement(sql);
            pstm.setString(1, book.getIsbn());
            pstm.setString(2, book.getTitle());
            pstm.setInt(3, book.getPublicationYear());
            pstm.setString(4, book.getPublisher());
            pstm.setInt(5, book.getPageCount());
            pstm.setInt(6, book.getTotalCopies());
            pstm.setInt(7, book.getTotalCopies()); // au début, tout est disponible
            pstm.setInt(8, book.getCategory().getId());
            pstm.setInt(9, book.getAuthor().getId());
            pstm.executeUpdate();
        } catch (SQLException e) {
            throw new DaoException("Ajout impossible : " + e.getMessage());
        }
    }

    public void list() {
        String sql = "SELECT b.id, b.title, a.last_name, c.label, b.available_copies, b.total_copies "
                + "FROM book b "
                + "JOIN author a ON a.id = b.author_id "
                + "JOIN category c ON c.id = b.category_id";
        try (Connection cnx = DatabaseConnection.getConnection()) {
            PreparedStatement pstm = cnx.prepareStatement(sql);
            ResultSet rs = pstm.executeQuery();
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " - " + rs.getString("title")
                        + " | " + rs.getString("last_name")
                        + " | " + rs.getString("label")
                        + " | " + rs.getInt("available_copies") + "/" + rs.getInt("total_copies"));
            }
        } catch (SQLException e) {
            throw new DaoException("Liste impossible : " + e.getMessage());
        }
    }

    public void search(String word) {
        String sql = "SELECT b.id, b.title, a.last_name, c.label, b.available_copies, b.total_copies "
                + "FROM book b "
                + "JOIN author a ON a.id = b.author_id "
                + "JOIN category c ON c.id = b.category_id "
                + "WHERE b.title ILIKE ? OR b.isbn ILIKE ? OR a.last_name ILIKE ? OR c.label ILIKE ?";
        try (Connection cnx = DatabaseConnection.getConnection()) {
            PreparedStatement pstm = cnx.prepareStatement(sql);
            for (int i = 1; i <= 4; i++) {
                pstm.setString(i, "%" + word + "%");
            }
            ResultSet rs = pstm.executeQuery();
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " - " + rs.getString("title")
                        + " | " + rs.getString("last_name")
                        + " | " + rs.getString("label")
                        + " | " + rs.getInt("available_copies") + "/" + rs.getInt("total_copies"));
            }
        } catch (SQLException e) {
            throw new DaoException("Recherche impossible : " + e.getMessage());
        }
    }
}
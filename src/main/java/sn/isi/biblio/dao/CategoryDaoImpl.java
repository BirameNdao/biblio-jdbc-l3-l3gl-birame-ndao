package sn.isi.biblio.dao;

import sn.isi.biblio.config.DatabaseConnection;
import sn.isi.biblio.exception.DaoException;
import sn.isi.biblio.model.Category;
import java.sql.*;

public class CategoryDaoImpl {

    // ajouter une catégorie
    public void save(Category category) {
        String sql = "INSERT INTO category (label) VALUES (?)";
        try (Connection cnx = DatabaseConnection.getConnection()) {
            PreparedStatement pstm = cnx.prepareStatement(sql);
            pstm.setString(1, category.getLabel());
            pstm.executeUpdate();
        } catch (SQLException e) {
            throw new DaoException("Ajout impossible : ce libellé existe peut-être déjà");
        }
    }

    // afficher les catégories
//    public void list() {
//        String sql = "SELECT * FROM category";
//        try (Connection cnx = DatabaseConnection.getConnection()) {
//            PreparedStatement pstm = cnx.prepareStatement(sql);
//            ResultSet rs = pstm.executeQuery();
//            while (rs.next()) {
//                System.out.println(rs.getInt("id") + " - " + rs.getString("label"));
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//    }

    // afficher les catégories avec leur nombre de livres
    public void list() {
        String sql = "SELECT c.id, c.label, COUNT(b.id) AS total " +
                "FROM category c LEFT JOIN book b ON b.category_id = c.id " +
                "GROUP BY c.id, c.label ORDER BY c.id";
        try (Connection cnx = DatabaseConnection.getConnection()) {
            PreparedStatement pstm = cnx.prepareStatement(sql);
            ResultSet rs = pstm.executeQuery();
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " - " + rs.getString("label")
                        + " (" + rs.getInt("total") + " livres)");
            }
        } catch (SQLException e) {
            throw new DaoException("Liste impossible");
        }
    }

    // modifier le libellé
    public void update(int id, String label) {
        String sql = "UPDATE category SET label = ? WHERE id = ?";
        try (Connection cnx = DatabaseConnection.getConnection()) {
            PreparedStatement pstm = cnx.prepareStatement(sql);
            pstm.setString(1, label);
            pstm.setInt(2, id);
            pstm.executeUpdate();
        } catch (SQLException e) {
            throw new DaoException("Modification impossible");
        }
    }

    // supprimer
    public void delete(int id) {
        String sql = "DELETE FROM category WHERE id = ?";
        try (Connection cnx = DatabaseConnection.getConnection()) {
            PreparedStatement pstm = cnx.prepareStatement(sql);
            pstm.setInt(1, id);
            pstm.executeUpdate();
        } catch (SQLException e) {
            throw new DaoException("Suppression impossible : cette catégorie contient encore des livres");
        }
    }
}
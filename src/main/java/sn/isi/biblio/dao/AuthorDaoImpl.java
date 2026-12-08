package sn.isi.biblio.dao;

import sn.isi.biblio.config.DatabaseConnection;
import sn.isi.biblio.model.Author;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AuthorDaoImpl {

    // Ajouter un auteur
    public void save (Author author){

        String sql = "INSERT INTO Author (last_name, first_name, nationality) VALUES (?,?,?)";

        try(Connection cnx = DatabaseConnection.getConnection()) {
            PreparedStatement pstm = cnx.prepareStatement(sql);
            pstm.setString(1, author.getFirstName());
            pstm.setString(2, author.getLastName());
            pstm.setString(3, author.getNationality());
            pstm.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void AfficherLesAuteurs (){
        String sql = "SELECT * FROM Author";

        try (Connection cnx = DatabaseConnection.getConnection()){
            PreparedStatement pstm = cnx.prepareStatement(sql);
            ResultSet rx = pstm.executeQuery();

            while (rx.next()){
                System.out.println(rx.getInt("id") + " - "
                        + rx.getString("first_name") + " "
                        + rx.getString("last_name") + " ("
                        + rx.getString("nationality") + ")");

            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void update(Author author) {

        String sql = "UPDATE author SET first_name=? , last_name=? ,nationality=? WHERE id=?";

        try (Connection cnx = DatabaseConnection.getConnection()){
        PreparedStatement pstm = cnx.prepareStatement(sql);
        pstm.setString(2,author.getFirstName());
        pstm.setString(1,author.getLastName());
        pstm.setString(3,author.getNationality());
        pstm.setInt(4,author.getId());
        pstm.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void delete(int id){
        String sql = "DELETE FROM author WHERE id=?";
        try (Connection cnx = DatabaseConnection.getConnection()){
            PreparedStatement pstm = cnx.prepareStatement(sql);
            pstm.setInt(1,id);
            pstm.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}

package sn.isi.biblio.dao;

import sn.isi.biblio.config.DatabaseConnection;
import sn.isi.biblio.model.Student;

import javax.xml.crypto.Data;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentDaoImpl {

    // ajout
    public void save(Student student){
        String sql = "INSERT INTO Student (student_number, last_name, first_name, email, program, level) VALUES (?,?,?,?,?,?)";
        try (Connection cnx = DatabaseConnection.getConnection()){
            PreparedStatement pstm = cnx.prepareStatement(sql);
            pstm.setString(1, student.getStudentNumber());
            pstm.setString(2, student.getLastName());
            pstm.setString(3, student.getFirstName());
            pstm.setString(4, student.getEmail());
            pstm.setString(5, student.getProgram());
            pstm.setString(6, student.getLevel());
            pstm.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    //afficher
    public void list(){
        String sql = "SELECT * FROM Student";
        try(Connection cnx = DatabaseConnection.getConnection()) {
            PreparedStatement pstm = cnx.prepareStatement(sql);
            ResultSet rx =  pstm.executeQuery();

            while (rx.next()){
                System.out.println(
                        rx.getInt("id") + " - "
                        + rx.getString("student_number") + " - "
                        + rx.getString("last_name") + " - "
                        + rx.getString("first_name") + " - "
                        + rx.getString("email") + " - "
                        + rx.getString("program") + " - "
                        + rx.getString("level")
                );
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // update
    public void update( Student student){
        String sql = "UPDATE student SET student_number=?, last_name=?, first_name=?, email=?, program=?, level=? WHERE id=?";

        try (Connection cnx = DatabaseConnection.getConnection()){
            PreparedStatement pstm = cnx.prepareStatement(sql);
            pstm.setString(1, student.getStudentNumber());
            pstm.setString(2, student.getLastName());
            pstm.setString(3, student.getFirstName());
            pstm.setString(4, student.getEmail());
            pstm.setString(5, student.getProgram());
            pstm.setString(6, student.getLevel());
            pstm.setInt(7,student.getId());
            pstm.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    //delete
    public void delete(int id){
        String sql = "DELETE FROM student WHERE id=?";
        try (Connection cnx = DatabaseConnection.getConnection()){
            PreparedStatement pstm = cnx.prepareStatement(sql);
            pstm.setInt(1,id);
            pstm.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}

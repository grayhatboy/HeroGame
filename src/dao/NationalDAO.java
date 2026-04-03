package dao;

import entity.National;
import db.DBConnection;

import java.sql.*;

public class NationalDAO {

    // INSERT NATIONAL
    public void insertNational(National n) {
        String sql = "INSERT INTO National(NationalName) VALUES (?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, n.getNationalName());
            ps.executeUpdate();

            System.out.println("Insert National thành công!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE NATIONAL
    public void deleteNational(int id) {
        String sql = "DELETE FROM National WHERE NationalId = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("Delete National thành công!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
package dao;

import entity.Player;
import db.DBConnection;

import java.sql.*;

public class PlayerDAO {

    // INSERT
    public void insertPlayer(Player p) {
        String sql = "INSERT INTO Player(NationalId, PlayerName, HighScore, Level) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, p.getNationalId());
            ps.setString(2, p.getPlayerName());
            ps.setInt(3, p.getHighScore());
            ps.setInt(4, p.getLevel());

            ps.executeUpdate();
            System.out.println("Insert thành công!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void deletePlayer(int id) {
        String sql = "DELETE FROM Player WHERE PlayerId = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Delete thành công!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DISPLAY ALL
    public void displayAll() {
        String sql = "SELECT * FROM Player";

        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(
                        rs.getInt("PlayerId") + " | " +
                                rs.getString("PlayerName") + " | " +
                                rs.getInt("HighScore") + " | " +
                                rs.getInt("Level")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // FIND BY NAME
    public void findByName(String name) {
        String sql = "SELECT * FROM Player WHERE PlayerName LIKE ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + name + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(
                        rs.getString("PlayerName") + " | " +
                                rs.getInt("HighScore")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // TOP 10
    public void displayTop10() {
        String sql = "SELECT * FROM Player ORDER BY HighScore DESC LIMIT 10";

        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(
                        rs.getString("PlayerName") + " | " +
                                rs.getInt("HighScore")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
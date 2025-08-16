package DAO;

import MODEL.Player;
import DB.DbConnection;

import java.sql.*;

public class PlayerDAO {

    public void insertPlayer(Player player) {
        try (Connection conn = DbConnection.getConnection()) {
            String sql = "INSERT INTO Player(PlayerName, HighScore, Level, NationalId) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, player.getPlayerName());
            stmt.setInt(2, player.getHighScore());
            stmt.setInt(3, player.getLevel());
            stmt.setInt(4, player.getNationalId());

            stmt.executeUpdate();
            System.out.println("✅ Player inserted successfully.");

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("❌ Failed to insert player: NationalId " + player.getNationalId() + " does not exist.");
        } catch (Exception e) {
            System.out.println("❌ Error inserting player: " + e.getMessage());
        }
    }

    public void deletePlayer(int playerId) {
        try (Connection conn = DbConnection.getConnection()) {
            String sql = "DELETE FROM Player WHERE PlayerId = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, playerId);
            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ Player deleted successfully.");
            } else {
                System.out.println("⚠️ PlayerId not found.");
            }
        } catch (Exception e) {
            System.out.println("❌ Error deleting player: " + e.getMessage());
        }
    }

    public void displayAll() {
        try (Connection conn = DbConnection.getConnection()) {
            String sql = "SELECT PlayerId, PlayerName, HighScore, Level, NationalName " +
                    "FROM Player INNER JOIN National ON Player.NationalId = National.NationalId";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            System.out.println("PlayerId | PlayerName | HighScore | Level | National");
            while (rs.next()) {
                System.out.printf("%d | %s | %d | %d | %s%n",
                        rs.getInt("PlayerId"),
                        rs.getString("PlayerName"),
                        rs.getInt("HighScore"),
                        rs.getInt("Level"),
                        rs.getString("NationalName"));
            }
        } catch (Exception e) {
            System.out.println("❌ Error displaying players: " + e.getMessage());
        }
    }

    public void searchByName(String name) {
        try (Connection conn = DbConnection.getConnection()) {
            String sql = "SELECT * FROM Player WHERE PlayerName LIKE ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, "%" + name + "%");
            ResultSet rs = stmt.executeQuery();
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.printf("Found: %s (Score: %d)%n", rs.getString("PlayerName"), rs.getInt("HighScore"));
            }
            if (!found) {
                System.out.println("❌ No players found with that name.");
            }
        } catch (Exception e) {
            System.out.println("❌ Error searching player: " + e.getMessage());
        }
    }

    public void displayTop10() {
        try (Connection conn = DbConnection.getConnection()) {
            String sql = "SELECT PlayerName, HighScore FROM Player ORDER BY HighScore DESC LIMIT 10";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            System.out.println("Top 10 High Score Players:");
            int i = 1;
            while (rs.next()) {
                System.out.printf("%d. %s - %d%n", i++, rs.getString("PlayerName"), rs.getInt("HighScore"));
            }
        } catch (Exception e) {
            System.out.println("❌ Error showing top 10: " + e.getMessage());
        }
    }
}
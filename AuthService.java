package fms;

import java.sql.*;

public class AuthService {

    public static boolean signup(String username, String password, String role) {
        try (Connection conn = DBConnection.getConnection()) {
            String checkSql = "SELECT * FROM users WHERE username = ?";
            PreparedStatement checkStmt = conn.prepareStatement(checkSql);
            checkStmt.setString(1, username);
            ResultSet rs = checkStmt.executeQuery();
            if (rs.next()) {
                System.out.println("❌ Username already exists.");
                return false;
            }

            String sql = "INSERT INTO users (username, password, role) VALUES (?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);
            stmt.setString(2, password);
            stmt.setString(3, role);
            int rowsInserted = stmt.executeUpdate();
            return rowsInserted > 0;
        } catch (SQLException e) {
            System.out.println("❌ Error during signup: " + e.getMessage());
            return false;
        }
    }

    // Login method for both admin and passenger
    public static User login(String username, String password) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                int user_id = rs.getInt("user_id");
                String role = rs.getString("role");
                return new User(user_id, username, password, role);
            } else {
                System.out.println("❌ Login failed: Invalid username or password.");
                return null;
            }
        } catch (SQLException e) {
            System.out.println("❌ Error during login: " + e.getMessage());
            return null;
        }
    }
}

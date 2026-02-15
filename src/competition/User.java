package competition;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Represents a user in the system for authentication.
 */
public class User {

    private int userID;
    private String username;
    private String role; // Admin or Player
    private Integer competitorID; // Can be null for admin

    //constructor
    public User(int userID, String username, String role, Integer competitorID) {
        this.userID = userID;
        this.username = username;
        this.role = role;
        this.competitorID = competitorID;
    }

    // Getters
    public int getUserID() {
        return userID;
    }

    public String getUsername() {
        return username;
    }

    public String getRole() {
        return role;
    }

    public Integer getCompetitorID() {
        return competitorID;
    }

    /**
     * Attempts to login a user.
     */
    public static User login(String username, String password) throws SQLException {
        String sql = "SELECT * FROM Users WHERE username = ? AND password_hash = ?";
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            pstmt.setString(2, password);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new User(
                            rs.getInt("userID"),
                            rs.getString("username"),
                            rs.getString("role"),
                            (Integer) rs.getObject("competitorID")
                    );
                }
            }
        }
        return null;
    }

    /**
     * Registers a new player user.
     */
    public static void register(String username, String password, int competitorID) throws SQLException {
        String sql = "INSERT INTO Users (username, password_hash, role, competitorID) VALUES (?, ?, 'Player', ?)";
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            pstmt.setString(2, password);
            pstmt.setInt(3, competitorID);
            pstmt.executeUpdate();
        }
    }
}

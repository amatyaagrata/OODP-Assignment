package competition;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a quiz question.
 */
public class Question {
    private int id;
    private String text;
    private String[] options; // 4 options
    private char correctAnswer; // A, B, C, or D
    private String level; // Beginner, Intermediate, Advanced
    private String category;

    public Question(int id, String text, String[] options, char correctAnswer, String level, String category) {
        this.id = id;
        this.text = text;
        this.options = options;
        this.correctAnswer = correctAnswer;
        this.level = level;
        this.category = category;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public String getText() {
        return text;
    }

    public String[] getOptions() {
        return options;
    }

    public char getCorrectAnswer() {
        return correctAnswer;
    }

    public String getLevel() {
        return level;
    }

    public String getCategory() {
        return category;
    }

    /**
     * Loads all questions from the database.
     * 
     * @return List of all questions.
     * @throws SQLException
     */
    public static List<Question> loadAll() throws SQLException {
        List<Question> questions = new ArrayList<>();
        String sql = "SELECT * FROM Questions";
        try (Connection conn = DatabaseHelper.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql);
                ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                String[] opts = {
                        rs.getString("optionA"), rs.getString("optionB"), rs.getString("optionC"),
                        rs.getString("optionD")
                };
                questions.add(new Question(
                        rs.getInt("questionID"),
                        rs.getString("questionText"),
                        opts,
                        rs.getString("correctAnswer").charAt(0),
                        rs.getString("level"),
                        rs.getString("category")));
            }
        }
        return questions;
    }

    /**
     * Loads questions of a specific level from the database.
     * 
     * @param level
     * @return List of questions.
     * @throws SQLException
     */
    public static List<Question> loadByLevel(String level) throws SQLException {
        List<Question> questions = new ArrayList<>();
        String sql = "SELECT * FROM Questions WHERE level = ?";
        try (Connection conn = DatabaseHelper.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, level);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    String[] opts = {
                            rs.getString("optionA"), rs.getString("optionB"), rs.getString("optionC"),
                            rs.getString("optionD")
                    };
                    questions.add(new Question(
                            rs.getInt("questionID"),
                            rs.getString("questionText"),
                            opts,
                            rs.getString("correctAnswer").charAt(0),
                            rs.getString("level"),
                            rs.getString("category")));
                }
            }
        }
        return questions;
    }

    /**
     * Saves a new question to the database.
     * 
     * @throws SQLException
     */
    public void saveToDB() throws SQLException {
        String sql = "INSERT INTO Questions (questionText, optionA, optionB, optionC, optionD, correctAnswer, level, category) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseHelper.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, text);
            pstmt.setString(2, options[0]);
            pstmt.setString(3, options[1]);
            pstmt.setString(4, options[2]);
            pstmt.setString(5, options[3]);
            pstmt.setString(6, String.valueOf(correctAnswer));
            pstmt.setString(7, level);
            pstmt.setString(8, category);
            pstmt.executeUpdate();
        }
    }

    /**
     * Deletes a question from the database.
     * 
     * @param id The question ID to delete.
     * @throws SQLException
     */
    public static void deleteById(int id) throws SQLException {
        String sql = "DELETE FROM Questions WHERE questionID = ?";
        try (Connection conn = DatabaseHelper.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
    }
}

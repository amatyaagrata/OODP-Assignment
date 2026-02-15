package competition;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Arrays;

/**
 * Represents a competitor in the competition.
 */
public class Competitor {
    private int competitorID;
    private Name competitorName;
    private String level; // Beginner, Intermediate, Advanced
    private int age; // Extra attribute
    private String country;
    private int[] scores;

    /**
     * Constructor for Competitor.
     * 
     * @param id
     * @param name
     * @param level
     * @param age
     * @param country
     * @param scores
     */
    public Competitor(int id, Name name, String level, int age, String country, int[] scores) {
        this.competitorID = id;
        this.competitorName = name;
        this.level = level;
        this.age = age;
        this.country = country;
        this.scores = scores;
    }

    // Getters and Setters
    public int getCompetitorID() {
        return competitorID;
    }

    public void setCompetitorID(int id) {
        this.competitorID = id;
    }

    public Name getCompetitorName() {
        return competitorName;
    }

    public void setCompetitorName(Name name) {
        this.competitorName = name;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int[] getScoreArray() {
        return scores;
    }

    public void setScoreArray(int[] scores) {
        this.scores = scores;
    }

    /**
     * Calculates the overall score.
     * Logic: Average of scores, disregarding the highest and lowest scores.
     * 
     * @return Overall score.
     */
    public double getOverallScore() {
        if (scores == null || scores.length < 3) {
            return 0;
        }

        int sum = 0;
        int min = scores[0];
        int max = scores[0];

        for (int score : scores) {
            sum += score;
            if (score < min)
                min = score;
            if (score > max)
                max = score;
        }

        double adjustedSum = sum - min - max;
        return adjustedSum / (scores.length - 2);
    }

    /**
     * Saves the current competitor to the MySQL database.
     * 
     * @throws SQLException
     */
    public void saveToDB() throws SQLException {
        String sql = "INSERT INTO Competitors (competitorID, first_name, middle_name, last_name, level, age, country, score1, score2, score3, score4, score5) "
                +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) " +
                "ON DUPLICATE KEY UPDATE first_name=?, middle_name=?, last_name=?, level=?, age=?, country=?, score1=?, score2=?, score3=?, score4=?, score5=?";

        try (Connection conn = DatabaseHelper.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, competitorID);
            pstmt.setString(2, competitorName.getFirstName());
            pstmt.setString(3, competitorName.getMiddleName());
            pstmt.setString(4, competitorName.getLastName());
            pstmt.setString(5, level);
            pstmt.setInt(6, age);
            pstmt.setString(7, country);
            pstmt.setInt(8, scores[0]);
            pstmt.setInt(9, scores[1]);
            pstmt.setInt(10, scores[2]);
            pstmt.setInt(11, scores[3]);
            pstmt.setInt(12, scores[4]);

            // For Update
            pstmt.setString(13, competitorName.getFirstName());
            pstmt.setString(14, competitorName.getMiddleName());
            pstmt.setString(15, competitorName.getLastName());
            pstmt.setString(16, level);
            pstmt.setInt(17, age);
            pstmt.setString(18, country);
            pstmt.setInt(19, scores[0]);
            pstmt.setInt(20, scores[1]);
            pstmt.setInt(21, scores[2]);
            pstmt.setInt(22, scores[3]);
            pstmt.setInt(23, scores[4]);

            pstmt.executeUpdate();
        }
    }

    /**
     * Loads a competitor from the database by ID.
     * 
     * @param id The competitor ID.
     * @return Competitor object or null if not found.
     * @throws SQLException
     */
    public static Competitor loadFromDB(int id) throws SQLException {
        String sql = "SELECT * FROM Competitors WHERE competitorID = ?";
        try (Connection conn = DatabaseHelper.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Name name = new Name(rs.getString("first_name"), rs.getString("middle_name"),
                            rs.getString("last_name"));
                    int[] scores = {
                            rs.getInt("score1"), rs.getInt("score2"), rs.getInt("score3"), rs.getInt("score4"),
                            rs.getInt("score5")
                    };
                    return new Competitor(rs.getInt("competitorID"), name, rs.getString("level"), rs.getInt("age"),
                            rs.getString("country"), scores);
                }
            }
        }
        return null;
    }

    /**
     * Returns full details of the competitor.
     * Format: Competitor number 100, name Keith John Talbot, country UK.
     * Keith is a Novice aged 21 and has an overall score of 5.0.
     * 
     * @return Full details string.
     */
    public String getFullDetails() {
        return "Competitor number " + competitorID + ", name " + competitorName.getFullName() + ", country " + country
                + ".\n" +
                competitorName.getFirstName() + " is a " + level + " aged " + age + " and has an overall score of "
                + String.format("%.1f", getOverallScore()) + ".";
    }

    /**
     * Returns short details of the competitor.
     * Format: CN 100 (KJT) has overall score 5.0.
     * 
     * @return Short details string.
     */
    public String getShortDetails() {
        return "CN " + competitorID + " (" + competitorName.getInitials() + ") has overall score "
                + String.format("%.1f", getOverallScore()) + ".";
    }
}

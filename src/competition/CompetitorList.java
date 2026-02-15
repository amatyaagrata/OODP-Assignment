package competition;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

/**
 * The CompetitorList class represents a collection of Competitor objects.
 * It provides methods to manage the list, calculate statistical summaries,
 * and interact with the database.
 * 
 * @author Agrata Amatya
 * @version 1.0
 */
public class CompetitorList {
    /** The list of competitors managed by this object. */
    private ArrayList<Competitor> competitors;

    /**
     * Constructs an empty CompetitorList.
     */
    public CompetitorList() {
        this.competitors = new ArrayList<>();
    }

    /**
     * Adds a competitor to the list.
     * 
     * @param c The Competitor object to be added.
     */
    public void addCompetitor(Competitor c) {
        competitors.add(c);
    }

    /**
     * Returns the list of competitors.
     * 
     * @return An ArrayList of Competitor objects.
     */
    public ArrayList<Competitor> getCompetitors() {
        return competitors;
    }

    /**
     * Identifies the competitor with the highest overall score.
     * In case of a tie, the first one found is returned.
     * 
     * @return The Competitor with the highest overall score, or null if the list is
     *         empty.
     */
    public Competitor getTopPerformer() {
        if (competitors.isEmpty())
            return null;
        return Collections.max(competitors, Comparator.comparingDouble(Competitor::getOverallScore));
    }

    /**
     * Generates a frequency report of all individual scores received by all
     * competitors.
     * 
     * @return A map where the key is the score value and the value is its frequency
     *         count.
     */
    public Map<Integer, Integer> getScoreFrequencies() {
        Map<Integer, Integer> frequencies = new HashMap<>();
        for (Competitor c : competitors) {
            for (int score : c.getScoreArray()) {
                frequencies.put(score, frequencies.getOrDefault(score, 0) + 1);
            }
        }
        return frequencies;
    }

    /**
     * Returns the total count of competitors in the list.
     * 
     * @return The size of the competitor list.
     */
    public int getTotalCompetitors() {
        return competitors.size();
    }

    /**
     * Loads all competitors from the MySQL database.
     * This method retrieves IDs from the database and uses Competitor.loadFromDB to
     * populate the list.
     * 
     * @throws java.sql.SQLException If a database access error occurs.
     */
    public void loadAllFromDB() throws java.sql.SQLException {
        String sql = "SELECT competitorID FROM Competitors";
        try (java.sql.Connection conn = DatabaseHelper.getConnection();
                java.sql.PreparedStatement pstmt = conn.prepareStatement(sql);
                java.sql.ResultSet rs = pstmt.executeQuery()) {

            competitors.clear();
            while (rs.next()) {
                competitors.add(Competitor.loadFromDB(rs.getInt("competitorID")));
            }
        }
    }

    /**
     * Searches for a competitor by their unique ID.
     * 
     * @param id The unique ID of the competitor.
     * @return The matching Competitor object, or null if not found.
     */
    public Competitor findById(int id) {
        for (Competitor c : competitors) {
            if (c.getCompetitorID() == id)
                return c;
        }
        return null;
    }

    /**
     * Generates a formatted string representing a table of all competitors.
     * 
     * @return A multi-line string containing the report table.
     */
    public String getCompetitorTableReport() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%-5s %-20s %-15s %-20s %-10s\n", "ID", "Name", "Level", "Scores", "Overall"));
        sb.append("--------------------------------------------------------------------------------\n");
        for (Competitor c : competitors) {
            StringBuilder scoresStr = new StringBuilder();
            for (int s : c.getScoreArray())
                scoresStr.append(s).append(" ");

            sb.append(String.format("%-5d %-20s %-15s %-20s %-10.1f\n",
                    c.getCompetitorID(),
                    c.getCompetitorName().getFullName(),
                    c.getLevel(),
                    scoresStr.toString().trim(),
                    c.getOverallScore()));
        }
        return sb.toString();
    }
}

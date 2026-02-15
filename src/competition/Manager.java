package competition;

import java.sql.SQLException;
import java.util.Map;
import java.util.Scanner;

/**
 * Controller class to manage application workflows and reports.
 */
public class Manager {
    private CompetitorList competitorList;

    public Manager() {
        this.competitorList = new CompetitorList();
    }

    public CompetitorList getCompetitorList() {
        return competitorList;
    }

    /**
     * Initializes the application by loading data from the database.
     */
    public void initialize() {
        try {
            competitorList.loadAllFromDB();
            System.out.println("Data loaded successfully from database. Total competitors: "
                    + competitorList.getTotalCompetitors());
        } catch (SQLException e) {
            System.err.println("Error connecting to database: " + e.getMessage());
            System.out.println("Falling back to sample data for demonstration.");
            loadSampleData();
        }
    }

    private void loadSampleData() {
        competitorList.addCompetitor(
                new Competitor(200, new Name("Alice", "Green"), "Beginner", 19, "UK", new int[] { 4, 3, 5, 2, 4 }));
        competitorList.addCompetitor(
                new Competitor(201, new Name("Bob", "Brown"), "Intermediate", 20, "USA", new int[] { 3, 4, 4, 5, 4 }));
        competitorList.addCompetitor(
                new Competitor(202, new Name("Carol", "White"), "Advanced", 22, "Canada", new int[] { 5, 5, 4, 4, 5 }));
        competitorList.addCompetitor(
                new Competitor(203, new Name("David", "Black"), "Advanced", 21, "UK", new int[] { 4, 4, 5, 5, 4 }));
    }

    /**
     * Prints the comprehensive report.
     */
    public void displayReport() {
        System.out.println("\n================================================================================");
        System.out.println("                         COMPETITION REPORT");
        System.out.println("================================================================================\n");

        // 1. Competitor Table
        System.out.println("Competitor Table:");
        System.out.print(competitorList.getCompetitorTableReport());
        System.out.println();

        // 2. Top Performer
        Competitor top = competitorList.getTopPerformer();
        if (top != null) {
            System.out.println("Top Performer:");
            System.out.println(top.getCompetitorName().getFullName() + " with an overall score of "
                    + String.format("%.1f", top.getOverallScore()));
            System.out.println();
        }

        // 3. Statistical Summary
        System.out.println("Statistical Summary:");
        System.out.println("• Total number of competitors: " + competitorList.getTotalCompetitors());

        System.out.println("• Frequency of individual scores:");
        Map<Integer, Integer> freqs = competitorList.getScoreFrequencies();
        System.out.print("  Score:     ");
        for (int i = 0; i <= 5; i++)
            if (freqs.containsKey(i))
                System.out.print(i + " ");
        System.out.print("\n  Frequency: ");
        for (int i = 0; i <= 5; i++)
            if (freqs.containsKey(i))
                System.out.print(freqs.get(i) + " ");
        System.out.println("\n");

        System.out.println("================================================================================\n");
    }

    /**
     * Interactive search for a competitor by ID.
     */
    public void runInteractiveSearch() {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter Competitor ID to view details (or 0 to exit): ");
            while (scanner.hasNextInt()) {
                int id = scanner.nextInt();
                if (id == 0)
                    break;

                Competitor c = competitorList.findById(id);
                if (c != null) {
                    System.out.println(c.getShortDetails());
                } else {
                    System.err.println("Invalid ID. No competitor found with ID " + id);
                }
                System.out.print("\nEnter Competitor ID (or 0 to exit): ");
            }
        }
    }

    public static void main(String[] args) {
        Manager manager = new Manager();
        manager.initialize();
        manager.displayReport();
        // manager.runInteractiveSearch(); // Uncomment if running interactively
    }
}

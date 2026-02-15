package test;

import competition.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 * JUnit 5 test class to verify Part 1 of the assignment.
 * Tests Name and Competitor classes and their methods.
 */
public class TestMain {

    @Test
    void testPart1CompetitorAssignment() {
        // 1. Create Name objects
        Name name1 = new Name("Keith", "John", "Talbot");
        Name name2 = new Name("Alice", "Green");

        // 2. Create Competitor objects with scores
        // Note: Score calculation logic is: average of all scores except highest and
        // lowest
        int[] scores1 = { 5, 4, 5, 2, 5 }; // Sorted: 2, 4, 5, 5, 5. Drop 2 and 5 -> (4+5+5)/3 = 4.66...
        int[] scores2 = { 3, 3, 3, 3, 3 }; // Sorted: 3, 3, 3, 3, 3. Drop 3 and 3 -> (3+3+3)/3 = 3.0

        Competitor comp1 = new Competitor(100, name1, "Novice", 21, "UK", scores1);
        Competitor comp2 = new Competitor(200, name2, "Beginner", 19, "Global", scores2);

        // 3. Test Full Details
        String fullD1 = comp1.getFullDetails();
        assertNotNull(fullD1);
        assertTrue(fullD1.contains("Keith John Talbot"), "Full details should contain the full name.");
        assertTrue(fullD1.contains("100"), "Full details should contain the competitor number.");

        // 4. Test Short Details
        String shortD2 = comp2.getShortDetails();
        // Format: CN 200 (AG) has overall score 3.0.
        assertTrue(shortD2.contains("CN 200"), "Short details should contain the ID.");
        assertTrue(shortD2.contains("score 3.0"), "Short details should contain the correct score.");

        // 5. Test Getters and Setters
        comp2.setLevel("Intermediate");
        comp2.setAge(20);
        assertEquals("Intermediate", comp2.getLevel(), "Level setter failed.");
        assertEquals(20, comp2.getAge(), "Age setter failed.");
    }

    @Test
    void testScoreCalculationLogic() {
        int[] scores = { 10, 20, 30, 40, 50 }; // Drop 10, 50 -> (20+30+40)/3 = 30.0
        Competitor c = new Competitor(999, new Name("S", "T"), "Level", 25, "Space", scores);
        assertEquals(30.0, c.getOverallScore(), 0.01, "Overall score calculation is incorrect.");
    }
}

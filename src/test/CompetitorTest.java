package test;

import competition.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for the Competitor class using JUnit 5.
 */
public class CompetitorTest {
    private Competitor competitor;

    @BeforeEach
    void setUp() {
        int[] scores = { 1, 2, 3, 4, 5 };
        competitor = new Competitor(1, new Name("Test", "User"), "Advanced", 20, "UK", scores);
    }

    @Test
    void testOverallScoreCalculation() {
        // Expected: (2+3+4)/3 = 3.0
        double expected = 3.0;
        double actual = competitor.getOverallScore();
        assertEquals(expected, actual, 0.01, "Overall score calculation is incorrect.");
    }

    @Test
    void testShortDetailsFormat() {
        Name name = new Name("Alice", "B", "Case");
        Competitor c = new Competitor(100, name, "Intermediate", 25, "UK", new int[] { 4, 4, 4, 4, 4 });

        String shortD = c.getShortDetails();
        // Format: CN 100 (ABC) has overall score 4.0.
        assertEquals("CN 100 (ABC) has overall score 4.0.", shortD, "Short details format mismatch.");
    }

    @Test
    void testFullDetailsFormat() {
        String fullD = competitor.getFullDetails();
        assertNotNull(fullD, "Full details should not be null.");
        assertTrue(fullD.contains("Competitor number 1"), "Full details should contain ID.");
        assertTrue(fullD.contains("Test User"), "Full details should contain full name.");
    }
}

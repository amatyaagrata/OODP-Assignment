package test;

import competition.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for the Question class using JUnit 5.
 */
public class QuestionTest {

    @Test
    void testQuestionCreation() {
        String[] options = { "Java", "Python", "C++", "Ruby" };
        Question q = new Question(1, "Which is best?", options, 'A', "Advanced", "Dev");

        assertEquals(1, q.getId(), "ID should match.");
        assertEquals("Which is best?", q.getText(), "Text should match.");
        assertEquals('A', q.getCorrectAnswer(), "Correct answer should match.");
        assertEquals("Advanced", q.getLevel(), "Level should match.");
        assertEquals("Dev", q.getCategory(), "Category should match.");
        assertArrayEquals(options, q.getOptions(), "Options array should match.");
    }
}

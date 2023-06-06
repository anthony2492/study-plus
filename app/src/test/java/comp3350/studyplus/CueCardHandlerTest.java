package comp3350.studyplus;


import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

import static org.junit.Assert.*;
import java.util.List;

import comp3350.studyplus.logic.CueCardHandler;
import comp3350.studyplus.objects.Question;


public class CueCardHandlerTest {

    private static CueCardHandler handler;

    /**
     * Inform that the unit test suite is starting
     */
    @BeforeClass
    public static void setup() {
        System.out.println("\nStarting tests for CueCardHandler");
        handler = new CueCardHandler();
        assertNotNull(handler);
    }

    /**
     * Test the getQuestionList method
     */
    @Test
    public void testGetQuestionList() {
        System.out.println("Testing getQuestionList");

        List<Question> questions = handler.getQuestionList();

        //assertions - regular case
        assertNotNull(questions);
        assertEquals(3, questions.size());
        assertEquals("2 is the only even prime number", questions.get(1).getQuestion());

        System.out.println("Finished testing getQuestionList");
    }

    /**
     * Inform that the tests have finished
     */
    @AfterClass
    public static void finish() {
        System.out.println("Finished tests for CueCardHandler");
    }
}

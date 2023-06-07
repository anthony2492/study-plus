package comp3350.studyplus.logic;

//imports
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

import java.util.List;
//import comp3350.studyplus.logic.QuestionHandler;
import comp3350.studyplus.objects.Question;

/**
 * Test the QuestionHandler class
 */
public class QuestionHandlerTest {

    private final int NUM_QUESTIONS = 3;
    private static QuestionHandler handler;

    /**
     * Inform that the unit test suite is starting
     */
    @BeforeClass
    public static void start() {
        System.out.println("\nStarting tests for QuestionHandler");
    }

    @Before
    public void setUp() {
        handler = new QuestionHandler();
        assertNotNull(handler);
    }

    /**
     * Test the getQuestions method
     */
    @Test
    public void testGetQuestions() {
        System.out.println("Testing getQuestions");

        List<Question> questionList = handler.getQuestions();
        assertNotNull(questionList);

        String[] questions = {"What does DNA stand for?", "2 is the only even prime number", "How many bones are in the human body?"};
        String[] answers = {"Deoxyribonucleic Acid", "true", "206"};

        for (int i = 0; i < NUM_QUESTIONS; i++) {
            assertEquals(questions[i], questionList.get(i).getQuestion());
            assertEquals(answers[i], questionList.get(i).getAnswer());
        }

        System.out.println("Finished testing getQuestions");
    }

    /**
     * Test the successful createQuestion method
     */
    @Test
    public void testCreateQuestion_Success() {
        System.out.println("Testing createQuestion - Success");

        List<Question> questionList = handler.getQuestions();
        int listSizeBeforeCreateQuestion = questionList.size();

        assertTrue(handler.createQuestion("What is the 3rd planet from the sun?", "Earth"));
        assertEquals(listSizeBeforeCreateQuestion+1, questionList.size());

        assertTrue(handler.createQuestion("How many cookies would a good cook cook if a good cook could cook cookies?",
                "All the cookies that a good cook could cook if a good cook could cook cookies"));
        assertEquals(listSizeBeforeCreateQuestion+2, questionList.size());

        System.out.println("Finished testing createQuestion - Success");
    }

    /**
     * Test the failure createQuestion method
     */
    @Test
    public void testCreateQuestion_Failure() {
        System.out.println("Testing createQuestion - Failure");

        List<Question> questionList = handler.getQuestions();
        int listSizeBeforeCreateQuestion = questionList.size();

        assertFalse(handler.createQuestion("", "1"));
        assertFalse(handler.createQuestion("1", ""));
        assertFalse(handler.createQuestion("", ""));
        assertEquals(listSizeBeforeCreateQuestion, questionList.size());

        System.out.println("Finished testing createQuestion - Failure");
    }


    /**
     * Inform that the test has finished
     */
    @AfterClass
    public static void finish() {
        System.out.println("Finished tests for QuestionHandler");
    }
}

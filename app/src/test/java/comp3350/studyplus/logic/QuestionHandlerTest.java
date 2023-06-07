package comp3350.studyplus.logic;

//imports
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.List;
import comp3350.studyplus.logic.QuestionHandler;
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
        assertEquals(NUM_QUESTIONS, questionList.size());

        String[] questions = {"What does DNA stand for?", "2 is the only even prime number", "How many bones are in the human body?"};
        String[] answers = {"Deoxyribonucleic Acid", "true", "206"};

        for (int i = 0; i < NUM_QUESTIONS; i++) {
            assertTrue(questions[i].equals(questionList.get(i).getQuestion()));
            assertTrue(answers[i].equals(questionList.get(i).getAnswer()));
        }

        System.out.println("Finished testing getQuestions");
    }

    /**
     * Test the addQuestion method
     */
    @Test
    public void testAddQuestion() {
        System.out.println("Testing addQuestion");

        Question newQuestion = new Question("How many cookies " +
                "would a good cook cook if a good cook could cook cookies?", "All the " +
                "cookies that a good cook could cook if a good cook could cook cookies");
        Question newQuestionTwo = new Question("How many bones are" +
                " in the human body?", "206");
        List<Question> questionList = handler.getQuestions();

        // Regular Case
        assertNotNull(handler.addQuestion(newQuestion));
        assertEquals(4, questionList.size());
        assertEquals(newQuestion, questionList.get(3));

        //Edge cases

        //Duplicate Question
        assertNotNull(handler.addQuestion(newQuestionTwo));
        assertEquals(5, questionList.size());
        assertEquals(newQuestionTwo, questionList.get(4));

        System.out.println("Finished testing addQuestion");
    }


    /**
     * Inform that the test has finished
     */
    @AfterClass
    public static void finish() {
        System.out.println("Finished tests for QuestionHandler");
    }

}

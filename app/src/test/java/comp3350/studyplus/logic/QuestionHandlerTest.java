package comp3350.studyplus.logic;

//imports
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

import java.util.List;

import comp3350.studyplus.data.stubs.QuestionPersistenceStub;
import comp3350.studyplus.objects.Question;
import comp3350.studyplus.application.Services;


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
        handler = new QuestionHandler(new QuestionPersistenceStub());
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
        int expectedListSize = questionList.size() + 1;

        assertTrue(handler.createQuestion("What is the 3rd planet from the sun?", "Earth"));
        assertEquals(expectedListSize, questionList.size());

        System.out.println("Finished testing createQuestion - Success");
    }

    @Test
    public void testCreateQuestion_SuccessWithMaxCharacters() {
        System.out.println("Testing createQuestion - Success");

        List<Question> questionList = handler.getQuestions();
        int expectedListSize = questionList.size() + 1;

        //exactly 250 characters
        assertTrue(handler.createQuestion("1                                                                                                                                                                                                                                                        1",
                "1                                                                                                                                                                                                                                                        1"));
        assertEquals(expectedListSize, questionList.size());

        System.out.println("Finished testing createQuestion - Success");
    }

    /**
     * Test the failure createQuestion method
     */
    @Test
    public void testCreateQuestion_FailureEmptyString() {
        System.out.println("Testing createQuestion - Failure (Empty string)");

        List<Question> questionList = handler.getQuestions();
        int listSizeBeforeCreateQuestion = questionList.size();

        assertFalse(handler.createQuestion("", "1"));
        assertFalse(handler.createQuestion("1", ""));
        assertFalse(handler.createQuestion("", ""));
        assertEquals(listSizeBeforeCreateQuestion, questionList.size());

        System.out.println("Finished testing createQuestion - Failure (Empty string");
    }

    @Test
    public void testCreateQuestion_FailureWhitespace() {
        System.out.println("Testing createQuestion - Failure (Whitespace)");

        List<Question> questionList = handler.getQuestions();
        int listSizeBeforeCreateQuestion = questionList.size();

        assertFalse(handler.createQuestion("   ", "1"));
        assertFalse(handler.createQuestion("1", "   "));
        assertFalse(handler.createQuestion("        ", "          "));
        assertEquals(listSizeBeforeCreateQuestion, questionList.size());

        System.out.println("Finished testing createQuestion - Failure (Whitespace");
    }

    @Test
    public void testCreateQuestion_FailureWithMoreThanMaxCharacters() {
        System.out.println("Testing createQuestion - Failure (Max Characters)");

        List<Question> questionList = handler.getQuestions();
        int listSizeBeforeCreateQuestion = questionList.size();

        //some story generated from chatgpt
        assertFalse(handler.createQuestion("1",
                "Once upon a time, a shy mouse named Mia discovered a hidden treasure map. With courage in her heart, she embarked on a daring adventure, facing fearsome creatures and treacherous paths. In the end, she found the treasure, proving that even the smallest can achieve greatness."));
        assertFalse(handler.createQuestion("Once upon a time, a shy mouse named Mia discovered a hidden treasure map. With courage in her heart, she embarked on a daring adventure, facing fearsome creatures and treacherous paths. In the end, she found the treasure, proving that even the smallest can achieve greatness.",
                "1"));
        assertFalse(handler.createQuestion("Once upon a time, a shy mouse named Mia discovered a hidden treasure map. With courage in her heart, she embarked on a daring adventure, facing fearsome creatures and treacherous paths. In the end, she found the treasure, proving that even the smallest can achieve greatness.",
                "1"));
        assertEquals(listSizeBeforeCreateQuestion, questionList.size());

        System.out.println("Finished testing createQuestion - Failure (Max Characters)");
    }

    /**
     * Test the successful deleteQuestion method
     */
    @Test
    public void testDeleteQuestion_Success(){
        System.out.println("Testing deleteQuestion - Success");

        List<Question> questionList = handler.getQuestions();
        int expectedListSize = questionList.size() - 1;

        assertTrue(handler.deleteQuestion(1, questionList.size()));
        assertEquals(expectedListSize, questionList.size());

        //Deletes all questions
        assertTrue(handler.deleteQuestion(1, questionList.size()));
        assertTrue(handler.deleteQuestion(0, questionList.size()));
        assertEquals(0, questionList.size());

        System.out.println("Finished testing deleteQuestion - Success");
    }

    /**
     * Test the failure deleteQuestion method
     */
    @Test
    public void testDeleteQuestion_Failure(){
        System.out.println("Testing deleteQuestion - Failure");

        List<Question> questionList = handler.getQuestions();
        int expectedListSize = questionList.size();

        //Invalid index negative
        assertFalse(handler.deleteQuestion(-1, questionList.size()));
        assertEquals(expectedListSize, questionList.size());

        //Invalid index out of bound
        assertFalse(handler.deleteQuestion(3, questionList.size()));
        assertEquals(expectedListSize, questionList.size());

        //Remove rest of questions
        assertTrue(handler.deleteQuestion(0, questionList.size()));
        assertTrue(handler.deleteQuestion(0, questionList.size()));
        assertTrue(handler.deleteQuestion(0, questionList.size()));

        //Delete works with empty list
        assertFalse(handler.deleteQuestion(0, questionList.size()));
        assertEquals(0,questionList.size());

        System.out.println("Finished testing deleteQuestion - Failure");
    }

    /**
     * Inform that the test has finished
     */
    @AfterClass
    public static void finish() { System.out.println("Finished tests for QuestionHandler");
    }
}

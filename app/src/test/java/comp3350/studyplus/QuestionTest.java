package comp3350.studyplus;

//imports
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;
import comp3350.studyplus.objects.Question;

/**
 * Test the Question object
 */
public class QuestionTest {

    private static Question questionOne, questionTwo;
    private static int questionOneID, questionTwoID;

    /**
     * Inform that the unit test suite is starting
     */
    @BeforeClass
    public static void setup() {
        System.out.println("\nStarting tests for Question Object");
        questionOne = new Question("What is the powerhouse " +
                "of the cell?", "Mitochondria");
        questionTwo = new Question("", "");

        questionOneID = questionOne.getQuestionID();
        questionTwoID = questionTwo.getQuestionID();

        //assertions - regular case
        assertNotNull(questionOne);

        //assertions - edge case
        assertNotNull(questionTwo);
    }

    /**
     * Test the getQuestionID method
     */
    @Test
    public void testGetQuestionID() {
        System.out.println("Testing getQuestionID");
        //assertions - regular case
        assertEquals(questionOneID, questionOne.getQuestionID());
        //assertions - edge case
        assertEquals(questionTwoID, questionTwo.getQuestionID());
        System.out.println("Finished testing getQuestionID");
    }

    /**
     * Test the getAnswer method
     */
    @Test
    public void testGetAnswer() {
        System.out.println("Testing getAnswer");
        //assertions - regular case
        assertEquals("Mitochondria", questionOne.getAnswer());
        //assertions - edge case
        assertEquals("", questionTwo.getAnswer());
        assertNotEquals("Mitochondria ", questionOne.getAnswer());
        System.out.println("Finished testing getAnswer");
    }

    /**
     * Test the getQuestion method
     */
    @Test
    public void testGetQuestion() {
        System.out.println("Testing getQuestion");
        //assertions - regular case
        assertEquals("What is the powerhouse of the cell?", questionOne.getQuestion());
        //assertions - edge case
        assertNotNull(questionTwo.getQuestion());
        System.out.println("Finished testing getQuestion");
    }

    /**
     * Inform that the tests have finished
     */
    @AfterClass
    public static void finish() {
        System.out.println("Finished tests for Question object");
    }
}

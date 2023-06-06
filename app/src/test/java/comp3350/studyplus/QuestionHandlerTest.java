package comp3350.studyplus;

//imports
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.List;
import comp3350.studyplus.logic.QuestionHandler;
import comp3350.studyplus.objects.Question;

/**
 * Test the QuestionHandler class
 */
public class QuestionHandlerTest {

    private static QuestionHandler handler;

    /**
     * Inform that the unit test suite is starting
     */
    @BeforeClass
    public static void setup() {
        System.out.println("\nStarting tests for QuestionHandler");
        handler = new QuestionHandler();
        assertNotNull(handler);
    }

    /**
     * Test the getQuestions method
     */
    @Test
    public void testGetQuestions() {
        System.out.println("Testing getQuestions");
        List<Question> questions = handler.getQuestions();

        //assertions - regular case
        assertNotNull(questions);
        assertEquals(3, questions.size());
        Question expectedQuestion = new Question(3, "How many bones are" +
                " in the human body?", "206");
        assertEquals(expectedQuestion.getQuestion(), questions.get(2).getQuestion());

        System.out.println("Finished testing getQuestions");
    }

    /**
     * Test the addQuestion method
     */
    @Test
    public void testAddQuestion() {
        System.out.println("Testing addQuestion");

        Question newQuestion = new Question(4, "How many cookies " +
                "would a good cook cook if a good cook could cook cookies?", "All the " +
                "cookies that a good cook could cook if a good cook could cook cookies");
        Question newQuestionTwo = new Question(3, "How many bones are" +
                " in the human body?", "206");
        List<Question> questions;

        //assertions - regular case
        assertEquals(newQuestion, handler.addQuestion(newQuestion));
        questions = handler.getQuestions(); //previously tested
        assertEquals(4, questions.size());
        assertEquals(newQuestion.getQuestion(), questions.get(3).getQuestion());

        //assertions - edge cases
        handler.addQuestion((newQuestionTwo));
        questions = handler.getQuestions();
        assertEquals(newQuestionTwo.getQuestionID(), questions.get(4).getQuestionID());
        assertEquals(newQuestionTwo.getAnswer(), questions.get(2).getAnswer()); //allow duplicates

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

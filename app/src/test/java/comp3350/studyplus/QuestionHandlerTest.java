package comp3350.studyplus;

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
        List<Question> gotList = handler.getQuestions();
        List<Question> wantList = new ArrayList<>();

        Question question1 = new Question("What does DNA stand for?", "Deoxyribonucleic Acid");
        Question question2 = new Question("2 is the only even prime number", "true");
        Question question3 = new Question("How many bones are in the human body?", "206");

        wantList.add(question1);
        wantList.add(question2);
        wantList.add(question3);

        boolean allSame = true;
        for(int i = 0; i < wantList.size(); i++) {
            boolean found = false;
            for(int j = 0; j < gotList.size(); j++) {
                if(gotList.get(i).getQuestion() == wantList.get(j).getQuestion() && gotList.get(i).getAnswer() == wantList.get(j).getAnswer()) {
                    found = true;
                }
            }
            if(!found) {
                allSame = false;
                break;
            }
        }

        assertTrue(allSame);
        assertEquals(gotList.size(), wantList.size());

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

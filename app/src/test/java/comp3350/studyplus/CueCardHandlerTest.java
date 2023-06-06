package comp3350.studyplus;


import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.List;

import comp3350.studyplus.logic.CueCardHandler;
import comp3350.studyplus.logic.QuestionHandler;
import comp3350.studyplus.objects.Question;


public class CueCardHandlerTest {

    private static CueCardHandler handler;

    /**
     * Inform that the unit test suite is starting
     */
    @BeforeClass
    public static void start() {
        System.out.println("\nStarting tests for CueCardHandler");
    }

    @Before
    public void setUp() {
        handler = new CueCardHandler();
        assertNotNull(handler);
    }

    /**
     * Test the getQuestionList method
     */
    @Test
    public void testGetQuestionList() {
        System.out.println("Testing getQuestionList");

        List<Question> gotList = handler.getQuestionList();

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

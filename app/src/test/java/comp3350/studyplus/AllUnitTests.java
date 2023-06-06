package comp3350.studyplus;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;


@RunWith(Suite.class)
@Suite.SuiteClasses({
        QuestionTest.class,
        CueCardHandlerTest.class,
        QuestionHandlerTest.class
})
public class AllUnitTests {
}

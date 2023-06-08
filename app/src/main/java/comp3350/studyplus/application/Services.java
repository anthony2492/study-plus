package comp3350.studyplus.application;

import comp3350.studyplus.data.IQuestionPersistence;
import comp3350.studyplus.data.stubs.QuestionPersistenceStub;

public class Services {
    public static IQuestionPersistence questionPersistence = null;

    public static synchronized IQuestionPersistence getQuestionPersistence() {
        if (questionPersistence == null) {
            questionPersistence = new QuestionPersistenceStub();
        }
        return questionPersistence;
    }
    public static void resetConnection() {
        questionPersistence = null;
    }

}
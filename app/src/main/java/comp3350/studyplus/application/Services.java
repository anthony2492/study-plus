package comp3350.studyplus.application;

import comp3350.studyplus.data.QuestionPersistence;
import comp3350.studyplus.data.stubs.QuestionPersistenceStub;

public class Services {
    public static QuestionPersistence questionPersistence = null;

    public static synchronized QuestionPersistence getQuestionPersistence() {
        if (questionPersistence == null) {
            questionPersistence = new QuestionPersistenceStub();
        }
        return questionPersistence;
    }

}
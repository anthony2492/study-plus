package comp3350.studyplus.logic;

import comp3350.studyplus.application.Services;
import comp3350.studyplus.data.QuestionPersistence;
import comp3350.studyplus.objects.Question;

import java.util.*;

public class QuestionHandler {
    private QuestionPersistence questionPersistence;
    private List<Question> questions;

    public QuestionHandler() {
        questionPersistence = Services.getQuestionPersistence();
        questions = null;
    }

    public List<Question> getQuestions() {
        questions = questionPersistence.getQuestionList();
        return questions;
    }

    public Question addQuestion(Question inputQuestion) {
        return questionPersistence.addQuestion(inputQuestion);
    }

    public int getListSize() {
        return questionPersistence.getListSize();
    }

}

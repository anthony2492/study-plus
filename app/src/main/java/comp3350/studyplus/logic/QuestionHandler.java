package comp3350.studyplus.logic;

import comp3350.studyplus.application.Services;
import comp3350.studyplus.data.IQuestionPersistence;
import comp3350.studyplus.objects.Question;

import java.util.*;

public class QuestionHandler {
    private IQuestionPersistence questionPersistence;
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

    public boolean deleteQuestion(int currIndex, int size) {
        if (size > 0) {
            questionPersistence.deleteQuestionById(questions.get(currIndex).getQuestionID());
            return true;
        }
        return false;
    }

}

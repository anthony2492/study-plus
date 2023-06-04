package comp3350.studyplus.logic;

import java.util.*;

import comp3350.studyplus.logic.QuestionHandler;
import comp3350.studyplus.objects.Question;

public class CueCardHandler {

    private QuestionHandler questionHandler;
    private List<Question> questions;

    public CueCardHandler() {
        questionPersistence = new QuestionHandler();
        questions = null;
    }

    public List<Question> getQuestions() {
        questions = questionHandler.getQuestionList();
        return questions;
    }

    public Question insertQuestion(Question inputQuestion) {
        return questionHandler.insertQuestion(inputQuestion);
    }
}
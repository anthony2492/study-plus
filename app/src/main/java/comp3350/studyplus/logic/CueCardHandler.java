package comp3350.studyplus.logic;

import java.util.*;

import comp3350.studyplus.application.Services;
import comp3350.studyplus.data.QuestionPersistence;
import comp3350.studyplus.objects.Question;

public class CueCardHandler {
    private QuestionPersistence questionPersistence;

    private List<Question> questions;

    public CueCardHandler() {
        questionPersistence = Services.getQuestionPersistence();
        questions = null;

    }

    public List<Question> getQuestions() {
        questions = questionPersistence.getQuestionList();
        return questions;
    }

    public Question insertQuestion(Question inputQuestion) {
        return questionPersistence.insertQuestion(inputQuestion);
    }
}
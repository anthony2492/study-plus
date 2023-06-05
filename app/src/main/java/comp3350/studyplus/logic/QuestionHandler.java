package comp3350.studyplus.logic;

import comp3350.studyplus.application.Services;
import comp3350.studyplus.data.QuestionPersistence;
import comp3350.studyplus.objects.Question;

public class QuestionHandler {
    private QuestionPersistence questionPersistence;

    public QuestionHandler() {
        questionPersistence =Services.getQuestionPersistence();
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

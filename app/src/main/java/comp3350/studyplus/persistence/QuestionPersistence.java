package comp3350.studyplus.persistence;
import java.util.List;

import comp3350.studyplus.objects.*;

public interface QuestionPersistence {

    List<Question> getQuestionList();

    Question getQuestionById(int questionId);

    Question addQuestion(Question question);

    Question updateQuestion(int questionId, Question newQuestion);

    void deleteQuestion(Question question);

    void deleteQuestionById(int questionId);
}

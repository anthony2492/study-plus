package comp3350.studyplus.data;
import java.util.*;

import comp3350.studyplus.objects.*;

public interface IQuestionPersistence {

    List<Question> getQuestionList();

    Question getQuestionById(UUID questionId);

    Question addQuestion(Question question);

    Question updateQuestion(UUID questionId, Question newQuestion);

    void deleteQuestion(Question question);

    void deleteQuestionById(UUID questionId);

}

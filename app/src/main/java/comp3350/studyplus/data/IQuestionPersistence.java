package comp3350.studyplus.data;
import java.util.*;

import comp3350.studyplus.objects.*;

public interface IQuestionPersistence {

    List<Question> getQuestionList();

    Question addQuestion(Question question);

    void deleteQuestionById(UUID questionId);

    void deleteAllQuestionsByTag(QuestionTag questionTag);

    QuestionTag addQuestionTag(Question question, QuestionTag questionTag);

    void deleteQuestionTag(Question question, QuestionTag questionTag);

    List<Question> getQuestionsByTag(QuestionTag targetTag);
}

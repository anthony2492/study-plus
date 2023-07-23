package comp3350.studyplus.logic;

import java.util.List;

import comp3350.studyplus.objects.Question;
import comp3350.studyplus.objects.Course;


public interface IQuestionHandler {

    List<Question> getQuestions();
    boolean createQuestion(String question, String answer);
    boolean deleteQuestion(int currIndex, int size);
    List<Question> getCourseQuestions(Course course);
}

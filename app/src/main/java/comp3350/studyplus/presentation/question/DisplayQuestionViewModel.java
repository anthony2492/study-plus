package comp3350.studyplus.presentation.question;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.*;

import comp3350.studyplus.objects.Course;
import comp3350.studyplus.objects.Question;
import comp3350.studyplus.logic.QuestionHandler;
import comp3350.studyplus.logic.IQuestionHandler;


public class DisplayQuestionViewModel extends ViewModel {

    private final MutableLiveData<String> mText;
    private List<Question> questionList;
    private int currIndex;
    private boolean displayQuestion;
    private IQuestionHandler questionHandler;

    public DisplayQuestionViewModel() {
        questionHandler = new QuestionHandler();
        questionList = questionHandler.getQuestions();
        displayQuestion = true;
        currIndex = 0;
        mText = new MutableLiveData<>();
        setText(true);
    }

    public DisplayQuestionViewModel(Course course) {
        questionHandler = new QuestionHandler();
        questionList = questionHandler.getCourseQuestions(course);
        displayQuestion = true;
        currIndex = 0;
        mText = new MutableLiveData<>();
        setText(true);
    }

    public LiveData<String> getText() {
        return mText;
    }

    public void flipDisplay(){
        displayQuestion = !displayQuestion;
        setText(displayQuestion);
    }

    private void setText(boolean displayQuestion) {
        if (questionList.size() == 0) {
            mText.setValue("Please add questions!");
        }
        else if (displayQuestion) {
            mText.setValue(questionList.get(currIndex).getQuestion());
        }
        else {
            mText.setValue(questionList.get(currIndex).getAnswer());
        }
    }

    public List<Question> getQuestionList() { return questionList; }

    public void getNextQuestion() {
        if (currIndex < questionList.size()-1) {
            currIndex++;
        }
        else {
            currIndex = 0;
        }
        setText(true);
        displayQuestion = true;
    }

    public void getPrevQuestion() {
        if (currIndex == 0) {
            currIndex = questionList.size()-1;
        }
        else {
            currIndex--;
        }
        setText(true);
        displayQuestion = true;
    }

    public boolean deleteCurrentQuestion() {
        return questionHandler.deleteQuestion(currIndex, questionList.size());
    }
}
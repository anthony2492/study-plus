package comp3350.studyplus.logic;

import androidx.lifecycle.ViewModel;

import java.util.List;

import comp3350.studyplus.objects.Question;
import comp3350.studyplus.objects.QuestionTag;

public class DisplayQuestionTextIterator extends ViewModel {

    private IQuestionHandler questionHandler;
    private List<Question> questionList;
    private int currIndex;
    private boolean displayQuestion;

    public DisplayQuestionTextIterator(QuestionTag tag) {
        questionHandler = new QuestionHandler();
        questionList = questionHandler.getQuestionsByTag(tag);
        displayQuestion = true;
        currIndex = 0;
    }

    private String getQuestion() {
        return questionList.get(currIndex).getQuestion();
    }

    public String flipDisplay(){

        displayQuestion = !displayQuestion;

        String result = setText();
        return result;
    }

    public String setText() {
        String result;
        if (questionList.size() == 0) {
            result = "Please add questions!";
        }
        else if (displayQuestion) {
            result = questionList.get(currIndex).getQuestion();
        }
        else {
            result = questionList.get(currIndex).getAnswer();
        }

        return result;
    }

    public List<Question> getQuestionList() { return questionList; }

    public String getNextQuestion() {
        if (currIndex < questionList.size()-1) {
            currIndex++;
        }
        else {
            currIndex = 0;
        }

        displayQuestion = true;
        String result = setText();
        return result;
    }

    public String getPrevQuestion() {
        if (currIndex == 0) {
            currIndex = questionList.size()-1;
        }
        else {
            currIndex--;
        }

        displayQuestion = true;
        String result = setText();
        return result;
    }

    public boolean deleteCurrentQuestion() {
        return questionHandler.deleteQuestion(currIndex, questionList.size());
    }
}
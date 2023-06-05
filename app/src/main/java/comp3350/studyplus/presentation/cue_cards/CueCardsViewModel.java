package comp3350.studyplus.presentation.cue_cards;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.*;

import comp3350.studyplus.objects.Question;
import comp3350.studyplus.logic.QuestionHandler;

public class CueCardsViewModel extends ViewModel {

    private final MutableLiveData<String> mText;

    private List<Question> questionList;

    private QuestionHandler questionHandler;

    public CueCardsViewModel() {
        questionHandler = new QuestionHandler();
        questionList = questionHandler.getQuestions();

        mText = new MutableLiveData<>();
        if(questionList.size() == 0) {
            mText.setValue("Please add question!");
        }
        else {
            mText.setValue(questionList.get(0).getQuestion());
        }
    }

    public LiveData<String> getText() {
        return mText;
    }

    public List<Question> getQuestionList() { return questionList; }
}
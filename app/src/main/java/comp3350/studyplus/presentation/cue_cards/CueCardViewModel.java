package comp3350.studyplus.presentation.cue_cards;

import java.util.*;

import androidx.lifecycle.ViewModel;

import comp3350.studyplus.logic.QuestionHandler;
import comp3350.studyplus.objects.Question;

public class CueCardViewModel extends ViewModel {

    private final QuestionHandler questionHandler;

    public CueCardViewModel() {
        questionHandler = new QuestionHandler();
    }

    public List<Question> getQuestions(){
        return questionHandler.getQuestions();
    }

}
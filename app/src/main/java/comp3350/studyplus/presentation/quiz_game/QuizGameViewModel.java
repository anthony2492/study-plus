package comp3350.studyplus.presentation.quiz_game;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class QuizGameViewModel extends ViewModel {

    private final MutableLiveData<String> mText;

    public QuizGameViewModel() {
        mText = new MutableLiveData<>();
        mText.setValue("This is quiz game fragment");
    }

    public LiveData<String> getText() {
        return mText;
    }
}
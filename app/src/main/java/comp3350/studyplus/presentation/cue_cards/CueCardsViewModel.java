package comp3350.studyplus.presentation.cue_cards;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class CueCardsViewModel extends ViewModel {

    private final MutableLiveData<String> mText;

    public CueCardsViewModel() {
        mText = new MutableLiveData<>();
        mText.setValue("This is cue cards fragment");
    }

    public LiveData<String> getText() {
        return mText;
    }
}
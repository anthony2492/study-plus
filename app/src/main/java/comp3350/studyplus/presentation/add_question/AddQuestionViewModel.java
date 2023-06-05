package comp3350.studyplus.presentation.add_question;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class AddQuestionViewModel extends ViewModel {

    private final MutableLiveData<String> mText;

    public AddQuestionViewModel() {
        mText = new MutableLiveData<>();
        mText.setValue("ADD QUESTION");
    }

    public LiveData<String> getText() {
        return mText;
    }
}
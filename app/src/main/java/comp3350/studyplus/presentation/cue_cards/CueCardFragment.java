package comp3350.studyplus.presentation.cue_cards;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import java.util.*;

import comp3350.studyplus.R;
import comp3350.studyplus.databinding.FragmentCueCardBinding;
import comp3350.studyplus.objects.Question;

public class CueCardFragment extends Fragment {
    private FragmentCueCardBinding binding;
    private List<Question> questionList;

    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        binding = FragmentCueCardBinding.inflate(inflater, container, false);
        View root = binding.getRoot();



        return root;



    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
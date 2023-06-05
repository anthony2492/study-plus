package comp3350.studyplus.presentation.cue_cards;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;


import java.util.List;

import comp3350.studyplus.databinding.FragmentCueCardBinding;
import comp3350.studyplus.objects.Question;

public class CueCardFragment extends Fragment {

    private FragmentCueCardBinding binding;
    private List<Question> questionList;
    Button flipBtn;
    Button nextBtn;
    Button backBtn;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        CueCardViewModel cueCardViewModel =
                new ViewModelProvider(this).get(CueCardViewModel.class);
        questionList = cueCardViewModel.getQuestionList();

        binding = FragmentCueCardBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        final TextView textView = binding.cueCardText;

        flipBtn = binding.flipBtn;
        binding.flipBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                cueCardViewModel.flipDisplay();
            }
        });

        nextBtn = binding.nextBtn;
        binding.nextBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                cueCardViewModel.getNextQuestion();
            }
        });

        backBtn = binding.backBtn;
        binding.backBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                cueCardViewModel.getPrevQuestion();
            }
        });

        cueCardViewModel.getText().observe(getViewLifecycleOwner(), textView::setText);
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
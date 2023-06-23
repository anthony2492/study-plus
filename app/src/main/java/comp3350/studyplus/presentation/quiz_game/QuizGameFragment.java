package comp3350.studyplus.presentation.quiz_game;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import comp3350.studyplus.databinding.FragmentQuizGameBinding;

public class QuizGameFragment extends Fragment {

    private FragmentQuizGameBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        QuizGameViewModel quizGameViewModel =
                new ViewModelProvider(this).get(QuizGameViewModel.class);

        binding = FragmentQuizGameBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        final TextView textView = binding.textQuizGame;
        quizGameViewModel.getText().observe(getViewLifecycleOwner(), textView::setText);
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
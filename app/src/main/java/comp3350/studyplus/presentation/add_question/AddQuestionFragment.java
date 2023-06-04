package comp3350.studyplus.presentation.add_question;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import comp3350.studyplus.databinding.FragmentAddQuestionBinding;

public class AddQuestionFragment extends Fragment {
    private FragmentAddQuestionBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        AddQuestionViewModel addQuestionViewModel =
                new ViewModelProvider(this).get(AddQuestionViewModel.class);

        binding = FragmentAddQuestionBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        final TextView textView = binding.textAddQuestion;
        addQuestionViewModel.getText().observe(getViewLifecycleOwner(), textView::setText);
        return root;
    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}

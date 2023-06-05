package comp3350.studyplus.presentation.add_question;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import comp3350.studyplus.R;
import comp3350.studyplus.application.MainActivity;
import comp3350.studyplus.databinding.FragmentAddQuestionBinding;
import comp3350.studyplus.logic.QuestionHandler;
import comp3350.studyplus.objects.Question;

public class AddQuestionFragment extends Fragment {
    private FragmentAddQuestionBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        AddQuestionViewModel addQuestionViewModel =
                new ViewModelProvider(this).get(AddQuestionViewModel.class);

        // Connects to the logic layer and get the next available question id number
        QuestionHandler questionHandler = new QuestionHandler();
        int nextQuestionId = questionHandler.getListSize()+1;

        binding = FragmentAddQuestionBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        // get the fields and button ready
        EditText inputQuestion = root.findViewById(R.id.add_question_field);
        EditText inputAnswer = root.findViewById(R.id.add_answer_field);
        Button createQuestionButton = root.findViewById(R.id.button_question_submit);

        // shows the add question text
        final TextView textView = binding.textAddQuestion;
        addQuestionViewModel.getText().observe(getViewLifecycleOwner(), textView::setText);

        // when user clicks submit
        createQuestionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String newQuestion = inputQuestion.getText().toString();
                String newAnswer = inputAnswer.getText().toString();

                if (!newQuestion.equals("")) {
                    Question q = new Question(nextQuestionId, newQuestion, newAnswer);
                    questionHandler.addQuestion(q);

                    Intent intent = new Intent(getContext(), MainActivity.class);
                    startActivity(intent);
                    Toast.makeText(getContext(), "New question added", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(getContext(), "New question cannot be added", Toast.LENGTH_SHORT).show();
                }
            }
        });
        return root;
    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}

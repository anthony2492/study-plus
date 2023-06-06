package comp3350.studyplus.presentation.add_question;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import comp3350.studyplus.R;
import comp3350.studyplus.application.MainActivity;
import comp3350.studyplus.databinding.FragmentAddQuestionBinding;
import comp3350.studyplus.logic.QuestionHandler;
import comp3350.studyplus.objects.Question;

public class AddQuestionFragment extends Fragment {
    private FragmentAddQuestionBinding binding;
    private QuestionHandler questionHandler;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentAddQuestionBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        // Connects to the logic layer and get the next available question id number
        questionHandler = new QuestionHandler();

        // get the fields and button ready
        EditText inputQuestion = root.findViewById(R.id.add_question_field);
        EditText inputAnswer = root.findViewById(R.id.add_answer_field);
        Button createQuestionButton = root.findViewById(R.id.button_question_submit);

        // when user clicks submit
        createQuestionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                boolean validatedInputs = validateInput(inputQuestion, inputAnswer);

                if (validatedInputs) {
                    addQuestion(inputQuestion, inputAnswer);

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

    private boolean validateInput(EditText iQuestion, EditText iAnswer) {
        String newQuestion = iQuestion.getText().toString();
        String newAnswer = iAnswer.getText().toString();

        if (!newQuestion.equals("") && !newAnswer.equals("")){
            return true;
        } else {
            return false;
        }
    }

    private void addQuestion(EditText iQuestion, EditText iAnswer) {
        Question q = new Question(iQuestion.getText().toString(), iAnswer.getText().toString());
        questionHandler.addQuestion(q);
    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

}

package comp3350.studyplus.presentation.question;

import android.content.Intent;
import android.os.Bundle;
import android.text.method.ScrollingMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import comp3350.studyplus.R;
import comp3350.studyplus.MainActivity;
import comp3350.studyplus.databinding.AddQuestionBinding;
import comp3350.studyplus.logic.QuestionHandler;
import comp3350.studyplus.logic.IQuestionHandler;


public class AddQuestionFragment extends Fragment {
    private AddQuestionBinding binding;
    private IQuestionHandler questionHandler;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        binding = AddQuestionBinding.inflate(inflater, container, false);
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
                String question = inputQuestion.getText().toString();
                String answer = inputAnswer.getText().toString();

                // true if question created and added to db
                boolean questionSuccess = questionHandler.createQuestion(question, answer);

                if (questionSuccess) {
                    Intent intent = new Intent(getContext(), MainActivity.class);
                    startActivity(intent);
                    Toast.makeText(getContext(), "New question added.", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(getContext(), "New question cannot be added. \nBoth fields must contain text and have 250 characters or less.", Toast.LENGTH_SHORT).show();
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

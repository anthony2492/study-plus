package comp3350.studyplus.presentation.quiz_game;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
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

import comp3350.studyplus.MainActivity;
import comp3350.studyplus.databinding.FragmentQuizGameBinding;
import comp3350.studyplus.logic.QuizHandler;
import comp3350.studyplus.logic.IQuizHandler;


public class QuizGameFragment extends Fragment {
    private FragmentQuizGameBinding binding;
    private QuizGameViewModel quizViewModel;
    private EditText inputAnswer;
    private TextView cueCard;
    private TextView totalQuestion;
    private TextView totalCorrect;
    private TextView quizTimerText;
    private CountDownTimer quizTimer;
    private static final int MILLISEC_IN_SEC = 1000;
    private static final int SEC_IN_MINUTE = 60;
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentQuizGameBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        inputAnswer = binding.inputAnswer;
        cueCard = binding.cueCard;
        totalQuestion = binding.totalQuestion;
        totalCorrect = binding.totalCorrect;
        quizTimerText = binding.quizTimer;
        quizViewModel = new ViewModelProvider(this).get(QuizGameViewModel.class);
        startTimer(quizViewModel.getTimerLength() * MILLISEC_IN_SEC);
        binding.submitBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String userAnswer = inputAnswer.getText().toString();
                String answerMessage = quizViewModel.getAnswerMessage(userAnswer);
                Toast.makeText(getContext(), answerMessage, Toast.LENGTH_SHORT).show();

                if(! quizViewModel.nextQuestion() ){
                    timerEnd();
                    endMessageDialog();
                }
                inputAnswer.setText(null);
            }
        });

        quizViewModel.getQuestionText().observe(getViewLifecycleOwner(), cueCard::setText);
        quizViewModel.getTotalCorrect().observe(getViewLifecycleOwner(), totalCorrect::setText);
        quizViewModel.getTotalQuestion().observe(getViewLifecycleOwner(), totalQuestion::setText);
        return root;
    }

    public void endMessageDialog(){
        IQuizHandler quizHandler = quizViewModel.getQuizHandler();

        AlertDialog.Builder scoreReview = new AlertDialog.Builder(getActivity());
        scoreReview.setTitle("End of Quiz!");
        scoreReview.setMessage("Total Correct: " + quizHandler.getCorrectAnswers() + "/" +
                quizHandler.getTotalQuestion() + "\nFinal Score: " + quizHandler.getFinalScore() + "%");
        scoreReview.setPositiveButton("OK", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                Intent intent = new Intent(getContext(), MainActivity.class);
                onDestroyView();
                startActivity(intent);
            }
        });
        scoreReview.show();
    }

    public void startTimer(long timerLength) {
        quizTimer = new CountDownTimer(timerLength, MILLISEC_IN_SEC) {
            @Override
            public void onTick(long millisUntilFinished) {
                long secondLeft = millisUntilFinished / MILLISEC_IN_SEC;
                long minutes = secondLeft / SEC_IN_MINUTE;
                long seconds = secondLeft % SEC_IN_MINUTE;
                quizTimerText.setText("Time Left: " + String.format("%d:%02d", minutes, seconds));
            }
            @Override
            public void onFinish() {
                endMessageDialog();
            }
        }.start();
    }

    public void timerEnd() {
        quizTimer.cancel();
        quizTimerText.setText("Time Finished");
    }
    @Override
    public void onPause(){
        super.onPause();
        quizTimer.cancel();
        this.getViewModelStore().clear();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
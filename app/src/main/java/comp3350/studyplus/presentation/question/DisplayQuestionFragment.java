package comp3350.studyplus.presentation.question;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;


import java.util.List;

import comp3350.studyplus.databinding.DisplayQuestionBinding;
import comp3350.studyplus.objects.Question;

public class DisplayQuestionFragment extends Fragment {

    private DisplayQuestionBinding binding;
    private List<Question> questionList;
    Button flipBtn;
    Button nextBtn;
    Button backBtn;
    ImageButton deleteBtn;
    ImageButton updateBtn;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        DisplayQuestionViewModel displayQuestionViewModel =
                new ViewModelProvider(this).get(DisplayQuestionViewModel.class);
        questionList = displayQuestionViewModel.getQuestionList();

        binding = DisplayQuestionBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        final TextView textView = binding.cueCardText;

        flipBtn = binding.flipBtn;
        binding.flipBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                displayQuestionViewModel.flipDisplay();
            }
        });

        nextBtn = binding.nextBtn;
        binding.nextBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                displayQuestionViewModel.getNextQuestion();
            }
        });

        backBtn = binding.backBtn;
        binding.backBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                displayQuestionViewModel.getPrevQuestion();
            }
        });

        deleteBtn = binding.deleteBtn;
        binding.deleteBtn.setOnClickListener(new View.OnClickListener() {
            //From: https://stackoverflow.com/questions/2478517/how-to-display-a-yes-no-dialog-box-on-android
            @Override
            public void onClick(View v) {
                AlertDialog.Builder deleteConfirmation = new AlertDialog.Builder(getActivity());
                deleteConfirmation.setMessage("Are you sure you want to delete this cue card?");
                deleteConfirmation.setNegativeButton("No", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                });

                deleteConfirmation.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        if (!displayQuestionViewModel.deleteCurrentQuestion()) {
                            Toast.makeText(getActivity(), "No Cue Cards to Delete!", Toast.LENGTH_LONG).show();
                        }
                        displayQuestionViewModel.getPrevQuestion();
                    }
                });
                deleteConfirmation.show();
            }
        });

        updateBtn = binding.updateBtn;
        updateBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getContext(), UpdateQuestionFragment.class);
                intent.putExtra("question" , displayQuestionViewModel.getCurrQuestion());
                intent.putExtra("answer" , displayQuestionViewModel.getCurrAnswer());
                intent.putExtra("currIndex", displayQuestionViewModel.getCurrIndex());
                intent.putExtra("size", displayQuestionViewModel.getNumQuestions());
                startActivity(intent);
            }
        });

        displayQuestionViewModel.getText().observe(getViewLifecycleOwner(), textView::setText);
        return root;
    }
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

}
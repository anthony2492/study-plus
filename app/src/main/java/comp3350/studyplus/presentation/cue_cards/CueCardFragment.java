package comp3350.studyplus.presentation.cue_cards;

import android.app.AlertDialog;
import android.content.DialogInterface;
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

import comp3350.studyplus.application.MainActivity;
import comp3350.studyplus.databinding.FragmentCueCardBinding;
import comp3350.studyplus.objects.Question;

public class CueCardFragment extends Fragment {

    private FragmentCueCardBinding binding;
    private List<Question> questionList;
    Button flipBtn;
    Button nextBtn;
    Button backBtn;

    ImageButton deleteBtn;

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

        deleteBtn = binding.deleteBtn;

        binding.deleteBtn.setOnClickListener(new View.OnClickListener() {
            //From: https://stackoverflow.com/questions/2478517/how-to-display-a-yes-no-dialog-box-on-android
            @Override
            public void onClick(View v) {

                AlertDialog.Builder deleteConfirmation = new AlertDialog.Builder(getActivity());
                deleteConfirmation.setMessage("Are You Sure You Want to Delete This Que Card?");
                deleteConfirmation.setNegativeButton("No", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                });

                deleteConfirmation.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        if(!cueCardViewModel.deleteCurrentQuestion()) {
                            Toast.makeText(getActivity(), "No Que Cards to Delete!", Toast.LENGTH_LONG).show();
                        }
                        cueCardViewModel.getPrevQuestion();
                    }
                });

                deleteConfirmation.show();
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
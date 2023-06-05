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



import comp3350.studyplus.databinding.FragmentCueCardsBinding;

public class CueCardsFragment extends Fragment {

    private FragmentCueCardsBinding binding;
    Button flipBtn;
    Button nextBtn;
    Button backBtn;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        CueCardsViewModel cueCardsViewModel =
                new ViewModelProvider(this).get(CueCardsViewModel.class);

        binding = FragmentCueCardsBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        final TextView textView = binding.cueCardText;

        flipBtn = binding.flipBtn;
        binding.flipBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getContext() , FlipCard.class);
                getContext().startActivity(intent);
            }
        });

        nextBtn = binding.nextBtn;
        binding.nextBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getContext() , NextCard.class);
                getContext().startActivity(intent);
            }
        });

        backBtn = binding.backBtn;
        binding.backBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getContext() , BackCard.class);
                getContext().startActivity(intent);
            }
        });

        cueCardsViewModel.getText().observe(getViewLifecycleOwner(), textView::setText);
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
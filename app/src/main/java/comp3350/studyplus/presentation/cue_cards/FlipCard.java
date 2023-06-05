package comp3350.studyplus.presentation.cue_cards;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import comp3350.studyplus.R;

public class FlipCard extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Intent intent = getIntent();

        TextView cueCardText = findViewById(R.id.cue_card_text);

        Button createHabitBtn = findViewById(R.id.create_habit_button);
        createHabitBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String newHabitName = habitName.getText().toString();
                String newHabitDescription = habitDescription.getText().toString();
                if (!newHabitName.equals("")) {
                    if (!accessHabits.ifHabitExists(new Habit(newHabitName,newHabitDescription ))) {
                        accessHabits.insertHabit(new Habit(newHabitName, newHabitDescription));
                        Intent intent = new Intent(getApplicationContext(), MainActivity.class);
                        startActivity(intent);
                        Toast.makeText(getApplicationContext(), "Habit added successfully", Toast.LENGTH_SHORT).show();
                    }
                    else{
                        Toast.makeText(getApplicationContext(), "Habit already exists", Toast.LENGTH_SHORT).show();
                    }
                }
                else{
                    Toast.makeText(getApplicationContext(), "Please enter a Habit Name", Toast.LENGTH_SHORT).show();
                }
            }

        });
    }


}

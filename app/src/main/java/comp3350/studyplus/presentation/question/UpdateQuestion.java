package comp3350.studyplus.presentation.question;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import comp3350.studyplus.MainActivity;
import comp3350.studyplus.R;
import comp3350.studyplus.logic.CourseHandler;
import comp3350.studyplus.logic.ICourseHandler;
import comp3350.studyplus.logic.IQuestionHandler;
import comp3350.studyplus.logic.QuestionHandler;
import comp3350.studyplus.objects.Question;
import comp3350.studyplus.objects.QuestionTag;

public class UpdateQuestion extends AppCompatActivity {

    private IQuestionHandler handler;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        handler = new QuestionHandler();

        setContentView(R.layout.activity_update_question);

        Intent intent = getIntent();

        EditText question = findViewById(R.id.update_question_field);
        EditText answer = findViewById(R.id.update_answer_field);

        String questionStr = intent.getStringExtra("question");
        String answerStr = intent.getStringExtra("answer");
        int currIndex = intent.getIntExtra("currIndex", -1);
        int size = intent.getIntExtra("size", -1);
        int tagId = intent.getIntExtra("tagId", -1);
        String tagName = intent.getStringExtra("tagName");
        String courseId = intent.getStringExtra("courseId");
        String courseName = intent.getStringExtra("courseName");

        question.setText(questionStr);
        answer.setText(answerStr);

        Button updateBtn = findViewById(R.id.button_question_update);
        updateBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String newQuestion = question.getText().toString();
                String newAnswer = answer.getText().toString();

                Question updated = handler.createQuestion(newQuestion, newAnswer);
                if (updated != null) {
                    boolean deleted = handler.deleteQuestion(currIndex, size + 1);
                    if(deleted) {
                        handler.addQuestionTag(updated, new QuestionTag(tagId, tagName));
                        Toast.makeText(getApplicationContext(), "Question updated", Toast.LENGTH_SHORT).show();
                    }
                    else {
                        Toast.makeText(getApplicationContext(), "There was an issue updating your question. Please try again later.", Toast.LENGTH_SHORT).show();
                     }
                    Intent intent = new Intent(getApplicationContext(), DisplayQuestion.class);
                    intent.putExtra("courseId" , courseId);
                    intent.putExtra("courseName" , courseName);
                    startActivity(intent);
                } else {
                    Toast.makeText(getApplicationContext(), "New question cannot be updated. \nBoth fields must contain text and have 250 characters or less.", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}

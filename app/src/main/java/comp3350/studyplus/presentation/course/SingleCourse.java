package comp3350.studyplus.presentation.course;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import org.w3c.dom.Text;

import comp3350.studyplus.MainActivity;
import comp3350.studyplus.R;
import comp3350.studyplus.logic.CourseHandler;
import comp3350.studyplus.objects.Course;

public class SingleCourse extends AppCompatActivity {

    CourseHandler courseHandler;
    Context context;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_single_course);

        Intent intent = getIntent();

        courseHandler = new CourseHandler();
        TextView textView = findViewById(R.id.single_course_name);
        String courseNameStr= intent.getStringExtra("courseName");
        textView.setText(courseNameStr);

    }
}

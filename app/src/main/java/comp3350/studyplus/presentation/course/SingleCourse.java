package comp3350.studyplus.presentation.course;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import comp3350.studyplus.R;
import comp3350.studyplus.logic.ICourseHandler;
import comp3350.studyplus.logic.CourseHandler;

public class SingleCourse extends AppCompatActivity {

    ICourseHandler courseHandler;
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

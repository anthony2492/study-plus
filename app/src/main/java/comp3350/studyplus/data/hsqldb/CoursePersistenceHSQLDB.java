package comp3350.studyplus.data.hsqldb;

import java.util.ArrayList;
import android.util.Log;
import java.util.List;
import java.util.UUID;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import comp3350.studyplus.objects.Course;
import comp3350.studyplus.data.ICoursePersistence;
import comp3350.studyplus.objects.Question;

public class CoursePersistenceHSQLDB implements ICoursePersistence {

    private List<Course> courseList;
    private final String dbPath;

    public CoursePersistenceHSQLDB(String dbPathName) {
        this.dbPath = dbPathName;
        this.courseList = new ArrayList<>();
        loadCourses();
    }

    protected Connection connect() throws SQLException {
        return DriverManager.getConnection("jdbc:hsqldb:file:" + dbPath + ";shutdown=true", "SA", "");
    }

    private Question fromResultSet(final ResultSet rs) throws SQLException {
        String courseCode = rs.getInt("COURSECODE");
        String courseName = rs.getString("COURSENAME");

        return new Question(id, question, answer);
    }

    private void loadCourses() {
        try (final Connection connection = connect()) {
            final Statement statement = connection.createStatement();
            final ResultSet resultSet = statement.executeQuery(
                    "SELECT * FROM QUESTIONS"
            );

            while (resultSet.next()) {
                final Question question = fromResultSet(resultSet);
                this.questionList.add(question);
            }
            resultSet.close();
            statement.close();

        } catch (final SQLException e) {
            Log.e("Connect SQL", e.getMessage() + e.getSQLState());
            e.printStackTrace();
        }
    }

    @Override
    public Course insertCourse(Course currentCourse) {
        return null;
    }

    @Override
    public Course updateCourse(Course currentCourse) {
        return null;
    }

    @Override
    public void deleteCourse(Course currentCourse) {

    }
}

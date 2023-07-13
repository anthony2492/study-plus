package comp3350.studyplus.objects;

public class Course {
    private final String courseId;
    private final String courseName;

    public Course(final String newId, final String newCourseName) {
        courseId = newId;
        courseName = newCourseName;
    }

    public String getCourseId()
    {
        return courseId;
    }

    public String getCourseName()
    {
        return courseName;
    }

}
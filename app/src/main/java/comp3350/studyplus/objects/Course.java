package comp3350.studyplus.objects;


public class Course {
    private final String courseID;
    private final String courseName;

    public Course(final String newID) {
        courseID = newID;
        courseName = null;
    }

    public Course(final String newID, final String newCourseName) {
        courseID = newID;
        courseName = newCourseName;
    }

    public String getCourseID()
    {
        return (courseID);
    }

    public String getCourseName()
    {
        return (courseName);
    }

}
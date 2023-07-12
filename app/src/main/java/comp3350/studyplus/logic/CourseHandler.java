package comp3350.studyplus.logic;

import java.util.List;

import comp3350.studyplus.application.Services;
import comp3350.studyplus.objects.Course;
import comp3350.studyplus.data.ICoursePersistence;

public class CourseHandler {
    private static final int MAX_LEN_INPUT = 100;
    private ICoursePersistence coursePersistence;
    private List<Course> courses;

    public CourseHandler()
    {
        this.coursePersistence = Services.getCoursePersistence();
        courses = null;
    }

    public CourseHandler(final ICoursePersistence coursePersistence) {
        this();
        this.coursePersistence = coursePersistence;
    }

    public List<Course> getCourses()
    {
        courses = coursePersistence.getCoursesList();
        return courses;
    }

    public Course getCourse(String courseId) {

        Course course = null;
        boolean found = false;

        if (courses == null) {
            courses = coursePersistence.getCoursesList();
        }

        if (courses.size() > 0) {
            for (int i = 0; i < courses.size() && !found; i++) {
                if (courseId.equals(courses.get(i).getCourseId())) {
                    found = true;
                    course = courses.get(i);
                }
            }
        }

        return course;
    }

    public Course createCourse(String courseId, String courseName) {
        Course newCourse = null;
        
        String cleanCourseId = cleanStr(courseId);
        String cleanCourseName = cleanStr(courseName);
        if (validateStr(cleanCourseId) && validateStr(cleanCourseName)) {
            newCourse = new Course(cleanCourseId, cleanCourseName);
        }
        return newCourse;
    }

    private String cleanStr(String str) {
        String cleanStr = str.replaceAll("\\p{Punct}", "").trim();

        return cleanStr;
    }

    private boolean validateStr(String str) {
        return !str.equals("") && str.length() <= MAX_LEN_INPUT;
    }

    public Course insertCourse(Course currentCourse)
    {
        return coursePersistence.insertCourse(currentCourse);
    }

    public Course updateCourse(Course currentCourse)
    {
        return coursePersistence.updateCourse(currentCourse);
    }

    public void deleteCourse(Course currentCourse)
    {
        coursePersistence.deleteCourse(currentCourse);
    }

    public boolean courseExists(Course newCourse) {
        if(getCourse(newCourse.getCourseId()) != null) {
            return true;
        } else {
            return false;
        }
    }
}

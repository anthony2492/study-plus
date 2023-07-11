package comp3350.studyplus.logic;

import java.util.Collections;
import java.util.List;

import comp3350.studyplus.application.Services;
import comp3350.studyplus.objects.Course;
import comp3350.studyplus.data.ICoursePersistence;

public class CourseHandler {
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
}

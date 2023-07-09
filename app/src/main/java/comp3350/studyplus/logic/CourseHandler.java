package comp3350.studyplus.logic;

import java.util.Collections;
import java.util.List;

import comp3350.studyplus.application.Services;
import comp3350.studyplus.objects.Course;
import comp3350.studyplus.data.ICoursePersistence;

public class CourseHandler {
    private ICoursePersistence coursePersistence;
    private List<Course> courses;
    private Course course;
    private int currentCourse;

    public CourseHandler()
    {
        coursePersistence = Services.getCoursePersistence();
        courses = null;
        course = null;
        currentCourse = 0;
    }

    public CourseHandler(final ICoursePersistence coursePersistence) {
        this();
        this.coursePersistence = coursePersistence;
    }

    public List<Course> getCourses()
    {
        courses = coursePersistence.getCourseSequential();
        return Collections.unmodifiableList(courses);
    }

    public Course getSequential()
    {
        String result = null;
        if (courses == null)
        {
            courses = coursePersistence.getCourseSequential();
            currentCourse = 0;
        }
        if (currentCourse < courses.size())
        {
            course = (Course) courses.get(currentCourse);
            currentCourse++;
        }
        else
        {
            courses = null;
            course = null;
            currentCourse = 0;
        }
        return course;
    }

    public Course getRandom(String courseID)
    {
        courses = coursePersistence.getCourseRandom(new Course(courseID));
        currentCourse = 0;
        if (currentCourse < courses.size())
        {
            course = courses.get(currentCourse);
            currentCourse++;
        }
        else
        {
            courses = null;
            course = null;
            currentCourse = 0;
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

package comp3350.studyplus.logic;

import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

import java.util.List;

import comp3350.studyplus.data.stubs.CoursePersistenceStub;
import comp3350.studyplus.objects.Course;

public class CourseHandlerTest {

    private static CourseHandler handler;

    @BeforeClass
    public static void start() {System.out.println("\nStarting tests for CourseHandler"); }

    @Before
    public void setUp() {
        handler = new CourseHandler(new CoursePersistenceStub());
        assertNotNull(handler);
    }

    @Test
    public void testGetCourse_Success() {
        System.out.println("Testing getCourse - Success");

        List<Course> courseList = handler.getCourses();
        Course actualCourse = handler.getCourse("COMP3010");

        assertEquals("COMP3010", actualCourse.getCourseId());
        assertEquals("Distributed Computing", actualCourse.getCourseName());

        System.out.println("Finished testing getCourse - Success");
    }

    @Test
    public void testGetCourse_FailureCourseNotFound() {
        System.out.println("Testing getCourse - FailureCourseNotFound");

        assertNull(handler.getCourse("FAKE1010"));

        System.out.println("Testing getCourse - FailureCourseNotFound");
    }

    @Test
    public void testInsertCourse() {
        System.out.println("Testing insertCourse");

        List<Course> courseList = handler.getCourses();
        int expected = courseList.size() + 1;

        handler.insertCourse(new Course("COMP1020", "Introduction to Computer Science 2"));

        assertEquals(expected, courseList.size());
        System.out.println("Finished Testing insertCourse");
    }

    @Test
    public void testUpdateCourse_Success() {
        System.out.println("Testing updateCourse - Success");

        List<Course> courseList = handler.getCourses();

        courseList.add(new Course("TEST1000", "OldTestingCourse"));
        Course newCourse = new Course("TEST1000", "NewTestingCourse");
        handler.updateCourse(newCourse);

        Course actualCourse = handler.getCourse("TEST1000");
        assertEquals("TEST1000", actualCourse.getCourseId());
        assertEquals("NewTestingCourse", actualCourse.getCourseName());

        System.out.println("Finished testing updateCourse - Success");
    }

    @Test
    public void testUpdateCourse_FailureCourseNotFound() {
        System.out.println("Testing updateCourse - FailureCourseNotFound");

        List<Course> courseList = handler.getCourses();
        Course newCourse = new Course("TEST1000", "NewTestingCourse");
        assertNull(handler.updateCourse(newCourse));

        System.out.println("Finished testing updateCourse - FailureCourseNotFound");
    }

    @Test
    public void testDeleteCourse_Success() {
        System.out.println("Testing deleteCourse - Success");

        List<Course> courseList = handler.getCourses();
        Course newCourse = new Course("FAKE1000", "Fake Course");
        int expected = courseList.size();

        handler.insertCourse(newCourse);
        handler.deleteCourse(newCourse);

        assertEquals(expected, courseList.size());

        System.out.println("Testing deleteCourse - Success");
    }

    @Test
    public void testDeleteCourse_FailureCourseNotFound() {
        System.out.println("Testing deleteCourse - FailureCourseNotFound");

        List<Course> courseList = handler.getCourses();
        Course newCourse = new Course("FAKE1000", "Fake Course");
        int expected = courseList.size();

        handler.deleteCourse(newCourse);

        assertEquals(expected, courseList.size());

        System.out.println("Finished Testing deleteCourses - FailureCourseNotFound");
    }

    @AfterClass
    public static void finish() { System.out.println("Finished tests for CourseHandler");
    }
}

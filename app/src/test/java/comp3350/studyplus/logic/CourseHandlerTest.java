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

        Course actualCourse = handler.getCourse("COMP3010");

        assertEquals("COMP3010", actualCourse.getCourseId());
        assertEquals("Distributed Computing", actualCourse.getCourseName());

        System.out.println("Finished testing getCourse - Success");
    }

    @Test
    public void testGetCourse_FailureCourseNotFound() {
        System.out.println("Testing getCourse - FailureCourseNotFound");

        assertNull(handler.getCourse("FAKE1010"));

        System.out.println("Finished Testing getCourse - FailureCourseNotFound");
    }

    @Test
    public void testCreateCourse_Success() {
        System.out.println("Testing createCourse - Success");

        assertNotNull(handler.createCourse("FAKE1000", "Fake Course"));

        System.out.println("Finished Testing createCourse - Success");
    }

    @Test
    public void testCreateCourse_FailureEmptyAndWhiteSpace() {
        System.out.println("Testing createCourse - FailureEmptyAndWhiteSpace");

        assertNull(handler.createCourse("NONAME", ""));
        assertNull(handler.createCourse("", "NOID"));
        assertNull(handler.createCourse("",""));
        assertNull(handler.createCourse("WHITE SPACE","    "));
        assertNull(handler.createCourse("       ","WHITE SPACE"));
        assertNull(handler.createCourse("       ", "         "));

        System.out.println("Finished testing createCourse - FailureEmptyAndWhiteSpace");
    }

    @Test
    public void testCreateCourse_FailureMaxLength() {
        System.out.println("Testing createCourse - FailureMaxLength");
        // max length is currently 100 characters

        assertNull(handler.createCourse("01234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567891", "101 Characters"));
        assertNull(handler.createCourse("101 Characters", "01234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567891"));
        assertNull(handler.createCourse("01234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567891", "01234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567891"));

        System.out.println("Finished testing createCourse - FailureMaxLength");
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

        Course oldCourse = new Course("TEST1000", "OldTestingCourse");
        courseList.add(oldCourse);
        Course newCourse = new Course("TEST1000", "NewTestingCourse");
        handler.updateCourse(oldCourse, newCourse);

        Course actualCourse = handler.getCourse("TEST1000");
        assertEquals("TEST1000", actualCourse.getCourseId());
        assertEquals("NewTestingCourse", actualCourse.getCourseName());

        System.out.println("Finished testing updateCourse - Success");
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

        System.out.println("Finished Testing deleteCourse - Success");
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

    @Test
    public void testCourseExists_True() {
        System.out.println("Testing courseExist - True");

        Course course = new Course("EXIST","EXIST COURSE");
        handler.insertCourse(course);

        assertTrue(handler.courseExists(course));

        System.out.println("Testing courseExist - True");
    }

    @Test
    public void testCourseExist_False() {
        System.out.println("Testing courseExist - True");

        Course course = new Course("NOTEXIST","NOT EXIST COURSE");

        assertFalse(handler.courseExists(course));

        System.out.println("Testing courseExist - True");
    }

    @AfterClass
    public static void finish() { System.out.println("Finished tests for CourseHandler");
    }
}

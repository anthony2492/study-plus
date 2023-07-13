package comp3350.studyplus.logic;

import static org.junit.Assert.*;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import java.io.File;
import java.io.IOException;
import java.util.List;

import comp3350.studyplus.data.ICoursePersistence;
import comp3350.studyplus.data.hsqldb.CoursePersistenceHSQLDB;
import comp3350.studyplus.objects.Course;
import comp3350.studyplus.util.TestUtils;

public class CourseHandlerIT {
    private static CourseHandler handler;

    private File tempDb;

    @BeforeClass
    public static void start() {System.out.println("\nStarting tests for CourseHandler"); }

    @Before
    public void setUp() throws IOException{
        this.tempDb = TestUtils.copyDB();
        final ICoursePersistence persistence = new CoursePersistenceHSQLDB(this.tempDb.getAbsolutePath().replace(".script", ""));
        this.handler = new CourseHandler(persistence);
        assertNotNull(this.handler);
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
        System.out.println("Testing getCourse - Failure Course Not Found");

        assertNull(handler.getCourse("FAKE1010"));

        System.out.println("Finished Testing getCourse - FailureCourseNotFound");
    }

    @Test
    public void testInsertCourse_Success() {
        System.out.println("Testing insertCourse - Success");

        List<Course> courseList = handler.getCourses();
        int expected = courseList.size() + 1;

        handler.insertCourse(new Course("COMP3010", "Introduction to Computer Science 2"));

        assertEquals(expected, courseList.size());
        System.out.println("Finished Testing insertCourse - Success");
    }

    @Test
    public void testInsertCourse_FailureCourseAlreadyExists() {
        System.out.println("Testing insertCourse - Failure Course Already Exists");

        List<Course> courseList = handler.getCourses();

        Course oldCourse = new Course("TEST1000", "OldTestingCourse");
        courseList.add(oldCourse);
        int expected = courseList.size();
        Course newCourse = new Course("TEST1000", "NewTestingCourse");

        handler.insertCourse(newCourse);

        assertEquals(expected, courseList.size());
        System.out.println("Finished Testing insertCourse - Failure Course Already Exists");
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
    public void testUpdateCourse_FailureCourseIdAlreadyExists() {
        System.out.println("Testing updateCourse - Failure Course Code Already Exists");

        List<Course> courseList = handler.getCourses();

        Course oldCourse = new Course("TEST1000", "OldTestingCourse");
        courseList.add(oldCourse);
        Course newCourse = new Course("TEST1000", "NewTestingCourse");
        Course returnedCourse = handler.updateCourse(oldCourse, newCourse);

        assertNull(returnedCourse);

        System.out.println("Testing updateCourse - Failure Course Code Already Exists");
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


    @After
    public void tearDown() {
        // reset DB
        this.tempDb.delete();
    }

    @AfterClass
    public static void finish() { System.out.println("Finished tests for CourseHandler");
    }
}

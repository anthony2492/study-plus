package comp3350.studyplus.data;

import java.util.List;

import comp3350.studyplus.objects.Course;

public interface ICoursePersistence {
        Course insertCourse(Course currentCourse);

        Course updateCourse(Course currentCourse);

        void deleteCourse(Course currentCourse);

        List<Course> getCoursesList();
}

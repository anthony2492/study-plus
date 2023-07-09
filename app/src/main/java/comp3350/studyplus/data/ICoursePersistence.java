package comp3350.studyplus.data;

import comp3350.studyplus.objects.Course;


public interface ICoursePersistence {
        Course insertCourse(Course currentCourse);

        Course updateCourse(Course currentCourse);

        void deleteCourse(Course currentCourse);
}


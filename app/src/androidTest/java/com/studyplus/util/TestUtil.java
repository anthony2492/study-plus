package com.studyplus.util;

import java.util.List;

import comp3350.studyplus.logic.CourseHandler;
import comp3350.studyplus.logic.QuestionHandler;
import comp3350.studyplus.objects.Course;
import comp3350.studyplus.objects.Question;

public class TestUtil {
    private QuestionHandler questionHandler;
    private CourseHandler courseHandler;

    public TestUtil(){
        courseHandler = new CourseHandler();
        questionHandler = new QuestionHandler();
    }

    public Question getQuestionByPos(int index) {
        return questionHandler.getQuestions().get(index);
    }

    public Course getCourseByPos(int index) {
        return courseHandler.getCourses().get(index);
    }

    public void insertQuestion(String question, String answer) {
        questionHandler.createQuestion(question, answer);
    }

    public int totalQuestion(){
        return questionHandler.getQuestions().size();
    }

    public void deleteQuestion(String question, String answer) {
        List<Question> questionList = questionHandler.getQuestions();
        for(int i = 0; i < questionList.size(); i++) {
            if(questionList.get(i).getQuestion().equals(question) && questionList.get(i).getAnswer().equals(answer)) {
                questionHandler.deleteQuestion(i, questionList.size());
                break;
            }
        }
    }

    public void deleteCourse(String courseCode) {
        Course givenCourse = courseHandler.getCourse(courseCode);
        courseHandler.deleteCourse(givenCourse);
    }

    public int getIndexByCourseCode(String courseCode) {
        List<Course> coursesList = courseHandler.getCourses();
        for(int i = 0; i < coursesList.size(); i++) {
            if(coursesList.get(i).getCourseId().equals(courseCode)) {
                return i;
            }
        }
        return 0;
    }

    public void updateCourse(Course old, Course newCourse) {
        courseHandler.updateCourse(old, newCourse);
    }

    public int totalCourse() {
        return courseHandler.getCourses().size();
    }

    public void addCourse(Course newCourse) {
        courseHandler.addCourse(newCourse);
    }

}

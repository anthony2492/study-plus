package comp3350.studyplus.data.stubs;

import java.util.*;

import comp3350.studyplus.objects.Question;
import comp3350.studyplus.data.QuestionPersistence;

public class QuestionPersistenceStub implements QuestionPersistence {

    private List<Question> questionList;

    public QuestionPersistenceStub() {
        this.questionList = new ArrayList<>();

        Question shortAnsQuestion1 = new Question(1, "What does DNA stand for?", "Deoxyribonucleic Acid");

        Question tFQuestion = new Question(2, "2 is the only even prime number", "true");

        Question shortAnsQuestion2 = new Question(3, "How many bones are in the human body?", "206");

        questionList.add(shortAnsQuestion1);
        questionList.add(tFQuestion);
        questionList.add(shortAnsQuestion2);
    }

    @Override
    public List<Question> getQuestionList() {
        return questionList;
    }

    @Override
    public Question getQuestionById(int questionId) {

        for(int i = 0; i < questionList.size(); i++){
            if(questionList.get(i).getQuestionID() == questionId)
            {
                return questionList.get(i);
            }

        }

        return null;
    }

    @Override
    public Question addQuestion(Question question) {
        int prevSize = questionList.size();
        questionList.add(question);

        if(prevSize >= questionList.size()){
            return null;
        }

        return question;
    }

    @Override
    public Question updateQuestion(int questionId, Question newQuestion) {

        for(int i = 0; i < questionList.size(); i++) {
            if(questionList.get(i).getQuestionID() == questionId) {
                questionList.set(i, newQuestion);
                return newQuestion;
            }
        }

        return null;

    }

    @Override
    public void deleteQuestion(Question question) {
        int index;
        index = questionList.indexOf(question);

        if(index < 0){
            return;
        }

        questionList.remove(index);
    }

    @Override
    public void deleteQuestionById(int questionId) {
        for(int i = 0; i < questionList.size(); i ++) {
            if(questionList.get(i).getQuestionID() == questionId) {
                questionList.remove(i);
                return;
            }
        }
    }

    @Override
    public int getListSize() {
        return questionList.size();
    }
}

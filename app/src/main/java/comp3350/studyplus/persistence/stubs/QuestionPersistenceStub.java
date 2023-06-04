package comp3350.studyplus.persistence.stubs;

import java.util.ArrayList;
import java.util.List;

import comp3350.studyplus.objects.Answer;
import comp3350.studyplus.objects.MultiChoiceQuestion;
import comp3350.studyplus.objects.MultiSelQuestion;
import comp3350.studyplus.objects.Question;
import comp3350.studyplus.objects.ShortAnsQuestion;
import comp3350.studyplus.objects.TFQuestion;
import comp3350.studyplus.persistence.QuestionPersistence;

public class QuestionPersistenceStub implements QuestionPersistence {

    private List<Question> questionList;

    public QuestionPersistenceStub() {
        this.questionList = new ArrayList<>();

        ShortAnsQuestion shortAnsQuestion = new ShortAnsQuestion(1, "What does DNA stand for?" );
        Answer shortAns = new Answer(1,1, "Deoxyribonucleic Acid", true);
        shortAnsQuestion.setAns(shortAns);

        TFQuestion tFQuestion = new TFQuestion(2, "2 is the only even prime number", true);

        MultiChoiceQuestion multiChoiceQuestion = new MultiChoiceQuestion(3, "How many bones are in the human body?");
        Answer multiChoiceAns1 = new Answer(3, 2, "200", false);
        Answer multiChoiceAns2 = new Answer(3, 3, "202", false);
        Answer multiChoiceAns3 = new Answer(3, 4, "203", false);
        Answer multiChoiceAns4 = new Answer(3, 5, "206", true);
        multiChoiceQuestion.addAns(multiChoiceAns1);
        multiChoiceQuestion.addAns(multiChoiceAns2);
        multiChoiceQuestion.addAns(multiChoiceAns3);
        multiChoiceQuestion.addAns(multiChoiceAns4);

        MultiSelQuestion multiSelQuestion = new MultiSelQuestion(4, "Which of the following are provinces?");
        Answer multiSelAns1 = new Answer(4, 6, "Manitoba", true);
        Answer multiSelAns2 = new Answer(4, 7, "Yukon", false);
        Answer multiSelAns3 = new Answer(4, 8, "Ontario", true);
        Answer multiSelAns4 = new Answer(4, 9, "New York", false);
        multiSelQuestion.addAns(multiSelAns1);
        multiSelQuestion.addAns(multiSelAns2);
        multiSelQuestion.addAns(multiSelAns3);
        multiSelQuestion.addAns(multiSelAns4);

        questionList.add(shortAnsQuestion);
        questionList.add(tFQuestion);
        questionList.add(multiChoiceQuestion);
        questionList.add(multiSelQuestion);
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
}

package comp3350.studyplus.logic;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.*;

import comp3350.studyplus.objects.Question;

public class QuizHandler {
    private QuestionHandler questionHandler;
    private List<Question> questionListCopy;
    private Question currentQuestion;
    private int totalQuestion;
    private int currentQuestionIndex;
    private int correctAnswers;

    public QuizHandler() {
        questionHandler = new QuestionHandler();
        questionHandler.getQuestions();
        totalQuestion = questionHandler.getQuestions().size();
        copyQuestionList();
    }

    public Question getCurrentQuestion() {
        return currentQuestion;
    }

    public int getTotalQuestion() {
        return totalQuestion;
    }

    public int getCorrectAnswers() {
        return correctAnswers;
    }

    public int getCurrentQuestionIndex() {
        return currentQuestionIndex;
    }

    public boolean validateAnswer(String answerInput) {
        if (currentQuestion != null && answerInput.equals(currentQuestion.getAnswer())) {
            correctAnswers++;
            return true;
        }
        return false;
    }

    public boolean getNextQuestion() {
        if(questionListCopy.size() == 0) {
            currentQuestion = null;
            return false;
        }

        currentQuestionIndex++;
        int randomIndex = (int) (Math.random() * questionListCopy.size());
        currentQuestion = questionListCopy.get(randomIndex);
        questionListCopy.remove(randomIndex);
        return true;
    }

    public static String booleanToText(boolean bool) {
        if (bool == false) {
            return "Incorrect";
        }
        return "Correct";
    }

    public int getFinalScore() {
        return (int) Math.round( (double)correctAnswers / (double)totalQuestion * 100.0);
    }

    public void copyQuestionList() {
        List<Question> questionList = questionHandler.getQuestions();
        questionListCopy = new ArrayList<Question>();
        for (int i = 0; i < questionList.size(); i++) {
            questionListCopy.add(questionList.get(i));
        }
    }

}

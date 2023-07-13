package comp3350.studyplus.presentation.quiz_game;

import android.os.CountDownTimer;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.concurrent.TimeUnit;

import comp3350.studyplus.logic.QuestionHandler;
import comp3350.studyplus.logic.QuizHandler;

public class QuizGameViewModel extends ViewModel {

    private static final int SEC_PER_QUESTION = 30;
    private final MutableLiveData<String> questionText;
    private final MutableLiveData<String> totalQuestion;
    private final MutableLiveData<String> totalCorrect;
    private QuizHandler quizHandler;
    private boolean lastResult;

    public QuizGameViewModel() {
        quizHandler = new QuizHandler(new QuestionHandler().getQuestions());
        questionText = new MutableLiveData<>();
        totalCorrect = new MutableLiveData<>();
        totalQuestion = new MutableLiveData<>();
        lastResult = true;
        nextQuestion();
    }

    public QuizHandler getQuizHandler() {
        return quizHandler;
    }

    public LiveData<String> getQuestionText() {
        return questionText;
    }

    public LiveData<String> getTotalQuestion() {
        return totalQuestion;
    }

    public LiveData<String> getTotalCorrect() {
        return totalCorrect;
    }


    private void setNextQuestion(boolean displayQuestion) {
        if (displayQuestion) {
            questionText.setValue(quizHandler.getCurrentQuestion().getQuestion());
        }
        else {
            questionText.setValue("Answer : " + quizHandler.getCurrentQuestion().getAnswer());
        }
    }

    private void setTotalQuestion() {
        totalQuestion.setValue("Question: " + quizHandler.getCurrentQuestionIndex() +  "/" + quizHandler.getTotalQuestion());
    }

    private void setTotalCorrect() {
        totalCorrect.setValue("Correct Answers: " + quizHandler.getCorrectAnswers());
    }

    public boolean nextQuestion() {
        if(lastResult == false) {
            //Show Answer
        }

        boolean hasNextQuestion = quizHandler.getNextQuestion();
        if(hasNextQuestion) {
            setTotalQuestion();
            setTotalCorrect();
            setNextQuestion(true);
        }
        return hasNextQuestion;
    }

    public String getAnswerMessage(String userAnswer) {
        lastResult = quizHandler.validateAnswer(userAnswer);
        if(lastResult == true) {
            return "Correct!";
        }
        return "Incorrect";
    }

    public long getTimerLength() {
        return quizHandler.getTotalQuestion() * SEC_PER_QUESTION;
    }
}

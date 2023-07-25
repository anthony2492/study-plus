package comp3350.studyplus.presentation.quiz_game;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import comp3350.studyplus.logic.QuestionHandler;
import comp3350.studyplus.logic.QuizHandler;
import comp3350.studyplus.logic.IQuizHandler;


public class QuizGameViewModel extends ViewModel {

    private static final int SEC_PER_QUESTION = 30;
    private final MutableLiveData<String> questionText;
    private final MutableLiveData<String> totalQuestion;
    private final MutableLiveData<String> totalCorrect;
    private IQuizHandler quizHandler;
    private boolean lastResult;

    public QuizGameViewModel() {
        quizHandler = new QuizHandler(new QuestionHandler().getQuestions());
        questionText = new MutableLiveData<>();
        totalCorrect = new MutableLiveData<>();
        totalQuestion = new MutableLiveData<>();
        lastResult = true;
        nextQuestion();
    }

    public IQuizHandler getQuizHandler() {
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
        if(lastResult) {
            return "Correct!";
        }
        return "Incorrect";
    }

    public long getTimerLength() {
        return quizHandler.getTotalQuestion() * SEC_PER_QUESTION;
    }
}

package comp3350.studyplus.objects;
public class Question {
    private String question;
    private String answer;
    private int questionID;

    public static int questionIDTracker = 1000;

    public Question(String newQuestion, String newAns) {
        this.questionIDTracker++;
        this.questionID = this.questionIDTracker;
        this.question = newQuestion;
        this.answer = newAns;
    }
    public int getQuestionID() {
        return this.questionID;
    }

    public String getAnswer() {
        return this.answer;
    }

    public String getQuestion() {
        return this.question;
    }
}
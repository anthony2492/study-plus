package comp3350.studyplus.objects;
public class Question {
    private String question;
    private String answer;
    private int questionID;

    public Question(int questionId, String newQuestion, String newAns) {
        this.questionID = questionId;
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
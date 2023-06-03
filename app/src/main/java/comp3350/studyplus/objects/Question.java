package comp3350.studyplus.objects;
public abstract class Question {
    private String question;
    private int QID;

    public Question(int newQID, String newQuestion) {
        
        this.QID = newQID;
        this.question = newQuestion;
    } 

    public int getQuestionID() {
        return this.QID;
    }

    public String getQuestion() {
        return this.question;
    }
}
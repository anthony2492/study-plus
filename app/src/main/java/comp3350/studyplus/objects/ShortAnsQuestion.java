package comp3350.studyplus.objects;


public class ShortAnsQuestion extends Question{

    private Answer ans;

    public ShortAnsQuestion(int QID, String question) {
        super(QID, question);
    }

    public void setAns(Answer newAns) {
        this.ans = newAns;
    }

    
    
}

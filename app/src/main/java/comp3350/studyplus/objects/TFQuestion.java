package comp3350.studyplus.objects;
public class TFQuestion extends Question{

    private boolean correct;

    public TFQuestion(int QID, String question) {
        super(QID, question);
    }
    
    public void setAns (boolean ans) {
        this.correct = ans;
    }

    public boolean getAns () {
        return correct;
    }
    
}

package comp3350.studyplus.objects;
public class Answer {
    private int QID;
    private int AID;
    private String ansStr;
    private boolean correct;

    public Answer(int QID, int newAID, String newAns, boolean newCorrect) {
        this.QID = QID;
        this.AID = newAID;
        this.ansStr = newAns;
        this.correct = newCorrect;
    }

    public int getAID() {
        return this.AID;
    }

    public int getQID() {
        return this.QID;
    }

    public boolean getCorrect() {
        return this.correct;
    }
}

package comp3350.studyplus.objects;

import java.util.ArrayList;

public class MultiChoiceQuestion extends Question{

    private ArrayList<Answer> ansList;
    private Answer ans;

    public MultiChoiceQuestion(int QID, String question) {
        super(QID, question);
    }

    public void addAns(Answer newAns) {
        ansList.add(newAns);
    }

    public void setAns(Answer newAns) {
        this.ans = newAns;
    }
}

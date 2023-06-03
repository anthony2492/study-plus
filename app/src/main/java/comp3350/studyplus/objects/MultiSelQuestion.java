package comp3350.studyplus.objects;
import java.util.ArrayList;


public class MultiSelQuestion extends Question{

    private ArrayList<Answer> ansList;
    private ArrayList<Answer> corrAnsList;

    public MultiSelQuestion(int QID, String question) {
        super(QID, question);
    }

    public void addAns(Answer newAns) {
        ansList.add(newAns);
    }

    public void setCorrAnsList(Answer newAns) {
        corrAnsList.add(newAns);
    }
    
}

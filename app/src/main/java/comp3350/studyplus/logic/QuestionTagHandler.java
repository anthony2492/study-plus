package comp3350.studyplus.logic;

import java.util.List;

import comp3350.studyplus.application.Services;
import comp3350.studyplus.data.IQuestionTagPersistence;
import comp3350.studyplus.objects.QuestionTag;

public class QuestionTagHandler {

    private IQuestionTagPersistence questionTagPersistence;
    private List<QuestionTag> questionTags;

    public QuestionTagHandler() {
        this.questionTagPersistence = Services.getQuestionTagPersistence();
        questionTags = null;
    }

}

package comp3350.studyplus.logic;

import java.util.List;

import comp3350.studyplus.application.Services;
import comp3350.studyplus.data.IQuestionTagPersistence;
import comp3350.studyplus.objects.QuestionTag;

public class QuestionTagHandler {

    private int MAX_LEN_INPUT = 100;
    private IQuestionTagPersistence questionTagPersistence;
    private List<QuestionTag> questionTags;

    public QuestionTagHandler() {
        this.questionTagPersistence = Services.getQuestionTagPersistence();
        questionTags = null;
    }

    public QuestionTag createQuestionTag(String tagName) {
        QuestionTag newQuestionTag = null;
        String cleanTagName = cleanStr(tagName);
        if (validateStr(cleanTagName)) {
            newQuestionTag = new QuestionTag(cleanTagName);
        }
        return newQuestionTag;
    }

    public List<QuestionTag> getQuestionTags() {
         questionTags = questionTagPersistence.getQuestionTags();
         return questionTags;
    }

    public QuestionTag getQuestionTag(int tagId) {

        QuestionTag questionTag = null;
        boolean found = false;

        if (questionTagPersistence == null) {
            questionTags = questionTagPersistence.getQuestionTags();
        }

        if (questionTags.size() > 0) {
            for (int i = 0; i < questionTags.size() && !found; i++) {
                if (tagId == questionTags.get(i).getTagId()) {
                    found = true;
                    questionTag = questionTags.get(i);
                }
            }
        }

        return questionTag;
    }

    public QuestionTag addQuestionTag(QuestionTag newTag) {
        return questionTagPersistence.addQuestionTag(newTag);
    }

    public void deleteQuestionTag(QuestionTag tag) {
        questionTagPersistence.deleteQuestionTag(tag);
    }

    private boolean validateStr(String str) {
        return !str.equals("") && str.length() <= MAX_LEN_INPUT;
    }

    private String cleanStr(String str) {
        String cleanStr = str.replaceAll("\\p{Punct}", "").trim();

        return cleanStr;
    }
}

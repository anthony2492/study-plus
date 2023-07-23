package comp3350.studyplus.data;

import java.util.List;

import comp3350.studyplus.objects.QuestionTag;

public interface IQuestionTagPersistence {

    List<QuestionTag> getQuestionTags();

    QuestionTag addQuestionTag(QuestionTag newTag);

    void deleteQuestionTag(QuestionTag tag);
}

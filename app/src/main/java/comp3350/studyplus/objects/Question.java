package comp3350.studyplus.objects;

import java.util.*;
public class Question {
    private String question;
    private String answer;
    private UUID questionID;
    private List<QuestionTag> questionTags;

    public Question(UUID questionId, String newQuestion, String newAns) {
        this.questionID = questionId;
        this.question = newQuestion;
        this.answer = newAns;
        this.questionTags = new ArrayList<>();
    }

    public Question(String newQuestion, String newAns) {
        this.questionID = UUID.randomUUID();
        this.question = newQuestion;
        this.answer = newAns;
        this.questionTags = new ArrayList<>();
    }

    public UUID getQuestionId() {
        return this.questionID;
    }

    public String getAnswer() {
        return this.answer;
    }

    public String getQuestion() {
        return this.question;
    }

    public List<QuestionTag> getQuestionTags() {return this.questionTags;}

    public void addQuestionTag(QuestionTag newTag) {
        if (!questionTags.contains(newTag)) {
            questionTags.add(newTag);
        }
    }

    public void deleteQuestionTag(QuestionTag tag) {
        if (questionTags.contains(tag)) {
            questionTags.remove(tag);
        }
    }

}
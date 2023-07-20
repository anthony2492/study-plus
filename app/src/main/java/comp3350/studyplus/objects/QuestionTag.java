package comp3350.studyplus.objects;

public class QuestionTag {
    private static int numTags = -1;
    private int tagId;
    private String tagName;

    // This constructor is for existing tag ids
    public QuestionTag(final int newId, String newTagName) {
        this.tagId = newId;
        this.tagName = newTagName;
    }

    //This constructor will be used for new tags
    public QuestionTag(String newTagName) {
        this.tagId = setTagId();
        this.tagName = newTagName;
    }

    public int setTagId() {
        numTags++;
        return numTags;
    }

    public int getTagID() {
        return tagId;
    }

    public String getTagName() {
        return tagName;
    }

    public boolean equals(Object obj) {
        boolean result = false;

        if (obj instanceof comp3350.studyplus.objects.QuestionTag) {
            comp3350.studyplus.objects.QuestionTag questionTag = (comp3350.studyplus.objects.QuestionTag) obj;
            result = this.getTagName().equals(questionTag.getTagName());
        }

        return result;
    }
}

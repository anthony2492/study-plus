package comp3350.studyplus.data.hsqldb;

import android.util.Log;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import java.util.ArrayList;
import java.util.List;

import comp3350.studyplus.data.IQuestionTagPersistence;
import comp3350.studyplus.objects.QuestionTag;

public class QuestionTagPersistenceHSQLDB implements IQuestionTagPersistence {

    private List<QuestionTag> questionTagList;
    private final String dbPath;

    public QuestionTagPersistenceHSQLDB(String dbPathName) {
        this.dbPath = dbPathName;
        this.questionTagList = new ArrayList<>();
        loadQuestionTags();
    }

    protected Connection connect() throws SQLException {
        return DriverManager.getConnection("jdbc:hsqldb:file:" + dbPath + ";shutdown=true", "SA", "");
    }

    private QuestionTag fromResultSet(final ResultSet rs) throws SQLException {
        int tagId = rs.getInt("TAGID");
        String tagName = rs.getString("TAGNAME");

        return new QuestionTag(tagId, tagName);
    }

    private void loadQuestionTags() {
        try (final Connection connection = connect()) {
            final Statement statement = connection.createStatement();
            final ResultSet resultSet = statement.executeQuery(
                    "SELECT * FROM TAGS"
            );

            while (resultSet.next()) {
                final QuestionTag questionTag = fromResultSet(resultSet);
                this.questionTagList.add(questionTag);
            }
            resultSet.close();
            statement.close();

        } catch (final SQLException e) {
            Log.e("Connect SQL", e.getMessage() + e.getSQLState());
            e.printStackTrace();
        }
    }

    @Override
    public List<QuestionTag> getQuestionTags() {
        return questionTagList;
    }

    @Override
    public QuestionTag addQuestionTag(QuestionTag newTag) {
        int tagId = newTag.getTagId();
        String tagName = newTag.getTagName();
        try (final Connection connection = connect()) {
            final PreparedStatement statement = connection.prepareStatement(
                    "INSERT INTO TAGS VALUES(?, ?)"
            );
            statement.setInt(1, tagId);
            statement.setString(2, tagName);

            statement.executeUpdate();
            statement.close();

            // adds the question tag to the list
            this.questionTagList.add(newTag);
            return newTag;

        } catch (final SQLException e) {
            Log.e("Connect SQL", e.getMessage() + e.getSQLState());
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void deleteQuestionTag(QuestionTag tag) {
        int tagId = tag.getTagId();
        try (final Connection connection = connect()) {
            final PreparedStatement statement = connection.prepareStatement(
                    "DELETE FROM TAGS WHERE TAGS.TAGID = ?"
            );
            statement.setInt(1, tagId);

            statement.executeUpdate();
            statement.close();

            for (QuestionTag questionTag : questionTagList) {
                if (questionTag.getTagId() == tagId) {
                    questionTagList.remove(questionTag);
                    break;
                }
            }

        } catch (final SQLException e) {
            Log.e("Connect SQL", e.getMessage() + e.getSQLState());
            e.printStackTrace();
        }
    }
}

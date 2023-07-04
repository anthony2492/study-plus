package comp3350.studyplus.data.hsqldb;

import android.util.Log;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import comp3350.studyplus.data.IQuestionPersistence;
import comp3350.studyplus.objects.Question;

public class QuestionPersistenceHSQLDB implements IQuestionPersistence {

    private List<Question> questionList;
    private final String dbPath;

    public QuestionPersistenceHSQLDB(String dbPathName) {
        this.dbPath = dbPathName;
        this.questionList = new ArrayList<>();
        loadQuestions();
    }

    protected Connection connect() throws SQLException {
        return DriverManager.getConnection("jdbc:hsqldb:file:" + dbPath + ";shutdown=true", "SA", "");
    }


    private Question fromResultSet(final ResultSet rs) throws SQLException {
        UUID id = UUID.fromString(rs.getString("QUESTIONID"));
        String question = rs.getString("QUESTION");
        String answer = rs.getString("ANSWER");

        return new Question(id, question, answer);
    }

    private void loadQuestions() {
        try (final Connection connection = connect()) {
            final Statement statement = connection.createStatement();
            final ResultSet resultSet = statement.executeQuery(
                    "SELECT * FROM QUESTIONS"
            );

            while (resultSet.next()) {
                final Question question = fromResultSet(resultSet);
                this.questionList.add(question);
            }
            resultSet.close();
            statement.close();

        } catch (final SQLException e) {
            Log.e("Connect SQL", e.getMessage() + e.getSQLState());
            e.printStackTrace();
        }
    }

    @Override
    public List<Question> getQuestionList() {
        return questionList;
    }

    @Override
    public Question getQuestionById(UUID questionId) {
        try (final Connection connection = connect()) {
            final PreparedStatement statement = connection.prepareStatement(
                    "SELECT * FROM QUESTIONS WHERE QUESTIONS.QUESTIONID = ?"
            );
            statement.setString(1, questionId.toString());
            final ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                return fromResultSet(resultSet);
            }

            resultSet.close();
            statement.close();

        } catch (final SQLException e) {
            Log.e("Connect SQL", e.getMessage() + e.getSQLState());
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Question addQuestion(Question question) {
        try (final Connection connection = connect()) {
            final PreparedStatement statement = connection.prepareStatement(
                    "INSERT INTO QUESTIONS VALUES(?, ?, ?)"
            );
            statement.setString(1, question.getQuestionId().toString());
            statement.setString(2, question.getQuestion());
            statement.setString(3, question.getAnswer());

            statement.executeUpdate();
            statement.close();

            // adds the question to the list
            this.questionList.add(question);
            return question;

        } catch (final SQLException e) {
            Log.e("Connect SQL", e.getMessage() + e.getSQLState());
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Question updateQuestion(UUID questionId, Question newQuestion) {
        try (final Connection connection = connect()) {
            final PreparedStatement statement = connection.prepareStatement(
                    "UPDATE QUESTIONS SET QUESTION = ?, ANSWER = ? WHERE QUESTIONID = ?"
            );
            statement.setString(1, questionId.toString());
            statement.setString(2, newQuestion.getQuestion());
            statement.setString(3, newQuestion.getAnswer());

            statement.executeUpdate();
            statement.close();

            return new Question(questionId, newQuestion.getQuestion(), newQuestion.getAnswer());

        } catch (final SQLException e) {
            Log.e("Connect SQL", e.getMessage() + e.getSQLState());
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void deleteQuestion(Question question) {
        deleteQuestionById(question.getQuestionId());
    }

    @Override
    public void deleteQuestionById(UUID questionId) {
        try (final Connection connection = connect()) {
            final PreparedStatement statement = connection.prepareStatement(
                    "DELETE FROM QUESTIONS WHERE QUESTIONS.QUESTIONID = ?"
            );
            statement.setString(1, questionId.toString());

            statement.executeUpdate();
            statement.close();

            for (Question question : questionList) {
                if (question.getQuestionId().equals(questionId)) {
                    questionList.remove(question);
                    break;
                }
            }

        } catch (final SQLException e) {
            Log.e("Connect SQL", e.getMessage() + e.getSQLState());
            e.printStackTrace();
        }
    }
}

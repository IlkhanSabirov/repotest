package com.interviewprep.repository;

import com.interviewprep.models.Question;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class QuestionsRepositoryJdbcImpl implements QuestionsRepository {

    private static final String SQL_SELECT = "select q.*, t.name as topic_name, l.name as level_name from questions q " +
            "join topics t on t.id = q.topic_id " +
            "join levels l on l.id = q.level_id ";

    private static final String SQL_INSERT = "insert into questions (topic_id, author_id, level_id, text, answer) values (?, ?, ?, ?, ?)";
    private static final String SQL_SELECT_BY_ID = SQL_SELECT + "where q.id = ?";
    private static final String SQL_SELECT_ALL = SQL_SELECT + "order by t.name, q.level_id, q.id";
    private static final String SQL_SELECT_BY_TOPIC = SQL_SELECT + "where q.topic_id = ? order by q.level_id, q.id";
    private static final String SQL_SELECT_BY_ROADMAP = SQL_SELECT +
            "join roadmap_questions rq on rq.question_id = q.id where rq.roadmap_id = ? order by rq.position";
    private static final String SQL_SELECT_NOT_IN_ROADMAP = SQL_SELECT +
            "where q.topic_id = ? and q.id not in (select question_id from roadmap_questions where roadmap_id = ?) " +
            "order by q.level_id, q.id";
    private static final String SQL_UPDATE = "update questions set topic_id = ?, level_id = ?, text = ?, answer = ? where id = ?";
    private static final String SQL_DELETE_PROGRESS = "delete from progress where question_id = ?";
    private static final String SQL_DELETE_FROM_ROADMAPS = "delete from roadmap_questions where question_id = ?";
    private static final String SQL_DELETE = "delete from questions where id = ?";

    private DataSource dataSource;

    public QuestionsRepositoryJdbcImpl(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    private Question mapRow(ResultSet row) throws SQLException {
        return Question.builder()
                .id(row.getLong("id"))
                .topicId(row.getLong("topic_id"))
                .authorId(row.getLong("author_id"))
                .levelId(row.getLong("level_id"))
                .text(row.getString("text"))
                .answer(row.getString("answer"))
                .topicName(row.getString("topic_name"))
                .levelName(row.getString("level_name"))
                .build();
    }

    private List<Question> findList(String sql, Long... params) throws SQLException {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) {
                statement.setLong(i + 1, params[i]);
            }
            try (ResultSet resultSet = statement.executeQuery()) {
                List<Question> result = new ArrayList<>();
                while (resultSet.next()) {
                    result.add(mapRow(resultSet));
                }
                return result;
            }
        }
    }

    @Override
    public void save(Question entity) throws SQLException {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQL_INSERT)) {
            statement.setLong(1, entity.getTopicId());
            statement.setLong(2, entity.getAuthorId());
            statement.setLong(3, entity.getLevelId());
            statement.setString(4, entity.getText());
            statement.setString(5, entity.getAnswer());
            statement.executeUpdate();
        }
    }

    @Override
    public Optional<Question> findById(Long id) throws SQLException {
        List<Question> list = findList(SQL_SELECT_BY_ID, id);
        return list.isEmpty() ? Optional.empty() : Optional.of(list.get(0));
    }

    @Override
    public List<Question> findAll() throws SQLException {
        return findList(SQL_SELECT_ALL);
    }

    @Override
    public List<Question> findByTopic(Long topicId) throws SQLException {
        return findList(SQL_SELECT_BY_TOPIC, topicId);
    }

    @Override
    public List<Question> findByRoadmap(Long roadmapId) throws SQLException {
        return findList(SQL_SELECT_BY_ROADMAP, roadmapId);
    }

    @Override
    public List<Question> findByTopicNotInRoadmap(Long topicId, Long roadmapId) throws SQLException {
        return findList(SQL_SELECT_NOT_IN_ROADMAP, topicId, roadmapId);
    }

    @Override
    public void update(Question entity) throws SQLException {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQL_UPDATE)) {
            statement.setLong(1, entity.getTopicId());
            statement.setLong(2, entity.getLevelId());
            statement.setString(3, entity.getText());
            statement.setString(4, entity.getAnswer());
            statement.setLong(5, entity.getId());
            statement.executeUpdate();
        }
    }

    // вопрос удаляется вместе с прогрессом и ссылками из роадмапов, в одной транзакции
    @Override
    public void delete(Long id) throws SQLException {
        try (Connection connection = dataSource.getConnection()) {
            connection.setAutoCommit(false);
            try (PreparedStatement deleteProgress = connection.prepareStatement(SQL_DELETE_PROGRESS);
                 PreparedStatement deleteFromRoadmaps = connection.prepareStatement(SQL_DELETE_FROM_ROADMAPS);
                 PreparedStatement deleteQuestion = connection.prepareStatement(SQL_DELETE)) {
                deleteProgress.setLong(1, id);
                deleteProgress.executeUpdate();
                deleteFromRoadmaps.setLong(1, id);
                deleteFromRoadmaps.executeUpdate();
                deleteQuestion.setLong(1, id);
                deleteQuestion.executeUpdate();
                connection.commit();
            } catch (SQLException e) {
                connection.rollback();
                throw e;
            }
        }
    }
}

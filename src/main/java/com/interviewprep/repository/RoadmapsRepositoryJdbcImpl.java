package com.interviewprep.repository;

import com.interviewprep.models.Roadmap;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class RoadmapsRepositoryJdbcImpl implements RoadmapsRepository {

    private static final String SQL_SELECT = "select r.*, t.name as topic_name, l.name as level_name from roadmaps r " +
            "join topics t on t.id = r.topic_id " +
            "join levels l on l.id = r.level_id ";

    private static final String SQL_INSERT = "insert into roadmaps (topic_id, level_id, author_id, name, description) values (?, ?, ?, ?, ?)";
    private static final String SQL_SELECT_BY_ID = SQL_SELECT + "where r.id = ?";
    private static final String SQL_SELECT_ALL = SQL_SELECT + "order by t.name, r.level_id, r.name";
    private static final String SQL_UPDATE = "update roadmaps set topic_id = ?, level_id = ?, name = ?, description = ? where id = ?";
    private static final String SQL_DELETE_QUESTIONS = "delete from roadmap_questions where roadmap_id = ?";
    private static final String SQL_DELETE = "delete from roadmaps where id = ?";
    private static final String SQL_ADD_QUESTION = "insert into roadmap_questions (roadmap_id, question_id, position) " +
            "select ?, ?, coalesce(max(position), 0) + 1 from roadmap_questions where roadmap_id = ?";
    private static final String SQL_REMOVE_QUESTION = "delete from roadmap_questions where roadmap_id = ? and question_id = ?";

    private DataSource dataSource;

    public RoadmapsRepositoryJdbcImpl(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    private Roadmap mapRow(ResultSet row) throws SQLException {
        return Roadmap.builder()
                .id(row.getLong("id"))
                .topicId(row.getLong("topic_id"))
                .levelId(row.getLong("level_id"))
                .authorId(row.getLong("author_id"))
                .name(row.getString("name"))
                .description(row.getString("description"))
                .topicName(row.getString("topic_name"))
                .levelName(row.getString("level_name"))
                .build();
    }

    @Override
    public void save(Roadmap entity) throws SQLException {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQL_INSERT)) {
            statement.setLong(1, entity.getTopicId());
            statement.setLong(2, entity.getLevelId());
            statement.setLong(3, entity.getAuthorId());
            statement.setString(4, entity.getName());
            statement.setString(5, entity.getDescription());
            statement.executeUpdate();
        }
    }

    @Override
    public Optional<Roadmap> findById(Long id) throws SQLException {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQL_SELECT_BY_ID)) {
            statement.setLong(1, id);
            try (ResultSet resultSet = statement.executeQuery()) {
                return resultSet.next() ? Optional.of(mapRow(resultSet)) : Optional.empty();
            }
        }
    }

    @Override
    public List<Roadmap> findAll() throws SQLException {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQL_SELECT_ALL);
             ResultSet resultSet = statement.executeQuery()) {
            List<Roadmap> result = new ArrayList<>();
            while (resultSet.next()) {
                result.add(mapRow(resultSet));
            }
            return result;
        }
    }

    @Override
    public void update(Roadmap entity) throws SQLException {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQL_UPDATE)) {
            statement.setLong(1, entity.getTopicId());
            statement.setLong(2, entity.getLevelId());
            statement.setString(3, entity.getName());
            statement.setString(4, entity.getDescription());
            statement.setLong(5, entity.getId());
            statement.executeUpdate();
        }
    }

    // сначала удаляем связи M2M, потом сам роадмап
    @Override
    public void delete(Long id) throws SQLException {
        try (Connection connection = dataSource.getConnection()) {
            connection.setAutoCommit(false);
            try (PreparedStatement deleteQuestions = connection.prepareStatement(SQL_DELETE_QUESTIONS);
                 PreparedStatement deleteRoadmap = connection.prepareStatement(SQL_DELETE)) {
                deleteQuestions.setLong(1, id);
                deleteQuestions.executeUpdate();
                deleteRoadmap.setLong(1, id);
                deleteRoadmap.executeUpdate();
                connection.commit();
            } catch (SQLException e) {
                connection.rollback();
                throw e;
            }
        }
    }

    @Override
    public void addQuestion(Long roadmapId, Long questionId) throws SQLException {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQL_ADD_QUESTION)) {
            statement.setLong(1, roadmapId);
            statement.setLong(2, questionId);
            statement.setLong(3, roadmapId);
            statement.executeUpdate();
        }
    }

    @Override
    public void removeQuestion(Long roadmapId, Long questionId) throws SQLException {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQL_REMOVE_QUESTION)) {
            statement.setLong(1, roadmapId);
            statement.setLong(2, questionId);
            statement.executeUpdate();
        }
    }
}

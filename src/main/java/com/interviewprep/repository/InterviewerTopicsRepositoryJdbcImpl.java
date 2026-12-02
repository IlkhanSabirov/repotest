package com.interviewprep.repository;

import com.interviewprep.models.InterviewerTopic;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InterviewerTopicsRepositoryJdbcImpl implements InterviewerTopicsRepository {

    private static final String SQL_SELECT = "select it.*, t.name as topic_name, l.name as level_name from interviewer_topics it " +
            "join topics t on t.id = it.topic_id " +
            "join levels l on l.id = it.level_id ";
    private static final String SQL_SELECT_BY_INTERVIEWER = SQL_SELECT + "where it.interviewer_id = ? order by t.name";
    private static final String SQL_SELECT_ONE = SQL_SELECT + "where it.interviewer_id = ? and it.topic_id = ?";
    private static final String SQL_UPSERT = "insert into interviewer_topics (interviewer_id, topic_id, level_id) values (?, ?, ?) " +
            "on conflict (interviewer_id, topic_id) do update set level_id = excluded.level_id";
    private static final String SQL_DELETE = "delete from interviewer_topics where interviewer_id = ? and topic_id = ?";

    private DataSource dataSource;

    public InterviewerTopicsRepositoryJdbcImpl(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    private InterviewerTopic mapRow(ResultSet row) throws SQLException {
        return InterviewerTopic.builder()
                .interviewerId(row.getLong("interviewer_id"))
                .topicId(row.getLong("topic_id"))
                .levelId(row.getLong("level_id"))
                .topicName(row.getString("topic_name"))
                .levelName(row.getString("level_name"))
                .build();
    }

    @Override
    public List<InterviewerTopic> findByInterviewer(Long interviewerId) throws SQLException {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQL_SELECT_BY_INTERVIEWER)) {
            statement.setLong(1, interviewerId);
            try (ResultSet resultSet = statement.executeQuery()) {
                List<InterviewerTopic> result = new ArrayList<>();
                while (resultSet.next()) {
                    result.add(mapRow(resultSet));
                }
                return result;
            }
        }
    }

    @Override
    public Optional<InterviewerTopic> find(Long interviewerId, Long topicId) throws SQLException {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQL_SELECT_ONE)) {
            statement.setLong(1, interviewerId);
            statement.setLong(2, topicId);
            try (ResultSet resultSet = statement.executeQuery()) {
                return resultSet.next() ? Optional.of(mapRow(resultSet)) : Optional.empty();
            }
        }
    }

    @Override
    public void saveOrUpdate(InterviewerTopic interviewerTopic) throws SQLException {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQL_UPSERT)) {
            statement.setLong(1, interviewerTopic.getInterviewerId());
            statement.setLong(2, interviewerTopic.getTopicId());
            statement.setLong(3, interviewerTopic.getLevelId());
            statement.executeUpdate();
        }
    }

    @Override
    public void delete(Long interviewerId, Long topicId) throws SQLException {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQL_DELETE)) {
            statement.setLong(1, interviewerId);
            statement.setLong(2, topicId);
            statement.executeUpdate();
        }
    }
}

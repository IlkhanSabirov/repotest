package com.interviewprep.repository;

import com.interviewprep.dto.TopicProgress;
import com.interviewprep.models.Progress;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProgressRepositoryJdbcImpl implements ProgressRepository {

    private static final String SQL_SELECT_BY_USER = "select * from progress where user_id = ?";
    private static final String SQL_UPSERT = "insert into progress (user_id, question_id, status) values (?, ?, ?) " +
            "on conflict (user_id, question_id) do update set status = excluded.status";
    private static final String SQL_COUNT_BY_TOPICS = "select t.id, t.name, count(q.id) as total, " +
            "count(p.question_id) filter (where p.status = 'LEARNED') as learned " +
            "from topics t " +
            "join questions q on q.topic_id = t.id " +
            "left join progress p on p.question_id = q.id and p.user_id = ? " +
            "group by t.id, t.name order by t.name";

    private DataSource dataSource;

    public ProgressRepositoryJdbcImpl(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public List<Progress> findByUser(Long userId) throws SQLException {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQL_SELECT_BY_USER)) {
            statement.setLong(1, userId);
            try (ResultSet resultSet = statement.executeQuery()) {
                List<Progress> result = new ArrayList<>();
                while (resultSet.next()) {
                    result.add(Progress.builder()
                            .userId(resultSet.getLong("user_id"))
                            .questionId(resultSet.getLong("question_id"))
                            .status(resultSet.getString("status"))
                            .build());
                }
                return result;
            }
        }
    }

    @Override
    public void saveOrUpdate(Progress progress) throws SQLException {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQL_UPSERT)) {
            statement.setLong(1, progress.getUserId());
            statement.setLong(2, progress.getQuestionId());
            statement.setString(3, progress.getStatus());
            statement.executeUpdate();
        }
    }

    @Override
    public List<TopicProgress> countByTopics(Long userId) throws SQLException {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQL_COUNT_BY_TOPICS)) {
            statement.setLong(1, userId);
            try (ResultSet resultSet = statement.executeQuery()) {
                List<TopicProgress> result = new ArrayList<>();
                while (resultSet.next()) {
                    int total = resultSet.getInt("total");
                    int learned = resultSet.getInt("learned");
                    result.add(TopicProgress.builder()
                            .topicId(resultSet.getLong("id"))
                            .topicName(resultSet.getString("name"))
                            .total(total)
                            .learned(learned)
                            .percent(total == 0 ? 0 : learned * 100 / total)
                            .build());
                }
                return result;
            }
        }
    }
}

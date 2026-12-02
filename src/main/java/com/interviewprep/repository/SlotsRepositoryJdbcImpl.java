package com.interviewprep.repository;

import com.interviewprep.models.Slot;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SlotsRepositoryJdbcImpl implements SlotsRepository {

    private static final String SQL_SELECT = "select s.*, t.name as topic_name, l.name as level_name, " +
            "u.name as interviewer_name, i.status as interview_status, c.name as candidate_name " +
            "from slots s " +
            "join topics t on t.id = s.topic_id " +
            "join levels l on l.id = s.level_id " +
            "join users u on u.id = s.interviewer_id " +
            "left join interviews i on i.slot_id = s.id " +
            "left join users c on c.id = i.candidate_id ";

    private static final String SQL_INSERT = "insert into slots (interviewer_id, topic_id, level_id, start_time, end_time) values (?, ?, ?, ?, ?)";
    private static final String SQL_SELECT_BY_ID = SQL_SELECT + "where s.id = ?";
    private static final String SQL_SELECT_FREE = SQL_SELECT + "where i.id is null and s.start_time > ? order by s.start_time";
    private static final String SQL_SELECT_FREE_BY_TOPIC = SQL_SELECT + "where i.id is null and s.start_time > ? and s.topic_id = ? order by s.start_time";
    private static final String SQL_SELECT_BY_INTERVIEWER = SQL_SELECT + "where s.interviewer_id = ? order by s.start_time desc";

    private DataSource dataSource;

    public SlotsRepositoryJdbcImpl(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    private Slot mapRow(ResultSet row) throws SQLException {
        return Slot.builder()
                .id(row.getLong("id"))
                .interviewerId(row.getLong("interviewer_id"))
                .topicId(row.getLong("topic_id"))
                .levelId(row.getLong("level_id"))
                .startTime(row.getObject("start_time", LocalDateTime.class))
                .endTime(row.getObject("end_time", LocalDateTime.class))
                .topicName(row.getString("topic_name"))
                .levelName(row.getString("level_name"))
                .interviewerName(row.getString("interviewer_name"))
                .interviewStatus(row.getString("interview_status"))
                .candidateName(row.getString("candidate_name"))
                .build();
    }

    private List<Slot> readList(PreparedStatement statement) throws SQLException {
        try (ResultSet resultSet = statement.executeQuery()) {
            List<Slot> result = new ArrayList<>();
            while (resultSet.next()) {
                result.add(mapRow(resultSet));
            }
            return result;
        }
    }

    @Override
    public void save(Slot slot) throws SQLException {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQL_INSERT)) {
            statement.setLong(1, slot.getInterviewerId());
            statement.setLong(2, slot.getTopicId());
            statement.setLong(3, slot.getLevelId());
            statement.setObject(4, slot.getStartTime());
            statement.setObject(5, slot.getEndTime());
            statement.executeUpdate();
        }
    }

    @Override
    public Optional<Slot> findById(Long id) throws SQLException {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQL_SELECT_BY_ID)) {
            statement.setLong(1, id);
            List<Slot> list = readList(statement);
            return list.isEmpty() ? Optional.empty() : Optional.of(list.get(0));
        }
    }

    @Override
    public List<Slot> findFree(Long topicId) throws SQLException {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(topicId == null ? SQL_SELECT_FREE : SQL_SELECT_FREE_BY_TOPIC)) {
            statement.setObject(1, LocalDateTime.now());
            if (topicId != null) {
                statement.setLong(2, topicId);
            }
            return readList(statement);
        }
    }

    @Override
    public List<Slot> findByInterviewer(Long interviewerId) throws SQLException {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQL_SELECT_BY_INTERVIEWER)) {
            statement.setLong(1, interviewerId);
            return readList(statement);
        }
    }
}

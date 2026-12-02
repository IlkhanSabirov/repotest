package com.interviewprep.repository;

import com.interviewprep.models.Interview;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InterviewsRepositoryJdbcImpl implements InterviewsRepository {

    private static final String SQL_SELECT = "select i.*, s.interviewer_id, s.start_time, " +
            "t.name as topic_name, l.name as level_name, " +
            "iu.name as interviewer_name, cu.name as candidate_name, cu.email as candidate_email, " +
            "rl.name as result_level_name, (r.id is not null) as has_resume " +
            "from interviews i " +
            "join slots s on s.id = i.slot_id " +
            "join topics t on t.id = s.topic_id " +
            "join levels l on l.id = s.level_id " +
            "join users iu on iu.id = s.interviewer_id " +
            "join users cu on cu.id = i.candidate_id " +
            "left join levels rl on rl.id = i.result_level_id " +
            "left join resumes r on r.user_id = i.candidate_id ";

    private static final String SQL_INSERT = "insert into interviews (slot_id, candidate_id, status) values (?, ?, ?)";
    private static final String SQL_SELECT_BY_ID = SQL_SELECT + "where i.id = ?";
    private static final String SQL_SELECT_BY_CANDIDATE = SQL_SELECT + "where i.candidate_id = ? order by s.start_time desc";
    private static final String SQL_SELECT_BY_INTERVIEWER = SQL_SELECT + "where s.interviewer_id = ? order by s.start_time desc";
    private static final String SQL_UPDATE_STATUS = "update interviews set status = ? where id = ?";
    private static final String SQL_COMPLETE = "update interviews set status = 'COMPLETED', result_level_id = ?, feedback = ? where id = ?";
    private static final String SQL_EXISTS = "select 1 from interviews i join slots s on s.id = i.slot_id " +
            "where s.interviewer_id = ? and i.candidate_id = ?";

    private DataSource dataSource;

    public InterviewsRepositoryJdbcImpl(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    private Interview mapRow(ResultSet row) throws SQLException {
        long resultLevelId = row.getLong("result_level_id");

        Long resultLevel = row.wasNull() ? null : resultLevelId;
        return Interview.builder()
                .id(row.getLong("id"))
                .slotId(row.getLong("slot_id"))
                .candidateId(row.getLong("candidate_id"))
                .interviewerId(row.getLong("interviewer_id"))
                .resultLevelId(resultLevel)
                .status(row.getString("status"))
                .feedback(row.getString("feedback"))
                .startTime(row.getObject("start_time", LocalDateTime.class))
                .topicName(row.getString("topic_name"))
                .levelName(row.getString("level_name"))
                .interviewerName(row.getString("interviewer_name"))
                .candidateName(row.getString("candidate_name"))
                .candidateEmail(row.getString("candidate_email"))
                .resultLevelName(row.getString("result_level_name"))
                .candidateHasResume(row.getBoolean("has_resume"))
                .build();
    }

    private List<Interview> findList(String sql, Long param) throws SQLException {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, param);
            try (ResultSet resultSet = statement.executeQuery()) {
                List<Interview> result = new ArrayList<>();
                while (resultSet.next()) {
                    result.add(mapRow(resultSet));
                }
                return result;
            }
        }
    }

    @Override
    public void save(Interview interview) throws SQLException {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQL_INSERT)) {
            statement.setLong(1, interview.getSlotId());
            statement.setLong(2, interview.getCandidateId());
            statement.setString(3, interview.getStatus());
            statement.executeUpdate();
        }
    }

    @Override
    public Optional<Interview> findById(Long id) throws SQLException {
        List<Interview> list = findList(SQL_SELECT_BY_ID, id);
        return list.isEmpty() ? Optional.empty() : Optional.of(list.get(0));
    }

    @Override
    public List<Interview> findByCandidate(Long candidateId) throws SQLException {
        return findList(SQL_SELECT_BY_CANDIDATE, candidateId);
    }

    @Override
    public List<Interview> findByInterviewer(Long interviewerId) throws SQLException {
        return findList(SQL_SELECT_BY_INTERVIEWER, interviewerId);
    }

    @Override
    public void updateStatus(Long id, String status) throws SQLException {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQL_UPDATE_STATUS)) {
            statement.setString(1, status);
            statement.setLong(2, id);
            statement.executeUpdate();
        }
    }

    @Override
    public void complete(Long id, Long resultLevelId, String feedback) throws SQLException {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQL_COMPLETE)) {
            statement.setLong(1, resultLevelId);
            statement.setString(2, feedback);
            statement.setLong(3, id);
            statement.executeUpdate();
        }
    }

    @Override
    public boolean existsByInterviewerAndCandidate(Long interviewerId, Long candidateId) throws SQLException {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQL_EXISTS)) {
            statement.setLong(1, interviewerId);
            statement.setLong(2, candidateId);
            try (ResultSet resultSet = statement.executeQuery()) {
                return resultSet.next();
            }
        }
    }
}

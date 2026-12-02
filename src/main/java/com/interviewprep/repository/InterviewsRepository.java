package com.interviewprep.repository;

import com.interviewprep.models.Interview;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface InterviewsRepository {
    void save(Interview interview) throws SQLException;

    Optional<Interview> findById(Long id) throws SQLException;

    List<Interview> findByCandidate(Long candidateId) throws SQLException;

    List<Interview> findByInterviewer(Long interviewerId) throws SQLException;

    void updateStatus(Long id, String status) throws SQLException;

    void complete(Long id, Long resultLevelId, String feedback) throws SQLException;

    boolean existsByInterviewerAndCandidate(Long interviewerId, Long candidateId) throws SQLException;
}

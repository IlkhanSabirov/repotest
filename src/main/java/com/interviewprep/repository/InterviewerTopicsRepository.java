package com.interviewprep.repository;

import com.interviewprep.models.InterviewerTopic;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface InterviewerTopicsRepository {
    List<InterviewerTopic> findByInterviewer(Long interviewerId) throws SQLException;

    Optional<InterviewerTopic> find(Long interviewerId, Long topicId) throws SQLException;

    void saveOrUpdate(InterviewerTopic interviewerTopic) throws SQLException;

    void delete(Long interviewerId, Long topicId) throws SQLException;
}

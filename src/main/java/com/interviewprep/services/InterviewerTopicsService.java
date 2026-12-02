package com.interviewprep.services;

import com.interviewprep.models.InterviewerTopic;

import java.sql.SQLException;
import java.util.List;

public interface InterviewerTopicsService {
    List<InterviewerTopic> getByInterviewer(Long interviewerId) throws SQLException;

    void assign(Long interviewerId, Long topicId, Long levelId) throws SQLException, ValidationException;

    void remove(Long interviewerId, Long topicId) throws SQLException, ValidationException;
}

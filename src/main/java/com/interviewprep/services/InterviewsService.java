package com.interviewprep.services;

import com.interviewprep.models.Interview;

import java.sql.SQLException;
import java.util.List;

public interface InterviewsService {
    List<Interview> getByCandidate(Long candidateId) throws SQLException;

    List<Interview> getByInterviewer(Long interviewerId) throws SQLException;

    void book(Long candidateId, Long slotId) throws SQLException, ValidationException;

    void cancel(Long candidateId, Long interviewId) throws SQLException, ValidationException;

    void complete(Long interviewerId, Long interviewId, Long resultLevelId, String feedback)
            throws SQLException, ValidationException;
}

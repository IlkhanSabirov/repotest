package com.interviewprep.services;

import com.interviewprep.models.Slot;

import java.sql.SQLException;
import java.util.List;

public interface SlotsService {
    List<Slot> getFree(Long topicId) throws SQLException;

    List<Slot> getByInterviewer(Long interviewerId) throws SQLException;

    void create(Long interviewerId, Long topicId, Long levelId, String start, String end)
            throws SQLException, ValidationException;
}

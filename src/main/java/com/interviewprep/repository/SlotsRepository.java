package com.interviewprep.repository;

import com.interviewprep.models.Slot;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface SlotsRepository {
    void save(Slot slot) throws SQLException;

    Optional<Slot> findById(Long id) throws SQLException;

    List<Slot> findFree(Long topicId) throws SQLException;

    List<Slot> findByInterviewer(Long interviewerId) throws SQLException;
}

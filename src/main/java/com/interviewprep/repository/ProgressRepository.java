package com.interviewprep.repository;

import com.interviewprep.dto.TopicProgress;
import com.interviewprep.models.Progress;

import java.sql.SQLException;
import java.util.List;

public interface ProgressRepository {
    List<Progress> findByUser(Long userId) throws SQLException;

    void saveOrUpdate(Progress progress) throws SQLException;

    List<TopicProgress> countByTopics(Long userId) throws SQLException;
}

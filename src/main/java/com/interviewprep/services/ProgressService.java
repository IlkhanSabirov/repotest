package com.interviewprep.services;

import com.interviewprep.dto.ProgressRequest;
import com.interviewprep.dto.ProgressStats;
import com.interviewprep.dto.TopicProgress;
import com.interviewprep.models.Question;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public interface ProgressService {
    Map<Long, String> getStatuses(Long userId) throws SQLException;

    ProgressStats getStats(Map<Long, String> statuses, List<Question> questions);

    ProgressStats updateStatus(Long userId, ProgressRequest request) throws SQLException, ValidationException;

    List<TopicProgress> getTopicsProgress(Long userId) throws SQLException;
}

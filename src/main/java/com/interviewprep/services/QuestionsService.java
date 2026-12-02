package com.interviewprep.services;

import com.interviewprep.models.Question;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface QuestionsService {
    List<Question> getAll() throws SQLException;

    List<Question> getByTopic(Long topicId) throws SQLException;

    List<Question> getByRoadmap(Long roadmapId) throws SQLException;

    List<Question> getNotInRoadmap(Long topicId, Long roadmapId) throws SQLException;

    Optional<Question> getById(Long id) throws SQLException;

    void create(Long authorId, Long topicId, Long levelId, String text, String answer) throws SQLException, ValidationException;

    void update(Long id, Long topicId, Long levelId, String text, String answer) throws SQLException, ValidationException;

    void delete(Long id) throws SQLException, ValidationException;
}

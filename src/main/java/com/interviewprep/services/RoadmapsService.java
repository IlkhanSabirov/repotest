package com.interviewprep.services;

import com.interviewprep.models.Roadmap;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface RoadmapsService {
    List<Roadmap> getAll() throws SQLException;

    Optional<Roadmap> getById(Long id) throws SQLException;

    void create(Long authorId, Long topicId, Long levelId, String name, String description) throws SQLException, ValidationException;

    void update(Long id, Long topicId, Long levelId, String name, String description) throws SQLException, ValidationException;

    void delete(Long id) throws SQLException, ValidationException;

    void addQuestion(Long roadmapId, Long questionId) throws SQLException, ValidationException;

    void removeQuestion(Long roadmapId, Long questionId) throws SQLException, ValidationException;
}

package com.interviewprep.services;

import com.interviewprep.models.Topic;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface TopicsService {
    List<Topic> getAll() throws SQLException;

    Optional<Topic> getById(Long id) throws SQLException;

    void create(String name, String description) throws SQLException, ValidationException;

    void update(Long id, String name, String description) throws SQLException, ValidationException;

    void delete(Long id) throws SQLException, ValidationException;
}

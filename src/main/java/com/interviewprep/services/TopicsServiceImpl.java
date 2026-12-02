package com.interviewprep.services;

import com.interviewprep.models.Topic;
import com.interviewprep.repository.TopicsRepository;
import com.interviewprep.utils.SqlErrors;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class TopicsServiceImpl implements TopicsService {

    private TopicsRepository topicsRepository;

    public TopicsServiceImpl(TopicsRepository topicsRepository) {
        this.topicsRepository = topicsRepository;
    }

    @Override
    public List<Topic> getAll() throws SQLException {
        return topicsRepository.findAll();
    }

    @Override
    public Optional<Topic> getById(Long id) throws SQLException {
        return id == null ? Optional.empty() : topicsRepository.findById(id);
    }

    @Override
    public void create(String name, String description) throws SQLException, ValidationException {
        validate(name);
        try {
            topicsRepository.save(Topic.builder().name(name.trim()).description(description).build());
        } catch (SQLException e) {
            throw translate(e);
        }
    }

    @Override
    public void update(Long id, String name, String description) throws SQLException, ValidationException {
        validate(name);
        Topic topic = getById(id).orElseThrow(() -> new ValidationException("Тема не найдена"));
        topic.setName(name.trim());
        topic.setDescription(description);
        try {
            topicsRepository.update(topic);
        } catch (SQLException e) {
            throw translate(e);
        }
    }

    @Override
    public void delete(Long id) throws SQLException, ValidationException {
        if (id == null) {
            throw new ValidationException("Тема не найдена");
        }
        try {
            topicsRepository.delete(id);
        } catch (SQLException e) {
            throw translate(e);
        }
    }

    private void validate(String name) throws ValidationException {
        if (name == null || name.trim().isEmpty()) {
            throw new ValidationException("Введите название темы");
        }
        if (name.trim().length() > 100) {
            throw new ValidationException("Название не длиннее 100 символов");
        }
    }

    private SQLException translate(SQLException e) throws ValidationException {
        if (SqlErrors.isUniqueViolation(e)) {
            throw new ValidationException("Тема с таким названием уже есть");
        }
        if (SqlErrors.isForeignKeyViolation(e)) {
            throw new ValidationException("Нельзя удалить тему: к ней привязаны вопросы, роадмапы, слоты или интервьюеры");
        }
        return e;
    }
}

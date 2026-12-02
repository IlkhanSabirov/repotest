package com.interviewprep.services;

import com.interviewprep.models.Question;
import com.interviewprep.repository.QuestionsRepository;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class QuestionsServiceImpl implements QuestionsService {

    private QuestionsRepository questionsRepository;

    public QuestionsServiceImpl(QuestionsRepository questionsRepository) {
        this.questionsRepository = questionsRepository;
    }

    @Override
    public List<Question> getAll() throws SQLException {
        return questionsRepository.findAll();
    }

    @Override
    public List<Question> getByTopic(Long topicId) throws SQLException {
        return questionsRepository.findByTopic(topicId);
    }

    @Override
    public List<Question> getByRoadmap(Long roadmapId) throws SQLException {
        return questionsRepository.findByRoadmap(roadmapId);
    }

    @Override
    public List<Question> getNotInRoadmap(Long topicId, Long roadmapId) throws SQLException {
        return questionsRepository.findByTopicNotInRoadmap(topicId, roadmapId);
    }

    @Override
    public Optional<Question> getById(Long id) throws SQLException {
        return id == null ? Optional.empty() : questionsRepository.findById(id);
    }

    @Override
    public void create(Long authorId, Long topicId, Long levelId, String text, String answer)
            throws SQLException, ValidationException {
        validate(topicId, levelId, text, answer);
        questionsRepository.save(Question.builder()
                .authorId(authorId)
                .topicId(topicId)
                .levelId(levelId)
                .text(text.trim())
                .answer(answer.trim())
                .build());
    }

    @Override
    public void update(Long id, Long topicId, Long levelId, String text, String answer)
            throws SQLException, ValidationException {
        validate(topicId, levelId, text, answer);
        Question question = getById(id).orElseThrow(() -> new ValidationException("Вопрос не найден"));
        question.setTopicId(topicId);
        question.setLevelId(levelId);
        question.setText(text.trim());
        question.setAnswer(answer.trim());
        questionsRepository.update(question);
    }

    @Override
    public void delete(Long id) throws SQLException, ValidationException {
        if (id == null) {
            throw new ValidationException("Вопрос не найден");
        }
        questionsRepository.delete(id);
    }

    private void validate(Long topicId, Long levelId, String text, String answer) throws ValidationException {
        if (topicId == null) {
            throw new ValidationException("Выберите тему");
        }
        if (levelId == null) {
            throw new ValidationException("Выберите уровень");
        }
        if (text == null || text.trim().isEmpty()) {
            throw new ValidationException("Введите текст вопроса");
        }
        if (answer == null || answer.trim().isEmpty()) {
            throw new ValidationException("Введите ответ");
        }
    }
}

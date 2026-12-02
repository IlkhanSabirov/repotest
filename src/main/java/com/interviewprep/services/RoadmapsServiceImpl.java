package com.interviewprep.services;

import com.interviewprep.models.Question;
import com.interviewprep.models.Roadmap;
import com.interviewprep.repository.QuestionsRepository;
import com.interviewprep.repository.RoadmapsRepository;
import com.interviewprep.utils.SqlErrors;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class RoadmapsServiceImpl implements RoadmapsService {

    private RoadmapsRepository roadmapsRepository;
    private QuestionsRepository questionsRepository;

    public RoadmapsServiceImpl(RoadmapsRepository roadmapsRepository, QuestionsRepository questionsRepository) {
        this.roadmapsRepository = roadmapsRepository;
        this.questionsRepository = questionsRepository;
    }

    @Override
    public List<Roadmap> getAll() throws SQLException {
        return roadmapsRepository.findAll();
    }

    @Override
    public Optional<Roadmap> getById(Long id) throws SQLException {
        return id == null ? Optional.empty() : roadmapsRepository.findById(id);
    }

    @Override
    public void create(Long authorId, Long topicId, Long levelId, String name, String description)
            throws SQLException, ValidationException {
        validate(topicId, levelId, name);
        roadmapsRepository.save(Roadmap.builder()
                .authorId(authorId)
                .topicId(topicId)
                .levelId(levelId)
                .name(name.trim())
                .description(description)
                .build());
    }

    @Override
    public void update(Long id, Long topicId, Long levelId, String name, String description)
            throws SQLException, ValidationException {
        validate(topicId, levelId, name);
        Roadmap roadmap = getById(id).orElseThrow(() -> new ValidationException("Роадмап не найден"));
        roadmap.setTopicId(topicId);
        roadmap.setLevelId(levelId);
        roadmap.setName(name.trim());
        roadmap.setDescription(description);
        roadmapsRepository.update(roadmap);
    }

    @Override
    public void delete(Long id) throws SQLException, ValidationException {
        if (id == null) {
            throw new ValidationException("Роадмап не найден");
        }
        roadmapsRepository.delete(id);
    }

    @Override
    public void addQuestion(Long roadmapId, Long questionId) throws SQLException, ValidationException {
        Roadmap roadmap = getById(roadmapId).orElseThrow(() -> new ValidationException("Роадмап не найден"));
        Question question = (questionId == null ? Optional.<Question>empty() : questionsRepository.findById(questionId))
                .orElseThrow(() -> new ValidationException("Выберите вопрос"));

        if (!question.getTopicId().equals(roadmap.getTopicId())) {
            throw new ValidationException("Вопрос из другой темы");
        }
        try {
            roadmapsRepository.addQuestion(roadmapId, questionId);
        } catch (SQLException e) {
            if (SqlErrors.isUniqueViolation(e)) {
                throw new ValidationException("Вопрос уже есть в роадмапе");
            }
            throw e;
        }
    }

    @Override
    public void removeQuestion(Long roadmapId, Long questionId) throws SQLException, ValidationException {
        if (roadmapId == null || questionId == null) {
            throw new ValidationException("Вопрос не найден");
        }
        roadmapsRepository.removeQuestion(roadmapId, questionId);
    }

    private void validate(Long topicId, Long levelId, String name) throws ValidationException {
        if (topicId == null) {
            throw new ValidationException("Выберите тему");
        }
        if (levelId == null) {
            throw new ValidationException("Выберите уровень");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new ValidationException("Введите название роадмапа");
        }
        if (name.trim().length() > 150) {
            throw new ValidationException("Название не длиннее 150 символов");
        }
    }
}

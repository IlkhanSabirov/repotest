package com.interviewprep.services;

import com.interviewprep.dto.ProgressRequest;
import com.interviewprep.dto.ProgressStats;
import com.interviewprep.dto.TopicProgress;
import com.interviewprep.models.Progress;
import com.interviewprep.models.Question;
import com.interviewprep.repository.ProgressRepository;
import com.interviewprep.repository.QuestionsRepository;

import java.sql.SQLException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProgressServiceImpl implements ProgressService {

    private static final List<String> STATUSES = Arrays.asList(
            Progress.STATUS_NEW, Progress.STATUS_LEARNING, Progress.STATUS_LEARNED);

    private ProgressRepository progressRepository;
    private QuestionsRepository questionsRepository;

    public ProgressServiceImpl(ProgressRepository progressRepository, QuestionsRepository questionsRepository) {
        this.progressRepository = progressRepository;
        this.questionsRepository = questionsRepository;
    }

    @Override
    public Map<Long, String> getStatuses(Long userId) throws SQLException {
        Map<Long, String> result = new HashMap<>();
        for (Progress progress : progressRepository.findByUser(userId)) {
            result.put(progress.getQuestionId(), progress.getStatus());
        }
        return result;
    }

    @Override
    public ProgressStats getStats(Map<Long, String> statuses, List<Question> questions) {
        int learning = 0;
        int learned = 0;
        for (Question question : questions) {
            String status = statuses.get(question.getId());
            if (Progress.STATUS_LEARNING.equals(status)) {
                learning++;
            } else if (Progress.STATUS_LEARNED.equals(status)) {
                learned++;
            }
        }
        int total = questions.size();
        return ProgressStats.builder()
                .total(total)
                .learning(learning)
                .learned(learned)
                .percent(total == 0 ? 0 : learned * 100 / total)
                .build();
    }

    @Override
    public ProgressStats updateStatus(Long userId, ProgressRequest request) throws SQLException, ValidationException {
        if (request.getQuestionId() == null || !STATUSES.contains(request.getStatus())) {
            throw new ValidationException("Некорректный запрос");
        }
        if (!questionsRepository.findById(request.getQuestionId()).isPresent()) {
            throw new ValidationException("Вопрос не найден");
        }
        progressRepository.saveOrUpdate(Progress.builder()
                .userId(userId)
                .questionId(request.getQuestionId())
                .status(request.getStatus())
                .build());

        List<Question> scopeQuestions;
        if ("roadmap".equals(request.getScope()) && request.getScopeId() != null) {
            scopeQuestions = questionsRepository.findByRoadmap(request.getScopeId());
        } else if ("topic".equals(request.getScope()) && request.getScopeId() != null) {
            scopeQuestions = questionsRepository.findByTopic(request.getScopeId());
        } else {
            throw new ValidationException("Некорректный запрос");
        }
        ProgressStats stats = getStats(getStatuses(userId), scopeQuestions);
        stats.setQuestionId(request.getQuestionId());
        stats.setStatus(request.getStatus());
        return stats;
    }

    @Override
    public List<TopicProgress> getTopicsProgress(Long userId) throws SQLException {
        return progressRepository.countByTopics(userId);
    }
}

package com.interviewprep.services;

import com.interviewprep.models.Slot;
import com.interviewprep.repository.InterviewerTopicsRepository;
import com.interviewprep.repository.SlotsRepository;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.List;

public class SlotsServiceImpl implements SlotsService {

    private SlotsRepository slotsRepository;
    private InterviewerTopicsRepository interviewerTopicsRepository;

    public SlotsServiceImpl(SlotsRepository slotsRepository, InterviewerTopicsRepository interviewerTopicsRepository) {
        this.slotsRepository = slotsRepository;
        this.interviewerTopicsRepository = interviewerTopicsRepository;
    }

    @Override
    public List<Slot> getFree(Long topicId) throws SQLException {
        return slotsRepository.findFree(topicId);
    }

    @Override
    public List<Slot> getByInterviewer(Long interviewerId) throws SQLException {
        return slotsRepository.findByInterviewer(interviewerId);
    }

    @Override
    public void create(Long interviewerId, Long topicId, Long levelId, String start, String end)
            throws SQLException, ValidationException {
        if (topicId == null || levelId == null) {
            throw new ValidationException("Выберите тему и уровень");
        }
        if (!interviewerTopicsRepository.find(interviewerId, topicId).isPresent()) {
            throw new ValidationException("Эта тема вам не назначена");
        }
        LocalDateTime startTime = parse(start);
        LocalDateTime endTime = parse(end);
        if (!startTime.isAfter(LocalDateTime.now())) {
            throw new ValidationException("Начало должно быть в будущем");
        }
        if (!endTime.isAfter(startTime)) {
            throw new ValidationException("Конец должен быть позже начала");
        }
        slotsRepository.save(Slot.builder()
                .interviewerId(interviewerId)
                .topicId(topicId)
                .levelId(levelId)
                .startTime(startTime)
                .endTime(endTime)
                .build());
    }

    private LocalDateTime parse(String value) throws ValidationException {
        try {
            return LocalDateTime.parse(value);
        } catch (DateTimeParseException | NullPointerException e) {
            throw new ValidationException("Укажите дату и время");
        }
    }
}

package com.interviewprep.services;

import com.interviewprep.models.Interview;
import com.interviewprep.models.Slot;
import com.interviewprep.repository.InterviewsRepository;
import com.interviewprep.repository.SlotsRepository;
import com.interviewprep.utils.SqlErrors;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

public class InterviewsServiceImpl implements InterviewsService {

    private InterviewsRepository interviewsRepository;
    private SlotsRepository slotsRepository;

    public InterviewsServiceImpl(InterviewsRepository interviewsRepository, SlotsRepository slotsRepository) {
        this.interviewsRepository = interviewsRepository;
        this.slotsRepository = slotsRepository;
    }

    @Override
    public List<Interview> getByCandidate(Long candidateId) throws SQLException {
        return interviewsRepository.findByCandidate(candidateId);
    }

    @Override
    public List<Interview> getByInterviewer(Long interviewerId) throws SQLException {
        return interviewsRepository.findByInterviewer(interviewerId);
    }

    @Override
    public void book(Long candidateId, Long slotId) throws SQLException, ValidationException {
        Slot slot = (slotId == null ? null : slotsRepository.findById(slotId).orElse(null));
        if (slot == null) {
            throw new ValidationException("Слот не найден");
        }
        if (slot.getInterviewStatus() != null) {
            throw new ValidationException("Этот слот уже занят");
        }
        if (!slot.getStartTime().isAfter(LocalDateTime.now())) {
            throw new ValidationException("Время слота уже прошло");
        }
        try {
            interviewsRepository.save(Interview.builder()
                    .slotId(slotId)
                    .candidateId(candidateId)
                    .status(Interview.STATUS_SCHEDULED)
                    .build());
        } catch (SQLException e) {

            if (SqlErrors.isUniqueViolation(e)) {
                throw new ValidationException("Этот слот уже занят");
            }
            throw e;
        }
    }

    @Override
    public void cancel(Long candidateId, Long interviewId) throws SQLException, ValidationException {
        Interview interview = (interviewId == null ? null : interviewsRepository.findById(interviewId).orElse(null));
        if (interview == null || !interview.getCandidateId().equals(candidateId)) {
            throw new ValidationException("Собеседование не найдено");
        }
        if (!Interview.STATUS_SCHEDULED.equals(interview.getStatus())) {
            throw new ValidationException("Отменить можно только запланированное собеседование");
        }
        interviewsRepository.updateStatus(interviewId, Interview.STATUS_CANCELLED);
    }

    @Override
    public void complete(Long interviewerId, Long interviewId, Long resultLevelId, String feedback)
            throws SQLException, ValidationException {
        Interview interview = (interviewId == null ? null : interviewsRepository.findById(interviewId).orElse(null));
        if (interview == null || !interview.getInterviewerId().equals(interviewerId)) {
            throw new ValidationException("Собеседование не найдено");
        }
        if (!Interview.STATUS_SCHEDULED.equals(interview.getStatus())) {
            throw new ValidationException("Оценку можно поставить только запланированному собеседованию");
        }
        if (resultLevelId == null) {
            throw new ValidationException("Выберите уровень кандидата");
        }
        if (feedback == null || feedback.trim().isEmpty()) {
            throw new ValidationException("Напишите отзыв");
        }
        interviewsRepository.complete(interviewId, resultLevelId, feedback.trim());
    }
}

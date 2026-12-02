package com.interviewprep.services;

import com.interviewprep.models.InterviewerTopic;
import com.interviewprep.models.User;
import com.interviewprep.repository.InterviewerTopicsRepository;
import com.interviewprep.repository.UsersRepository;

import java.sql.SQLException;
import java.util.List;

public class InterviewerTopicsServiceImpl implements InterviewerTopicsService {

    private InterviewerTopicsRepository interviewerTopicsRepository;
    private UsersRepository usersRepository;

    public InterviewerTopicsServiceImpl(InterviewerTopicsRepository interviewerTopicsRepository,
                                        UsersRepository usersRepository) {
        this.interviewerTopicsRepository = interviewerTopicsRepository;
        this.usersRepository = usersRepository;
    }

    @Override
    public List<InterviewerTopic> getByInterviewer(Long interviewerId) throws SQLException {
        return interviewerTopicsRepository.findByInterviewer(interviewerId);
    }

    @Override
    public void assign(Long interviewerId, Long topicId, Long levelId) throws SQLException, ValidationException {
        User user = usersRepository.findById(interviewerId)
                .orElseThrow(() -> new ValidationException("Пользователь не найден"));
        if (!User.ROLE_INTERVIEWER.equals(user.getRole())) {
            throw new ValidationException("Темы назначаются только интервьюерам");
        }
        if (topicId == null || levelId == null) {
            throw new ValidationException("Выберите тему и уровень");
        }
        interviewerTopicsRepository.saveOrUpdate(InterviewerTopic.builder()
                .interviewerId(interviewerId)
                .topicId(topicId)
                .levelId(levelId)
                .build());
    }

    @Override
    public void remove(Long interviewerId, Long topicId) throws SQLException, ValidationException {
        if (topicId == null) {
            throw new ValidationException("Тема не найдена");
        }
        interviewerTopicsRepository.delete(interviewerId, topicId);
    }
}

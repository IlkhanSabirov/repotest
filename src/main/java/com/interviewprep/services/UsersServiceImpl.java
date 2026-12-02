package com.interviewprep.services;

import com.interviewprep.models.User;
import com.interviewprep.repository.UsersRepository;
import com.interviewprep.utils.SqlErrors;

import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class UsersServiceImpl implements UsersService {

    private static final List<String> ROLES = Arrays.asList(User.ROLE_CANDIDATE, User.ROLE_INTERVIEWER, User.ROLE_ADMIN);

    private UsersRepository usersRepository;

    public UsersServiceImpl(UsersRepository usersRepository) {
        this.usersRepository = usersRepository;
    }

    @Override
    public List<User> getAll() throws SQLException {
        return usersRepository.findAll();
    }

    @Override
    public Optional<User> getById(Long id) throws SQLException {
        return id == null ? Optional.empty() : usersRepository.findById(id);
    }

    @Override
    public void changeRole(Long adminId, Long userId, String role) throws SQLException, ValidationException {
        if (!ROLES.contains(role)) {
            throw new ValidationException("Неизвестная роль");
        }
        if (adminId.equals(userId)) {
            throw new ValidationException("Нельзя менять роль самому себе");
        }
        User user = usersRepository.findById(userId)
                .orElseThrow(() -> new ValidationException("Пользователь не найден"));
        user.setRole(role);
        usersRepository.update(user);
    }

    @Override
    public void delete(Long adminId, Long userId) throws SQLException, ValidationException {
        if (adminId.equals(userId)) {
            throw new ValidationException("Нельзя удалить самого себя");
        }
        try {
            usersRepository.delete(userId);
        } catch (SQLException e) {
            if (SqlErrors.isForeignKeyViolation(e)) {
                throw new ValidationException("Нельзя удалить: у пользователя есть вопросы, прогресс, слоты или собеседования");
            }
            throw e;
        }
    }
}

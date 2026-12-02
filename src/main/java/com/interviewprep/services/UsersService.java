package com.interviewprep.services;

import com.interviewprep.models.User;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface UsersService {
    List<User> getAll() throws SQLException;

    Optional<User> getById(Long id) throws SQLException;

    void changeRole(Long adminId, Long userId, String role) throws SQLException, ValidationException;

    void delete(Long adminId, Long userId) throws SQLException, ValidationException;
}

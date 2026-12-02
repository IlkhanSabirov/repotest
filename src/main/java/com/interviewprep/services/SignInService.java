package com.interviewprep.services;

import com.interviewprep.models.User;

import java.sql.SQLException;
import java.util.Optional;

public interface SignInService {
    Optional<User> signIn(String email, String password) throws SQLException;
}

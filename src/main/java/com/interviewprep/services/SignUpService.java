package com.interviewprep.services;

import com.interviewprep.dto.SignUpForm;

import java.sql.SQLException;

public interface SignUpService {
    void signUp(SignUpForm form) throws SQLException, ValidationException;
}

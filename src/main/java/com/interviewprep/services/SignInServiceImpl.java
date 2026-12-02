package com.interviewprep.services;

import com.interviewprep.models.User;
import com.interviewprep.repository.UsersRepository;
import org.mindrot.jbcrypt.BCrypt;

import java.sql.SQLException;
import java.util.Optional;

public class SignInServiceImpl implements SignInService {

    private UsersRepository usersRepository;

    public SignInServiceImpl(UsersRepository usersRepository) {
        this.usersRepository = usersRepository;
    }

    @Override
    public Optional<User> signIn(String email, String password) throws SQLException {
        if (email == null || password == null) {
            return Optional.empty();
        }
        Optional<User> user = usersRepository.findByEmail(email.trim().toLowerCase());

        if (user.isPresent() && BCrypt.checkpw(password, user.get().getPasswordHash())) {
            return user;
        }
        return Optional.empty();
    }
}

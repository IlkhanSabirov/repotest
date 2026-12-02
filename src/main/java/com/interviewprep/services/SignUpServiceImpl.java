package com.interviewprep.services;

import com.interviewprep.dto.SignUpForm;
import com.interviewprep.models.User;
import com.interviewprep.repository.UsersRepository;
import com.interviewprep.utils.SqlErrors;
import org.mindrot.jbcrypt.BCrypt;

import java.sql.SQLException;
import java.util.regex.Pattern;

public class SignUpServiceImpl implements SignUpService {

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");
    private static final int MIN_PASSWORD_LENGTH = 6;

    private UsersRepository usersRepository;

    public SignUpServiceImpl(UsersRepository usersRepository) {
        this.usersRepository = usersRepository;
    }

    @Override
    public void signUp(SignUpForm form) throws SQLException, ValidationException {
        validate(form);
        String email = form.getEmail().trim().toLowerCase();
        if (usersRepository.findByEmail(email).isPresent()) {
            throw new ValidationException("Пользователь с таким email уже есть");
        }

        User user = User.builder()
                .email(email)
                .name(form.getName().trim())
                .passwordHash(BCrypt.hashpw(form.getPassword(), BCrypt.gensalt()))
                .role(User.ROLE_CANDIDATE)
                .build();
        try {
            usersRepository.save(user);
        } catch (SQLException e) {
            if (SqlErrors.isUniqueViolation(e)) {
                throw new ValidationException("Пользователь с таким email уже есть");
            }
            throw e;
        }
    }

    private void validate(SignUpForm form) throws ValidationException {
        if (form.getName() == null || form.getName().trim().isEmpty()) {
            throw new ValidationException("Введите имя");
        }
        if (form.getName().trim().length() > 100) {
            throw new ValidationException("Имя не длиннее 100 символов");
        }
        if (form.getEmail() == null || !EMAIL_PATTERN.matcher(form.getEmail().trim()).matches()) {
            throw new ValidationException("Некорректный email");
        }
        if (form.getPassword() == null || form.getPassword().length() < MIN_PASSWORD_LENGTH) {
            throw new ValidationException("Пароль должен быть не короче " + MIN_PASSWORD_LENGTH + " символов");
        }
        if (!form.getPassword().equals(form.getPasswordRepeat())) {
            throw new ValidationException("Пароли не совпадают");
        }
    }
}

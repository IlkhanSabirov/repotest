package com.interviewprep.repository;

import com.interviewprep.models.Resume;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class ResumesRepositoryJdbcImpl implements ResumesRepository {

    private static final String SQL_UPSERT = "insert into resumes (user_id, original_file_name, storage_file_name, size, type) " +
            "values (?, ?, ?, ?, ?) " +
            "on conflict (user_id) do update set original_file_name = excluded.original_file_name, " +
            "storage_file_name = excluded.storage_file_name, size = excluded.size, type = excluded.type";
    private static final String SQL_SELECT_BY_USER = "select * from resumes where user_id = ?";

    private DataSource dataSource;

    public ResumesRepositoryJdbcImpl(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public void saveOrUpdate(Resume resume) throws SQLException {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQL_UPSERT)) {
            statement.setLong(1, resume.getUserId());
            statement.setString(2, resume.getOriginalFileName());
            statement.setString(3, resume.getStorageFileName());
            statement.setLong(4, resume.getSize());
            statement.setString(5, resume.getType());
            statement.executeUpdate();
        }
    }

    @Override
    public Optional<Resume> findByUserId(Long userId) throws SQLException {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQL_SELECT_BY_USER)) {
            statement.setLong(1, userId);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (!resultSet.next()) {
                    return Optional.empty();
                }
                return Optional.of(Resume.builder()
                        .id(resultSet.getLong("id"))
                        .userId(resultSet.getLong("user_id"))
                        .originalFileName(resultSet.getString("original_file_name"))
                        .storageFileName(resultSet.getString("storage_file_name"))
                        .size(resultSet.getLong("size"))
                        .type(resultSet.getString("type"))
                        .build());
            }
        }
    }
}
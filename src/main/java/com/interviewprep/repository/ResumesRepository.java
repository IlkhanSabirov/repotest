package com.interviewprep.repository;

import com.interviewprep.models.Resume;

import java.sql.SQLException;
import java.util.Optional;

public interface ResumesRepository {
    void saveOrUpdate(Resume resume) throws SQLException;

    Optional<Resume> findByUserId(Long userId) throws SQLException;
}

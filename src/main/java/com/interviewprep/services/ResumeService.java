package com.interviewprep.services;

import com.interviewprep.models.Resume;
import com.interviewprep.models.User;

import java.io.InputStream;
import java.io.OutputStream;
import java.sql.SQLException;

public interface ResumeService {
    void saveFileToStorage(Long userId, InputStream file, String originalFileName, String contentType, Long size)
            throws ValidationException;

    void writeFileFromStorage(Long userId, OutputStream outputStream);

    Resume getFileInfo(Long userId);

    boolean canView(User viewer, Long candidateId) throws SQLException;
}

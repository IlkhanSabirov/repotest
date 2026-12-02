package com.interviewprep.services;

import com.interviewprep.models.Resume;
import com.interviewprep.models.User;
import com.interviewprep.repository.InterviewsRepository;
import com.interviewprep.repository.ResumesRepository;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class ResumeServiceImpl implements ResumeService {

    public static final long MAX_SIZE = 5 * 1024 * 1024;
    private static final Path STORAGE_DIR = Paths.get(System.getProperty("user.home"), "interview_prep_files");
    private static final List<String> ALLOWED_TYPES = Arrays.asList(
            "application/pdf",
            "application/msword",
            "application/vnd.openxmlformats-officedocument.wordprocessingml.document");

    private ResumesRepository resumesRepository;
    private InterviewsRepository interviewsRepository;

    public ResumeServiceImpl(ResumesRepository resumesRepository, InterviewsRepository interviewsRepository) {
        this.resumesRepository = resumesRepository;
        this.interviewsRepository = interviewsRepository;
    }

    @Override
    public void saveFileToStorage(Long userId, InputStream file, String originalFileName, String contentType, Long size)
            throws ValidationException {
        if (originalFileName == null || originalFileName.isEmpty() || size == 0) {
            throw new ValidationException("Выберите файл");
        }
        if (size > MAX_SIZE) {
            throw new ValidationException("Файл больше 5 МБ");
        }
        if (!ALLOWED_TYPES.contains(contentType)) {
            throw new ValidationException("Можно загрузить только PDF, DOC или DOCX");
        }

        String storageFileName = UUID.randomUUID() + extensionByType(contentType);
        Path targetFile = STORAGE_DIR.resolve(storageFileName);
        try {
            Optional<Resume> previous = resumesRepository.findByUserId(userId);
            Files.createDirectories(STORAGE_DIR);
            Files.copy(file, targetFile);

            Resume resume = Resume.builder()
                    .userId(userId)
                    .originalFileName(originalFileName)
                    .storageFileName(storageFileName)
                    .size(size)
                    .type(contentType)
                    .build();
            resumesRepository.saveOrUpdate(resume);

            if (previous.isPresent()) {
                Files.deleteIfExists(STORAGE_DIR.resolve(previous.get().getStorageFileName()));
            }
        } catch (SQLException e) {
            deleteQuietly(targetFile);
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void writeFileFromStorage(Long userId, OutputStream outputStream) {
        Resume resume = getFileInfo(userId);
        Path file = STORAGE_DIR.resolve(resume.getStorageFileName());
        try {
            Files.copy(file, outputStream);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Resume getFileInfo(Long userId) {
        try {
            return resumesRepository.findByUserId(userId).orElse(null);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean canView(User viewer, Long candidateId) throws SQLException {
        if (viewer.getId().equals(candidateId) || User.ROLE_ADMIN.equals(viewer.getRole())) {
            return true;
        }
        return User.ROLE_INTERVIEWER.equals(viewer.getRole())
                && interviewsRepository.existsByInterviewerAndCandidate(viewer.getId(), candidateId);
    }

    private String extensionByType(String contentType) {
        if ("application/pdf".equals(contentType)) {
            return ".pdf";
        }
        if ("application/msword".equals(contentType)) {
            return ".doc";
        }
        return ".docx";
    }

    private void deleteQuietly(Path path) {
        try {
            Files.deleteIfExists(path);
        } catch (IOException ignored) {
        }
    }
}
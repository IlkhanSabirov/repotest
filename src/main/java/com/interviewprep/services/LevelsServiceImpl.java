package com.interviewprep.services;

import com.interviewprep.models.Level;
import com.interviewprep.repository.LevelsRepository;

import java.sql.SQLException;
import java.util.List;

public class LevelsServiceImpl implements LevelsService {

    private LevelsRepository levelsRepository;

    public LevelsServiceImpl(LevelsRepository levelsRepository) {
        this.levelsRepository = levelsRepository;
    }

    @Override
    public List<Level> getAll() throws SQLException {
        return levelsRepository.findAll();
    }
}

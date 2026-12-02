package com.interviewprep.services;

import com.interviewprep.models.Level;

import java.sql.SQLException;
import java.util.List;

public interface LevelsService {
    List<Level> getAll() throws SQLException;
}

package com.interviewprep.repository;

import com.interviewprep.models.Level;

import java.sql.SQLException;
import java.util.List;

public interface LevelsRepository {
    List<Level> findAll() throws SQLException;
}

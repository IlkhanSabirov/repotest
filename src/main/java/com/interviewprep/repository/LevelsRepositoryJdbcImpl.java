package com.interviewprep.repository;

import com.interviewprep.models.Level;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LevelsRepositoryJdbcImpl implements LevelsRepository {

    private static final String SQL_SELECT_ALL = "select * from levels order by id";

    private DataSource dataSource;

    public LevelsRepositoryJdbcImpl(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    private Level mapRow(ResultSet row) throws SQLException {
        return Level.builder()
                .id(row.getLong("id"))
                .name(row.getString("name"))
                .build();
    }

    @Override
    public List<Level> findAll() throws SQLException {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQL_SELECT_ALL);
             ResultSet resultSet = statement.executeQuery()) {
            List<Level> result = new ArrayList<>();
            while (resultSet.next()) {
                result.add(mapRow(resultSet));
            }
            return result;
        }
    }
}

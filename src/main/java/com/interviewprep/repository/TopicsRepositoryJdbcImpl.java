package com.interviewprep.repository;

import com.interviewprep.models.Topic;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TopicsRepositoryJdbcImpl implements TopicsRepository {

    private static final String SQL_INSERT = "insert into topics (name, description) values (?, ?)";
    private static final String SQL_SELECT_BY_ID = "select * from topics where id = ?";
    private static final String SQL_SELECT_ALL = "select * from topics order by name";
    private static final String SQL_UPDATE = "update topics set name = ?, description = ? where id = ?";
    private static final String SQL_DELETE = "delete from topics where id = ?";

    private DataSource dataSource;

    public TopicsRepositoryJdbcImpl(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    private Topic mapRow(ResultSet row) throws SQLException {
        return Topic.builder()
                .id(row.getLong("id"))
                .name(row.getString("name"))
                .description(row.getString("description"))
                .build();
    }

    @Override
    public void save(Topic entity) throws SQLException {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQL_INSERT)) {
            statement.setString(1, entity.getName());
            statement.setString(2, entity.getDescription());
            statement.executeUpdate();
        }
    }

    @Override
    public Optional<Topic> findById(Long id) throws SQLException {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQL_SELECT_BY_ID)) {
            statement.setLong(1, id);
            try (ResultSet resultSet = statement.executeQuery()) {
                return resultSet.next() ? Optional.of(mapRow(resultSet)) : Optional.empty();
            }
        }
    }

    @Override
    public List<Topic> findAll() throws SQLException {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQL_SELECT_ALL);
             ResultSet resultSet = statement.executeQuery()) {
            List<Topic> result = new ArrayList<>();
            while (resultSet.next()) {
                result.add(mapRow(resultSet));
            }
            return result;
        }
    }

    @Override
    public void update(Topic entity) throws SQLException {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQL_UPDATE)) {
            statement.setString(1, entity.getName());
            statement.setString(2, entity.getDescription());
            statement.setLong(3, entity.getId());
            statement.executeUpdate();
        }
    }

    @Override
    public void delete(Long id) throws SQLException {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQL_DELETE)) {
            statement.setLong(1, id);
            statement.executeUpdate();
        }
    }
}

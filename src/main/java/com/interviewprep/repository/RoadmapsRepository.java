package com.interviewprep.repository;

import com.interviewprep.models.Roadmap;

import java.sql.SQLException;

public interface RoadmapsRepository extends CrudRepository<Roadmap> {
    void addQuestion(Long roadmapId, Long questionId) throws SQLException;

    void removeQuestion(Long roadmapId, Long questionId) throws SQLException;
}

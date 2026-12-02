package com.interviewprep.repository;

import com.interviewprep.models.Question;

import java.sql.SQLException;
import java.util.List;

public interface QuestionsRepository extends CrudRepository<Question> {
    List<Question> findByTopic(Long topicId) throws SQLException;

    List<Question> findByRoadmap(Long roadmapId) throws SQLException;

    List<Question> findByTopicNotInRoadmap(Long topicId, Long roadmapId) throws SQLException;
}

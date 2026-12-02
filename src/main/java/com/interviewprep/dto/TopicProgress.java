package com.interviewprep.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TopicProgress {
    private Long topicId;
    private String topicName;
    private int total;
    private int learned;
    private int percent;
}

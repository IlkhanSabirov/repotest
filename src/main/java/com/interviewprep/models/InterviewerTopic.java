package com.interviewprep.models;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode
@Builder
public class InterviewerTopic {
    private Long interviewerId;
    private Long topicId;
    private Long levelId;

    private String topicName;
    private String levelName;
}

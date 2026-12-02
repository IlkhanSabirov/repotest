package com.interviewprep.models;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode
@Builder
public class Question {
    private Long id;
    private Long topicId;
    private Long authorId;
    private Long levelId;
    private String text;
    private String answer;

    private String topicName;
    private String levelName;
}

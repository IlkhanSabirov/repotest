package com.interviewprep.models;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode
@Builder
public class Roadmap {
    private Long id;
    private Long topicId;
    private Long levelId;
    private Long authorId;
    private String name;
    private String description;

    private String topicName;
    private String levelName;
}

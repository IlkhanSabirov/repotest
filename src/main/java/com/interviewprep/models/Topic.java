package com.interviewprep.models;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode
@Builder
public class Topic {
    private Long id;
    private String name;
    private String description;
}

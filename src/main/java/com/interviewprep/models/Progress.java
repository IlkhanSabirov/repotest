package com.interviewprep.models;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode
@Builder
public class Progress {
    public static final String STATUS_NEW = "NEW";
    public static final String STATUS_LEARNING = "LEARNING";
    public static final String STATUS_LEARNED = "LEARNED";

    private Long userId;
    private Long questionId;
    private String status;
}

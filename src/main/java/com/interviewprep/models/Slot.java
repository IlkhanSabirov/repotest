package com.interviewprep.models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode
@Builder
public class Slot {
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

    private Long id;
    private Long interviewerId;
    private Long topicId;
    private Long levelId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    private String topicName;
    private String levelName;
    private String interviewerName;
    private String interviewStatus;
    private String candidateName;

    public String getStartText() {
        return startTime == null ? "" : startTime.format(FORMAT);
    }

    public String getEndText() {
        return endTime == null ? "" : endTime.format(FORMAT);
    }
}

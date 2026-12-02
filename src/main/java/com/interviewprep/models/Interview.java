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
public class Interview {
    public static final String STATUS_SCHEDULED = "SCHEDULED";
    public static final String STATUS_COMPLETED = "COMPLETED";
    public static final String STATUS_CANCELLED = "CANCELLED";

    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

    private Long id;
    private Long slotId;
    private Long candidateId;
    private Long interviewerId;
    private Long resultLevelId;
    private String status;
    private String feedback;

    private LocalDateTime startTime;
    private String topicName;
    private String levelName;
    private String interviewerName;
    private String candidateName;
    private String candidateEmail;
    private String resultLevelName;
    private boolean candidateHasResume;

    public String getStartText() {
        return startTime == null ? "" : startTime.format(FORMAT);
    }
}

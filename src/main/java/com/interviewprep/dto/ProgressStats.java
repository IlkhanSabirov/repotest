package com.interviewprep.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProgressStats {
    private Long questionId;
    private String status;
    private int total;
    private int learning;
    private int learned;
    private int percent;
}

package com.interviewprep.models;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode
@Builder
public class Resume {
    private Long id;
    private Long userId;
    private String originalFileName;
    private String storageFileName;
    private Long size;
    private String type;
}
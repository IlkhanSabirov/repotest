package com.interviewprep.models;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode
@Builder
public class User {
    public static final String ROLE_CANDIDATE = "CANDIDATE";
    public static final String ROLE_INTERVIEWER = "INTERVIEWER";
    public static final String ROLE_ADMIN = "ADMIN";

    private Long id;
    private String email;
    private String name;
    private String passwordHash;
    private String role;
}

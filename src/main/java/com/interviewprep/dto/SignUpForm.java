package com.interviewprep.dto;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class SignUpForm {
    private String name;
    private String email;
    private String password;
    private String passwordRepeat;
}

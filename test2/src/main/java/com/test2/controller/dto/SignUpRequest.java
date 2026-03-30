package com.test2.controller.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class SignUpRequest {
    private String username;
    private String password;
    private LocalDate dob;
}

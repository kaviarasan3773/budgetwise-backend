package com.kaviarasan.budgetwise.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ProfileResponse {

    private Long userId;

    private String userName;

    private String email;

    private String role;

    private String status;

    private LocalDateTime createdDate;
}
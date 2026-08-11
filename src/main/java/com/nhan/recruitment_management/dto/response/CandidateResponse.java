package com.nhan.recruitment_management.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
@AllArgsConstructor
public class CandidateResponse {
    private Long id;
    private String name;
    private String email;
    private String phone;
    private String skills;
    private LocalDateTime createdAt;
}
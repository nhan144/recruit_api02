package com.nhan.recruitment_management.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateApplicationRequest {

    @NotNull(message = "candidateId is required")
    private Long candidateId;

    @NotNull(message = "jobId is required")
    private Long jobId;
}
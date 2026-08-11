package com.nhan.recruitment_management.dto.request;

import com.nhan.recruitment_management.enums.JobStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class CreateJobRequest {

    @NotBlank(message = "Title is required")
    private String title;

    private String description;

    private String location;

    @PositiveOrZero(message = "salaryMin must be zero or positive")
    private BigDecimal salaryMin;

    @PositiveOrZero(message = "salaryMax must be zero or positive")
    private BigDecimal salaryMax;

    @NotNull(message = "Status is required")
    private JobStatus status;

    @NotNull(message = "createdBy (user id) is required")
    private Long createdBy;
}
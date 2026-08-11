package com.nhan.recruitment_management.service;

import com.nhan.recruitment_management.dto.request.CreateJobRequest;
import com.nhan.recruitment_management.dto.request.UpdateJobRequest;
import com.nhan.recruitment_management.dto.response.JobResponse;

import java.util.List;

public interface JobService {
    JobResponse createJob(CreateJobRequest request);
    List<JobResponse> getAllJobs();
    JobResponse getJobById(Long id);
    JobResponse updateJob(Long id, UpdateJobRequest request);
    void deleteJob(Long id);
}
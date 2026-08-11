package com.nhan.recruitment_management.service.impl;

import com.nhan.recruitment_management.dto.request.CreateJobRequest;
import com.nhan.recruitment_management.dto.request.UpdateJobRequest;
import com.nhan.recruitment_management.dto.response.JobResponse;
import com.nhan.recruitment_management.entity.Job;
import com.nhan.recruitment_management.entity.User;
import com.nhan.recruitment_management.repository.JobRepository;
import com.nhan.recruitment_management.repository.UserRepository;
import com.nhan.recruitment_management.service.JobService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobServiceImpl implements JobService {

    private final JobRepository jobRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public JobResponse createJob(CreateJobRequest request) {
        User creator = userRepository.findById(request.getCreatedBy())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found: " + request.getCreatedBy()));

        Job job = Job.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .location(request.getLocation())
                .salaryMin(request.getSalaryMin())
                .salaryMax(request.getSalaryMax())
                .status(request.getStatus())
                .createdBy(creator)
                .build();

        Job saved = jobRepository.save(job);
        return toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<JobResponse> getAllJobs() {
        return jobRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public JobResponse getJobById(Long id) {
        Job job = findJobOrThrow(id);
        return toResponse(job);
    }

    @Override
    @Transactional
    public JobResponse updateJob(Long id, UpdateJobRequest request) {
        Job job = findJobOrThrow(id);

        job.setTitle(request.getTitle());
        job.setDescription(request.getDescription());
        job.setLocation(request.getLocation());
        job.setSalaryMin(request.getSalaryMin());
        job.setSalaryMax(request.getSalaryMax());
        job.setStatus(request.getStatus());

        Job updated = jobRepository.save(job);
        return toResponse(updated);
    }

    @Override
    @Transactional
    public void deleteJob(Long id) {
        Job job = findJobOrThrow(id);
        jobRepository.delete(job);
    }

    private Job findJobOrThrow(Long id) {
        return jobRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Job not found: " + id));
    }

    private JobResponse toResponse(Job job) {
        return JobResponse.builder()
                .id(job.getId())
                .title(job.getTitle())
                .description(job.getDescription())
                .location(job.getLocation())
                .salaryMin(job.getSalaryMin())
                .salaryMax(job.getSalaryMax())
                .status(job.getStatus())
                .createdAt(job.getCreatedAt())
                .createdById(job.getCreatedBy().getId())
                .createdByEmail(job.getCreatedBy().getEmail())
                .build();
    }
}
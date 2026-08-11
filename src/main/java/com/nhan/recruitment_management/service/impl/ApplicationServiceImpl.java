package com.nhan.recruitment_management.service.impl;

import com.nhan.recruitment_management.dto.request.CreateApplicationRequest;
import com.nhan.recruitment_management.dto.request.UpdateApplicationStatusRequest;
import com.nhan.recruitment_management.dto.response.ApplicationResponse;
import com.nhan.recruitment_management.entity.Application;
import com.nhan.recruitment_management.entity.Candidate;
import com.nhan.recruitment_management.entity.Job;
import com.nhan.recruitment_management.enums.ApplicationStatus;
import com.nhan.recruitment_management.repository.ApplicationRepository;
import com.nhan.recruitment_management.repository.CandidateRepository;
import com.nhan.recruitment_management.repository.JobRepository;
import com.nhan.recruitment_management.service.ApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ApplicationServiceImpl implements ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final CandidateRepository candidateRepository;
    private final JobRepository jobRepository;

    @Override
    @Transactional
    public ApplicationResponse createApplication(CreateApplicationRequest request) {
        // Rule 1: Candidate must exist
        Candidate candidate = candidateRepository.findById(request.getCandidateId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Candidate not found: " + request.getCandidateId()));

        // Rule 2: Job must exist
        Job job = jobRepository.findById(request.getJobId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Job not found: " + request.getJobId()));

        // Rule 3: Candidate cannot apply to the same job twice
        if (applicationRepository.existsByCandidateIdAndJobId(candidate.getId(), job.getId())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Candidate " + candidate.getId() + " has already applied to job " + job.getId());
        }

        // Rule 4: New application starts with APPLIED
        Application application = Application.builder()
                .candidate(candidate)
                .job(job)
                .status(ApplicationStatus.APPLIED)
                .build();

        Application saved = applicationRepository.save(application);
        return toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ApplicationResponse> getAllApplications() {
        return applicationRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ApplicationResponse getApplicationById(Long id) {
        return toResponse(findApplicationOrThrow(id));
    }

    @Override
    @Transactional
    public ApplicationResponse updateStatus(Long id, UpdateApplicationStatusRequest request) {
        // Rule 5: Recruiter can change status
        Application application = findApplicationOrThrow(id);
        application.setStatus(request.getStatus());
        Application updated = applicationRepository.save(application);
        return toResponse(updated);
    }

    private Application findApplicationOrThrow(Long id) {
        return applicationRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Application not found: " + id));
    }

    private ApplicationResponse toResponse(Application application) {
        return ApplicationResponse.builder()
                .id(application.getId())
                .candidateId(application.getCandidate().getId())
                .candidateName(application.getCandidate().getName())
                .jobId(application.getJob().getId())
                .jobTitle(application.getJob().getTitle())
                .status(application.getStatus())
                .appliedAt(application.getAppliedAt())
                .build();
    }
}
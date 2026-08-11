package com.nhan.recruitment_management.service;

import com.nhan.recruitment_management.dto.request.CreateCandidateRequest;
import com.nhan.recruitment_management.dto.request.UpdateCandidateRequest;
import com.nhan.recruitment_management.dto.response.CandidateResponse;
import com.nhan.recruitment_management.dto.response.PageResponse;
import org.springframework.data.domain.Pageable;

public interface CandidateService {
    CandidateResponse createCandidate(CreateCandidateRequest request);
    PageResponse<CandidateResponse> getAllCandidates(String search, Pageable pageable);
    CandidateResponse getCandidateById(Long id);
    CandidateResponse updateCandidate(Long id, UpdateCandidateRequest request);
}
package com.nhan.recruitment_management.service.impl;

import com.nhan.recruitment_management.dto.request.CreateCandidateRequest;
import com.nhan.recruitment_management.dto.request.UpdateCandidateRequest;
import com.nhan.recruitment_management.dto.response.CandidateResponse;
import com.nhan.recruitment_management.dto.response.PageResponse;
import com.nhan.recruitment_management.entity.Candidate;
import com.nhan.recruitment_management.repository.CandidateRepository;
import com.nhan.recruitment_management.service.CandidateService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class CandidateServiceImpl implements CandidateService {

    private final CandidateRepository candidateRepository;

    @Override
    @Transactional
    public CandidateResponse createCandidate(CreateCandidateRequest request) {
        Candidate candidate = Candidate.builder()
                .name(request.getName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .skills(request.getSkills())
                .build();

        Candidate saved = candidateRepository.save(candidate);
        return toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<CandidateResponse> getAllCandidates(String search, Pageable pageable) {
        Page<Candidate> page = StringUtils.hasText(search)
                ? candidateRepository.findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(
                search, search, pageable)
                : candidateRepository.findAll(pageable);

        return PageResponse.<CandidateResponse>builder()
                .content(page.getContent().stream().map(this::toResponse).toList())
                .pageNumber(page.getNumber())
                .pageSize(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .last(page.isLast())
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public CandidateResponse getCandidateById(Long id) {
        return toResponse(findCandidateOrThrow(id));
    }

    @Override
    @Transactional
    public CandidateResponse updateCandidate(Long id, UpdateCandidateRequest request) {
        Candidate candidate = findCandidateOrThrow(id);

        candidate.setName(request.getName());
        candidate.setEmail(request.getEmail());
        candidate.setPhone(request.getPhone());
        candidate.setSkills(request.getSkills());

        Candidate updated = candidateRepository.save(candidate);
        return toResponse(updated);
    }

    private Candidate findCandidateOrThrow(Long id) {
        return candidateRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Candidate not found: " + id));
    }

    private CandidateResponse toResponse(Candidate candidate) {
        return CandidateResponse.builder()
                .id(candidate.getId())
                .name(candidate.getName())
                .email(candidate.getEmail())
                .phone(candidate.getPhone())
                .skills(candidate.getSkills())
                .createdAt(candidate.getCreatedAt())
                .build();
    }
}
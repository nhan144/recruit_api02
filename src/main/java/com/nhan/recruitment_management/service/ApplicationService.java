package com.nhan.recruitment_management.service;

import com.nhan.recruitment_management.dto.request.CreateApplicationRequest;
import com.nhan.recruitment_management.dto.request.UpdateApplicationStatusRequest;
import com.nhan.recruitment_management.dto.response.ApplicationResponse;

import java.util.List;

public interface ApplicationService {
    ApplicationResponse createApplication(CreateApplicationRequest request);
    List<ApplicationResponse> getAllApplications();
    ApplicationResponse getApplicationById(Long id);
    ApplicationResponse updateStatus(Long id, UpdateApplicationStatusRequest request);
}
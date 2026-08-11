package com.nhan.recruitment_management.repository;

import com.nhan.recruitment_management.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<Job, Long> {
}
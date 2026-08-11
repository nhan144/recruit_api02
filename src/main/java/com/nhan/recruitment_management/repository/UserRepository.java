package com.nhan.recruitment_management.repository;

import com.nhan.recruitment_management.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
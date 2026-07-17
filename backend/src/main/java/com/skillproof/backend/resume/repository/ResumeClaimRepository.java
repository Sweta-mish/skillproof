package com.skillproof.backend.resume.repository;

import com.skillproof.backend.resume.entity.ResumeClaim;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResumeClaimRepository extends JpaRepository<ResumeClaim, Long> {
    List<ResumeClaim> findByResumeId(Long resumeId);
}
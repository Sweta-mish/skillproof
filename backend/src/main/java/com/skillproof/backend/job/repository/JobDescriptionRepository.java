package com.skillproof.backend.job.repository;

import com.skillproof.backend.job.entity.JobDescription;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobDescriptionRepository extends JpaRepository<JobDescription, Long> {
}
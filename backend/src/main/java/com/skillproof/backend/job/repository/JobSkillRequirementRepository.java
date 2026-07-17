package com.skillproof.backend.job.repository;

import com.skillproof.backend.job.entity.JobSkillRequirement;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface JobSkillRequirementRepository extends JpaRepository<JobSkillRequirement, Long> {
    List<JobSkillRequirement> findByJobDescriptionId(Long jobDescriptionId);
}
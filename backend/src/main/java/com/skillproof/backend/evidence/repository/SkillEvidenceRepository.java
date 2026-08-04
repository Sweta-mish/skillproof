package com.skillproof.backend.evidence.repository;

import com.skillproof.backend.evidence.entity.SkillEvidence;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SkillEvidenceRepository extends JpaRepository<SkillEvidence, Long> {

    List<SkillEvidence> findByEvidenceReportId(Long evidenceReportId);
}
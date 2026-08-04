package com.skillproof.backend.evidence.repository;

import com.skillproof.backend.evidence.entity.EvidenceReport;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EvidenceReportRepository extends JpaRepository<EvidenceReport, Long> {

    List<EvidenceReport> findByUserIdOrderByCreatedAtDesc(Long userId);
}
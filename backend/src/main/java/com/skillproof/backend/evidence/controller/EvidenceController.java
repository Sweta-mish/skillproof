package com.skillproof.backend.evidence.controller;

import com.skillproof.backend.common.dto.ApiResponse;
import com.skillproof.backend.evidence.dto.EvidenceAnalysisRequest;
import com.skillproof.backend.evidence.dto.EvidenceReportResponse;
import com.skillproof.backend.evidence.dto.SkillEvidenceResponse;
import com.skillproof.backend.evidence.entity.EvidenceReport;
import com.skillproof.backend.evidence.entity.SkillEvidence;
import com.skillproof.backend.evidence.service.EvidenceMatchingService;
import com.skillproof.backend.job.entity.JobSkillRequirement;
import com.skillproof.backend.repository.entity.RepositorySignal;
import com.skillproof.backend.resume.entity.ResumeClaim;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/evidence")
public class EvidenceController {

    private final EvidenceMatchingService evidenceMatchingService;

    public EvidenceController(EvidenceMatchingService evidenceMatchingService) {
        this.evidenceMatchingService = evidenceMatchingService;
    }

    @PostMapping("/analyze")
    public ResponseEntity<ApiResponse<EvidenceReportResponse>> analyze(
            @Valid @RequestBody EvidenceAnalysisRequest request,
            Authentication authentication
    ) {
        String email = authentication.getName();

        EvidenceReport report = evidenceMatchingService.generateReport(
                email,
                request.getJobDescriptionId(),
                request.getResumeId(),
                request.getRepositoryId()
        );

        EvidenceReportResponse response = toResponse(report);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    private EvidenceReportResponse toResponse(EvidenceReport report) {
        EvidenceReportResponse response = new EvidenceReportResponse();
        response.setId(report.getId());
        response.setJobDescriptionId(report.getJobDescription().getId());
        response.setResumeId(report.getResume().getId());
        response.setRepositoryId(report.getRepository().getId());
        response.setCreatedAt(report.getCreatedAt());

        List<SkillEvidenceResponse> skillEvidences = report.getSkillEvidences().stream()
                .map(this::toSkillEvidenceResponse)
                .collect(Collectors.toList());
        response.setSkillEvidences(skillEvidences);

        return response;
    }

    private SkillEvidenceResponse toSkillEvidenceResponse(SkillEvidence evidence) {
        SkillEvidenceResponse dto = new SkillEvidenceResponse();

        JobSkillRequirement requirement = evidence.getJobSkillRequirement();
        dto.setSkillName(requirement.getSkill().getName());
        dto.setCategory(requirement.getSkill().getCategory());
        dto.setImportance(requirement.getImportance());
        dto.setRequiredLevel(requirement.getRequiredLevel());
        dto.setMandatory(requirement.isMandatory());

        ResumeClaim claim = evidence.getResumeClaim();
        dto.setClaimed(claim != null);
        dto.setClaimContext(claim != null ? claim.getContext() : null);

        RepositorySignal signal = evidence.getRepositorySignal();
        dto.setRepositoryEvidenceFound(signal != null);
        dto.setRepositorySignalName(signal != null ? signal.getSignalName() : null);
        dto.setRepositoryFilePath(signal != null ? signal.getFilePath() : null);

        dto.setRating(evidence.getRating());
        dto.setExplanation(evidence.getExplanation());

        return dto;
    }
}
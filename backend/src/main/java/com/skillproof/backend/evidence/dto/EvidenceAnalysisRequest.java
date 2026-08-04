package com.skillproof.backend.evidence.dto;

import jakarta.validation.constraints.NotNull;

public class EvidenceAnalysisRequest {

    @NotNull(message = "jobDescriptionId is required")
    private Long jobDescriptionId;

    @NotNull(message = "resumeId is required")
    private Long resumeId;

    @NotNull(message = "repositoryId is required")
    private Long repositoryId;

    public Long getJobDescriptionId() { return jobDescriptionId; }
    public void setJobDescriptionId(Long jobDescriptionId) { this.jobDescriptionId = jobDescriptionId; }

    public Long getResumeId() { return resumeId; }
    public void setResumeId(Long resumeId) { this.resumeId = resumeId; }

    public Long getRepositoryId() { return repositoryId; }
    public void setRepositoryId(Long repositoryId) { this.repositoryId = repositoryId; }
}
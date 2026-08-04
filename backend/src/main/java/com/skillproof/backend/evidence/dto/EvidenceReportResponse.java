package com.skillproof.backend.evidence.dto;

import java.time.Instant;
import java.util.List;

public class EvidenceReportResponse {

    private Long id;
    private Long jobDescriptionId;
    private Long resumeId;
    private Long repositoryId;
    private Instant createdAt;
    private List<SkillEvidenceResponse> skillEvidences;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getJobDescriptionId() { return jobDescriptionId; }
    public void setJobDescriptionId(Long jobDescriptionId) { this.jobDescriptionId = jobDescriptionId; }

    public Long getResumeId() { return resumeId; }
    public void setResumeId(Long resumeId) { this.resumeId = resumeId; }

    public Long getRepositoryId() { return repositoryId; }
    public void setRepositoryId(Long repositoryId) { this.repositoryId = repositoryId; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }

    public List<SkillEvidenceResponse> getSkillEvidences() { return skillEvidences; }
    public void setSkillEvidences(List<SkillEvidenceResponse> skillEvidences) { this.skillEvidences = skillEvidences; }
}
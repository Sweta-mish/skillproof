package com.skillproof.backend.evidence.entity;

import com.skillproof.backend.job.entity.JobSkillRequirement;
import com.skillproof.backend.repository.entity.RepositorySignal;
import com.skillproof.backend.resume.entity.ResumeClaim;
import jakarta.persistence.*;

@Entity
@Table(name = "skill_evidences")
public class SkillEvidence {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "evidence_report_id", nullable = false)
    private EvidenceReport evidenceReport;

    // the specific job requirement being evaluated (gives us the skill + importance + mandatory flag)
    @ManyToOne(optional = false)
    @JoinColumn(name = "job_skill_requirement_id", nullable = false)
    private JobSkillRequirement jobSkillRequirement;

    // null if the skill wasn't found among the candidate's resume claims
    @ManyToOne
    @JoinColumn(name = "resume_claim_id")
    private ResumeClaim resumeClaim;

    // null if no repository signal matched this skill's category/keywords
    @ManyToOne
    @JoinColumn(name = "repository_signal_id")
    private RepositorySignal repositorySignal;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EvidenceRating rating;

    // human-readable, deterministic explanation of how the rating was derived
    @Column(nullable = false, length = 500)
    private String explanation;

    // getters and setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public EvidenceReport getEvidenceReport() { return evidenceReport; }
    public void setEvidenceReport(EvidenceReport evidenceReport) { this.evidenceReport = evidenceReport; }

    public JobSkillRequirement getJobSkillRequirement() { return jobSkillRequirement; }
    public void setJobSkillRequirement(JobSkillRequirement jobSkillRequirement) { this.jobSkillRequirement = jobSkillRequirement; }

    public ResumeClaim getResumeClaim() { return resumeClaim; }
    public void setResumeClaim(ResumeClaim resumeClaim) { this.resumeClaim = resumeClaim; }

    public RepositorySignal getRepositorySignal() { return repositorySignal; }
    public void setRepositorySignal(RepositorySignal repositorySignal) { this.repositorySignal = repositorySignal; }

    public EvidenceRating getRating() { return rating; }
    public void setRating(EvidenceRating rating) { this.rating = rating; }

    public String getExplanation() { return explanation; }
    public void setExplanation(String explanation) { this.explanation = explanation; }
}
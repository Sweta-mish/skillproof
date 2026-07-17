package com.skillproof.backend.resume.entity;

import com.skillproof.backend.job.entity.Skill;
import jakarta.persistence.*;

@Entity
@Table(name = "resume_claims")
public class ResumeClaim {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "resume_id", nullable = false)
    private Resume resume;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "skill_id", nullable = false)
    private Skill skill;

    @Enumerated(EnumType.STRING)
    @Column(name = "evidence_status", nullable = false)
    private EvidenceStatus evidenceStatus;

    @Column(name = "context", columnDefinition = "TEXT")
    private String context;

    public ResumeClaim() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Resume getResume() { return resume; }
    public void setResume(Resume resume) { this.resume = resume; }

    public Skill getSkill() { return skill; }
    public void setSkill(Skill skill) { this.skill = skill; }

    public EvidenceStatus getEvidenceStatus() { return evidenceStatus; }
    public void setEvidenceStatus(EvidenceStatus evidenceStatus) { this.evidenceStatus = evidenceStatus; }

    public String getContext() { return context; }
    public void setContext(String context) { this.context = context; }
}
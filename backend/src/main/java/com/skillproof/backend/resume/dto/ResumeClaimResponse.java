package com.skillproof.backend.resume.dto;

import com.skillproof.backend.resume.entity.EvidenceStatus;

public class ResumeClaimResponse {

    private String skillName;
    private String category;
    private String context;
    private EvidenceStatus evidenceStatus;

    public String getSkillName() { return skillName; }
    public void setSkillName(String skillName) { this.skillName = skillName; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getContext() { return context; }
    public void setContext(String context) { this.context = context; }

    public EvidenceStatus getEvidenceStatus() { return evidenceStatus; }
    public void setEvidenceStatus(EvidenceStatus evidenceStatus) { this.evidenceStatus = evidenceStatus; }
}
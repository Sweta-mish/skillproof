package com.skillproof.backend.resume.dto;

import java.util.List;

public class LlmResumeExtractionResult {

    private String candidateName;
    private List<LlmExtractedResumeSkill> skills;

    public String getCandidateName() { return candidateName; }
    public void setCandidateName(String candidateName) { this.candidateName = candidateName; }

    public List<LlmExtractedResumeSkill> getSkills() { return skills; }
    public void setSkills(List<LlmExtractedResumeSkill> skills) { this.skills = skills; }
}
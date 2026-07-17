package com.skillproof.backend.job.dto;

import java.util.List;

public class LlmSkillExtractionResult {

    private String targetRole;
    private List<LlmExtractedSkill> skills;

    public String getTargetRole() { return targetRole; }
    public void setTargetRole(String targetRole) { this.targetRole = targetRole; }

    public List<LlmExtractedSkill> getSkills() { return skills; }
    public void setSkills(List<LlmExtractedSkill> skills) { this.skills = skills; }
}
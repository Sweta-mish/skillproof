package com.skillproof.backend.job.dto;

import java.util.List;

public class JobDescriptionResponse {

    private Long id;
    private String targetRole;
    private List<SkillRequirementResponse> skills;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTargetRole() { return targetRole; }
    public void setTargetRole(String targetRole) { this.targetRole = targetRole; }

    public List<SkillRequirementResponse> getSkills() { return skills; }
    public void setSkills(List<SkillRequirementResponse> skills) { this.skills = skills; }
}
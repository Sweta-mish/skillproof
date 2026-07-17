package com.skillproof.backend.resume.dto;

public class LlmExtractedResumeSkill {

    private String skillName;
    private String category;
    private String context;

    public String getSkillName() { return skillName; }
    public void setSkillName(String skillName) { this.skillName = skillName; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getContext() { return context; }
    public void setContext(String context) { this.context = context; }
}
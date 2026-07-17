package com.skillproof.backend.resume.dto;

public class ValidatedResumeSkill {

    private final String skillName;
    private final String category;
    private final String context;

    public ValidatedResumeSkill(String skillName, String category, String context) {
        this.skillName = skillName;
        this.category = category;
        this.context = context;
    }

    public String getSkillName() { return skillName; }
    public String getCategory() { return category; }
    public String getContext() { return context; }
}
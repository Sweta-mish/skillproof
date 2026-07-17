package com.skillproof.backend.job.dto;

public class LlmExtractedSkill {

    private String skillName;
    private String category;
    private String importance;
    private String requiredLevel;
    private boolean mandatory;
    private String explicitExperience;

    public String getSkillName() { return skillName; }
    public void setSkillName(String skillName) { this.skillName = skillName; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getImportance() { return importance; }
    public void setImportance(String importance) { this.importance = importance; }

    public String getRequiredLevel() { return requiredLevel; }
    public void setRequiredLevel(String requiredLevel) { this.requiredLevel = requiredLevel; }

    public boolean isMandatory() { return mandatory; }
    public void setMandatory(boolean mandatory) { this.mandatory = mandatory; }

    public String getExplicitExperience() { return explicitExperience; }
    public void setExplicitExperience(String explicitExperience) { this.explicitExperience = explicitExperience; }
}
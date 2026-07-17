package com.skillproof.backend.job.dto;

import com.skillproof.backend.job.entity.Importance;
import com.skillproof.backend.job.entity.ProficiencyLevel;

public class SkillRequirementResponse {

    private String skillName;
    private String category;
    private Importance importance;
    private ProficiencyLevel requiredLevel;
    private boolean mandatory;
    private String explicitExperience;

    public String getSkillName() { return skillName; }
    public void setSkillName(String skillName) { this.skillName = skillName; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public Importance getImportance() { return importance; }
    public void setImportance(Importance importance) { this.importance = importance; }

    public ProficiencyLevel getRequiredLevel() { return requiredLevel; }
    public void setRequiredLevel(ProficiencyLevel requiredLevel) { this.requiredLevel = requiredLevel; }

    public boolean isMandatory() { return mandatory; }
    public void setMandatory(boolean mandatory) { this.mandatory = mandatory; }

    public String getExplicitExperience() { return explicitExperience; }
    public void setExplicitExperience(String explicitExperience) { this.explicitExperience = explicitExperience; }
}
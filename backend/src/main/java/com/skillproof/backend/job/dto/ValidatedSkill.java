package com.skillproof.backend.job.dto;

import com.skillproof.backend.job.entity.Importance;
import com.skillproof.backend.job.entity.ProficiencyLevel;

public class ValidatedSkill {

    private final String skillName;
    private final String category;
    private final Importance importance;
    private final ProficiencyLevel requiredLevel;
    private final boolean mandatory;
    private final String explicitExperience;

    public ValidatedSkill(String skillName, String category, Importance importance,
                          ProficiencyLevel requiredLevel, boolean mandatory, String explicitExperience) {
        this.skillName = skillName;
        this.category = category;
        this.importance = importance;
        this.requiredLevel = requiredLevel;
        this.mandatory = mandatory;
        this.explicitExperience = explicitExperience;
    }

    public String getSkillName() { return skillName; }
    public String getCategory() { return category; }
    public Importance getImportance() { return importance; }
    public ProficiencyLevel getRequiredLevel() { return requiredLevel; }
    public boolean isMandatory() { return mandatory; }
    public String getExplicitExperience() { return explicitExperience; }
}
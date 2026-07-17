package com.skillproof.backend.job.dto;

public class SkillValidationResult {

    private final boolean valid;
    private final ValidatedSkill skill;
    private final String rawSkillName;
    private final String rejectionReason;

    private SkillValidationResult(boolean valid, ValidatedSkill skill, String rawSkillName, String rejectionReason) {
        this.valid = valid;
        this.skill = skill;
        this.rawSkillName = rawSkillName;
        this.rejectionReason = rejectionReason;
    }

    public static SkillValidationResult success(ValidatedSkill skill) {
        return new SkillValidationResult(true, skill, skill.getSkillName(), null);
    }

    public static SkillValidationResult failure(String rawSkillName, String reason) {
        return new SkillValidationResult(false, null, rawSkillName, reason);
    }

    public boolean isValid() { return valid; }
    public ValidatedSkill getSkill() { return skill; }
    public String getRawSkillName() { return rawSkillName; }
    public String getRejectionReason() { return rejectionReason; }
}
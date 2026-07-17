package com.skillproof.backend.job.service;

import com.skillproof.backend.job.dto.LlmExtractedSkill;
import com.skillproof.backend.job.dto.SkillValidationResult;
import com.skillproof.backend.job.dto.ValidatedSkill;
import com.skillproof.backend.job.entity.Importance;
import com.skillproof.backend.job.entity.ProficiencyLevel;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class LlmResponseValidator {

    public List<SkillValidationResult> validate(List<LlmExtractedSkill> rawSkills) {
        List<SkillValidationResult> results = new ArrayList<>();

        if (rawSkills == null) {
            return results;
        }

        for (LlmExtractedSkill raw : rawSkills) {
            results.add(validateOne(raw));
        }

        return results;
    }

    private SkillValidationResult validateOne(LlmExtractedSkill raw) {
        if (raw.getSkillName() == null || raw.getSkillName().isBlank()) {
            return SkillValidationResult.failure("(unnamed)", "Missing skill name");
        }

        String skillName = raw.getSkillName().trim();

        Importance importance = parseImportance(raw.getImportance());
        if (importance == null) {
            return SkillValidationResult.failure(skillName,
                    "Invalid importance value: '" + raw.getImportance() + "'");
        }

        ProficiencyLevel requiredLevel = parseProficiencyLevel(raw.getRequiredLevel());
        if (requiredLevel == null) {
            return SkillValidationResult.failure(skillName,
                    "Invalid required level value: '" + raw.getRequiredLevel() + "'");
        }

        String category = raw.getCategory() != null ? raw.getCategory().trim() : null;
        String explicitExperience = raw.getExplicitExperience() != null
                ? raw.getExplicitExperience().trim() : null;

        ValidatedSkill validated = new ValidatedSkill(
                skillName, category, importance, requiredLevel, raw.isMandatory(), explicitExperience
        );

        return SkillValidationResult.success(validated);
    }

    private Importance parseImportance(String raw) {
        if (raw == null) return null;
        try {
            return Importance.valueOf(raw.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    private ProficiencyLevel parseProficiencyLevel(String raw) {
        if (raw == null) return null;
        try {
            return ProficiencyLevel.valueOf(raw.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}
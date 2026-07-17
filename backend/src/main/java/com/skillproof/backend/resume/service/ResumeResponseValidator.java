package com.skillproof.backend.resume.service;

import com.skillproof.backend.resume.dto.LlmExtractedResumeSkill;
import com.skillproof.backend.resume.dto.ValidatedResumeSkill;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ResumeResponseValidator {

    public List<ValidatedResumeSkill> validate(List<LlmExtractedResumeSkill> rawSkills) {
        List<ValidatedResumeSkill> results = new ArrayList<>();

        if (rawSkills == null) {
            return results;
        }

        for (LlmExtractedResumeSkill raw : rawSkills) {
            if (raw.getSkillName() == null || raw.getSkillName().isBlank()) {
                continue;
            }

            String skillName = raw.getSkillName().trim();
            String category = raw.getCategory() != null ? raw.getCategory().trim() : "General";
            String context = raw.getContext() != null ? raw.getContext().trim() : null;

            results.add(new ValidatedResumeSkill(skillName, category, context));
        }

        return results;
    }
}
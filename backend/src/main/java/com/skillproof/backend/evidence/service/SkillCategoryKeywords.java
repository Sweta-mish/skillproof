package com.skillproof.backend.evidence.service;

import com.skillproof.backend.repository.entity.SignalCategory;

import java.util.List;
import java.util.Map;

/**
 * Static, hardcoded mapping from a repository SignalCategory to the skill-name
 * keywords it counts as evidence for. Deliberately not LLM-based or fuzzy —
 * kept simple and explainable, same discipline as the Phase 6 detectors.
 */
public final class SkillCategoryKeywords {

    private static final Map<SignalCategory, List<String>> KEYWORDS = Map.of(
            SignalCategory.SECURITY, List.of(
                    "spring security", "jwt", "oauth", "authentication", "authorization", "security"
            ),
            SignalCategory.TESTING, List.of(
                    "junit", "mockito", "testing", "unit testing", "integration testing", "test"
            ),
            SignalCategory.REST_API, List.of(
                    "rest api", "spring boot", "spring mvc", "api design", "restful", "rest"
            ),
            SignalCategory.DATABASE, List.of(
                    "sql", "postgresql", "mysql", "jpa", "hibernate", "database design", "database"
            ),
            SignalCategory.PROJECT_CONFIG, List.of(
                    "maven", "gradle", "build tools", "ci/cd", "docker"
            )
    );

    private SkillCategoryKeywords() {
    }

    /** True if the given skill name is considered covered by this signal category. */
    public static boolean matches(SignalCategory category, String skillName) {
        if (skillName == null) return false;
        String normalized = skillName.trim().toLowerCase();
        List<String> keywords = KEYWORDS.getOrDefault(category, List.of());
        for (String keyword : keywords) {
            if (normalized.contains(keyword) || keyword.contains(normalized)) {
                return true;
            }
        }
        return false;
    }
}
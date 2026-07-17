package com.skillproof.backend.common.dto;

import com.skillproof.backend.user.entity.CandidateProfile;
import com.skillproof.backend.user.entity.ExperienceLevel;

public class CandidateProfileResponse {

    private String name;
    private String currentEducation;
    private Integer graduationYear;
    private String preferredRole;
    private ExperienceLevel experienceLevel;

    public static CandidateProfileResponse fromEntity(CandidateProfile profile) {
        CandidateProfileResponse response = new CandidateProfileResponse();
        response.name = profile.getName();
        response.currentEducation = profile.getCurrentEducation();
        response.graduationYear = profile.getGraduationYear();
        response.preferredRole = profile.getPreferredRole();
        response.experienceLevel = profile.getExperienceLevel();
        return response;
    }

    public static CandidateProfileResponse empty() {
        return new CandidateProfileResponse();
    }

    // Getters only (read-only response)

    public String getName() { return name; }
    public String getCurrentEducation() { return currentEducation; }
    public Integer getGraduationYear() { return graduationYear; }
    public String getPreferredRole() { return preferredRole; }
    public ExperienceLevel getExperienceLevel() { return experienceLevel; }
}
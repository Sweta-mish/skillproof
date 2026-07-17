package com.skillproof.backend.common.dto;

import com.skillproof.backend.user.entity.ExperienceLevel;
import jakarta.validation.constraints.NotBlank;

public class CandidateProfileRequest {

    @NotBlank(message = "Name is required")
    private String name;

    private String currentEducation;

    private Integer graduationYear;

    private String preferredRole;

    private ExperienceLevel experienceLevel;

    // Getters and setters

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCurrentEducation() { return currentEducation; }
    public void setCurrentEducation(String currentEducation) { this.currentEducation = currentEducation; }

    public Integer getGraduationYear() { return graduationYear; }
    public void setGraduationYear(Integer graduationYear) { this.graduationYear = graduationYear; }

    public String getPreferredRole() { return preferredRole; }
    public void setPreferredRole(String preferredRole) { this.preferredRole = preferredRole; }

    public ExperienceLevel getExperienceLevel() { return experienceLevel; }
    public void setExperienceLevel(ExperienceLevel experienceLevel) { this.experienceLevel = experienceLevel; }
}
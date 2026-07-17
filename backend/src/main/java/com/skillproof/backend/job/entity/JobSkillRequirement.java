package com.skillproof.backend.job.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "job_skill_requirements")
public class JobSkillRequirement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "job_description_id", nullable = false)
    private JobDescription jobDescription;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "skill_id", nullable = false)
    private Skill skill;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Importance importance;

    @Enumerated(EnumType.STRING)
    @Column(name = "required_level", nullable = false)
    private ProficiencyLevel requiredLevel;

    @Column(nullable = false)
    private boolean mandatory;

    @Column(name = "explicit_experience")
    private String explicitExperience;

    public JobSkillRequirement() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public JobDescription getJobDescription() {
        return jobDescription;
    }

    public void setJobDescription(JobDescription jobDescription) {
        this.jobDescription = jobDescription;
    }

    public Skill getSkill() {
        return skill;
    }

    public void setSkill(Skill skill) {
        this.skill = skill;
    }

    public Importance getImportance() {
        return importance;
    }

    public void setImportance(Importance importance) {
        this.importance = importance;
    }

    public ProficiencyLevel getRequiredLevel() {
        return requiredLevel;
    }

    public void setRequiredLevel(ProficiencyLevel requiredLevel) {
        this.requiredLevel = requiredLevel;
    }

    public boolean isMandatory() {
        return mandatory;
    }

    public void setMandatory(boolean mandatory) {
        this.mandatory = mandatory;
    }

    public String getExplicitExperience() {
        return explicitExperience;
    }

    public void setExplicitExperience(String explicitExperience) {
        this.explicitExperience = explicitExperience;
    }
}
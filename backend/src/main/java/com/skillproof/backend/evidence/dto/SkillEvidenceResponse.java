package com.skillproof.backend.evidence.dto;

import com.skillproof.backend.evidence.entity.EvidenceRating;
import com.skillproof.backend.job.entity.Importance;
import com.skillproof.backend.job.entity.ProficiencyLevel;

public class SkillEvidenceResponse {

    private String skillName;
    private String category;
    private Importance importance;
    private ProficiencyLevel requiredLevel;
    private boolean mandatory;

    private boolean claimed;
    private String claimContext;

    private boolean repositoryEvidenceFound;
    private String repositorySignalName;
    private String repositoryFilePath;

    private EvidenceRating rating;
    private String explanation;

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

    public boolean isClaimed() { return claimed; }
    public void setClaimed(boolean claimed) { this.claimed = claimed; }

    public String getClaimContext() { return claimContext; }
    public void setClaimContext(String claimContext) { this.claimContext = claimContext; }

    public boolean isRepositoryEvidenceFound() { return repositoryEvidenceFound; }
    public void setRepositoryEvidenceFound(boolean repositoryEvidenceFound) { this.repositoryEvidenceFound = repositoryEvidenceFound; }

    public String getRepositorySignalName() { return repositorySignalName; }
    public void setRepositorySignalName(String repositorySignalName) { this.repositorySignalName = repositorySignalName; }

    public String getRepositoryFilePath() { return repositoryFilePath; }
    public void setRepositoryFilePath(String repositoryFilePath) { this.repositoryFilePath = repositoryFilePath; }

    public EvidenceRating getRating() { return rating; }
    public void setRating(EvidenceRating rating) { this.rating = rating; }

    public String getExplanation() { return explanation; }
    public void setExplanation(String explanation) { this.explanation = explanation; }
}
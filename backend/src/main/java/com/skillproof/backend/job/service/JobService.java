package com.skillproof.backend.job.service;

import com.skillproof.backend.job.dto.*;
import com.skillproof.backend.job.entity.JobDescription;
import com.skillproof.backend.job.entity.JobSkillRequirement;
import com.skillproof.backend.job.entity.Skill;
import com.skillproof.backend.job.repository.JobDescriptionRepository;
import com.skillproof.backend.job.repository.JobSkillRequirementRepository;
import com.skillproof.backend.job.repository.SkillRepository;
import com.skillproof.backend.user.entity.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class JobService {

    private final JobDescriptionRepository jobDescriptionRepository;
    private final SkillRepository skillRepository;
    private final JobSkillRequirementRepository jobSkillRequirementRepository;
    private final JobExtractionService jobExtractionService;
    private final LlmResponseValidator llmResponseValidator;

    public JobService(JobDescriptionRepository jobDescriptionRepository,
                      SkillRepository skillRepository,
                      JobSkillRequirementRepository jobSkillRequirementRepository,
                      JobExtractionService jobExtractionService,
                      LlmResponseValidator llmResponseValidator) {
        this.jobDescriptionRepository = jobDescriptionRepository;
        this.skillRepository = skillRepository;
        this.jobSkillRequirementRepository = jobSkillRequirementRepository;
        this.jobExtractionService = jobExtractionService;
        this.llmResponseValidator = llmResponseValidator;
    }

    @Transactional
    public JobDescriptionResponse analyzeJobDescription(JobDescriptionRequest request, User user) {

        // Step 1: Ask the LLM to extract structured skills from the raw JD text
        LlmSkillExtractionResult extractionResult = jobExtractionService.extractSkills(request.getRawText());

        // Step 2: Validate every extracted skill before trusting it
        List<SkillValidationResult> validationResults = llmResponseValidator.validate(extractionResult.getSkills());

        // Step 3: Save the JobDescription first, so we have an id to link skills to
        JobDescription jobDescription = new JobDescription();
        jobDescription.setUser(user);
        jobDescription.setRawText(request.getRawText());
        jobDescription.setTargetRole(extractionResult.getTargetRole());
        jobDescription = jobDescriptionRepository.save(jobDescription);

        // Step 4: For each valid skill, find-or-create the Skill row, then save the requirement
        List<SkillRequirementResponse> responseSkills = new ArrayList<>();

        for (SkillValidationResult result : validationResults) {
            if (!result.isValid()) {
                // Skipped silently for now; logging this properly comes later.
                // A malformed skill from the LLM should not break the whole JD analysis.
                continue;
            }

            ValidatedSkill validated = result.getSkill();
            Skill skill = findOrCreateSkill(validated.getSkillName(), validated.getCategory());

            JobSkillRequirement requirement = new JobSkillRequirement();
            requirement.setJobDescription(jobDescription);
            requirement.setSkill(skill);
            requirement.setImportance(validated.getImportance());
            requirement.setRequiredLevel(validated.getRequiredLevel());
            requirement.setMandatory(validated.isMandatory());
            requirement.setExplicitExperience(validated.getExplicitExperience());
            jobSkillRequirementRepository.save(requirement);

            responseSkills.add(toResponse(validated));
        }

        // Step 5: Build the response for the frontend
        JobDescriptionResponse response = new JobDescriptionResponse();
        response.setId(jobDescription.getId());
        response.setTargetRole(jobDescription.getTargetRole());
        response.setSkills(responseSkills);
        return response;
    }

    private Skill findOrCreateSkill(String name, String category) {
        return skillRepository.findByNameIgnoreCase(name)
                .orElseGet(() -> {
                    Skill newSkill = new Skill();
                    newSkill.setName(name);
                    newSkill.setCategory(category);
                    return skillRepository.save(newSkill);
                });
    }

    private SkillRequirementResponse toResponse(ValidatedSkill validated) {
        SkillRequirementResponse response = new SkillRequirementResponse();
        response.setSkillName(validated.getSkillName());
        response.setCategory(validated.getCategory());
        response.setImportance(validated.getImportance());
        response.setRequiredLevel(validated.getRequiredLevel());
        response.setMandatory(validated.isMandatory());
        response.setExplicitExperience(validated.getExplicitExperience());
        return response;
    }
}
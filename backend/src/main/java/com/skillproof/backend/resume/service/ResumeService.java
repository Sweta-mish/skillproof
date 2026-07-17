package com.skillproof.backend.resume.service;

import com.skillproof.backend.job.entity.Skill;
import com.skillproof.backend.job.repository.SkillRepository;
import com.skillproof.backend.resume.dto.LlmResumeExtractionResult;
import com.skillproof.backend.resume.dto.ResumeAnalysisResponse;
import com.skillproof.backend.resume.dto.ResumeClaimResponse;
import com.skillproof.backend.resume.dto.ValidatedResumeSkill;
import com.skillproof.backend.resume.entity.EvidenceStatus;
import com.skillproof.backend.resume.entity.Resume;
import com.skillproof.backend.resume.entity.ResumeClaim;
import com.skillproof.backend.resume.repository.ResumeClaimRepository;
import com.skillproof.backend.resume.repository.ResumeRepository;
import com.skillproof.backend.user.entity.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

@Service
public class ResumeService {

    private final ResumeExtractionService resumeExtractionService;
    private final ResumeAnalysisService resumeAnalysisService;
    private final ResumeResponseValidator resumeResponseValidator;
    private final ResumeRepository resumeRepository;
    private final ResumeClaimRepository resumeClaimRepository;
    private final SkillRepository skillRepository;

    public ResumeService(ResumeExtractionService resumeExtractionService,
                         ResumeAnalysisService resumeAnalysisService,
                         ResumeResponseValidator resumeResponseValidator,
                         ResumeRepository resumeRepository,
                         ResumeClaimRepository resumeClaimRepository,
                         SkillRepository skillRepository) {
        this.resumeExtractionService = resumeExtractionService;
        this.resumeAnalysisService = resumeAnalysisService;
        this.resumeResponseValidator = resumeResponseValidator;
        this.resumeRepository = resumeRepository;
        this.resumeClaimRepository = resumeClaimRepository;
        this.skillRepository = skillRepository;
    }

    @Transactional
    public ResumeAnalysisResponse analyzeResume(MultipartFile file, User user) {

        // Step 1: Extract raw text from the PDF
        String rawText = resumeExtractionService.extractText(file);

        // Step 2: Save the Resume first, so we have an id to link claims to
        Resume resume = new Resume();
        resume.setUser(user);
        resume.setRawText(rawText);
        resume = resumeRepository.save(resume);

        // Step 3: Ask the LLM to extract claimed skills
        LlmResumeExtractionResult extractionResult = resumeAnalysisService.analyzeResume(rawText);
        // Step 4: Validate every extracted skill before trusting it
        List<ValidatedResumeSkill> validatedSkills = resumeResponseValidator.validate(extractionResult.getSkills());

        // Step 5: For each valid skill, find-or-create the Skill row, then save the claim
        List<ResumeClaimResponse> responseClaims = new ArrayList<>();

        for (ValidatedResumeSkill validated : validatedSkills) {
            Skill skill = findOrCreateSkill(validated.getSkillName(), validated.getCategory());

            ResumeClaim claim = new ResumeClaim();
            claim.setResume(resume);
            claim.setSkill(skill);
            claim.setEvidenceStatus(EvidenceStatus.CLAIMED);
            claim.setContext(validated.getContext());
            resumeClaimRepository.save(claim);

            responseClaims.add(toResponse(validated));
        }

        // Step 6: Build the response for the frontend
        ResumeAnalysisResponse response = new ResumeAnalysisResponse();
        response.setId(resume.getId());
        response.setClaims(responseClaims);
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

    private ResumeClaimResponse toResponse(ValidatedResumeSkill validated) {
        ResumeClaimResponse response = new ResumeClaimResponse();
        response.setSkillName(validated.getSkillName());
        response.setCategory(validated.getCategory());
        response.setContext(validated.getContext());
        response.setEvidenceStatus(EvidenceStatus.CLAIMED);
        return response;
    }
}
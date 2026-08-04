package com.skillproof.backend.evidence.service;

import com.skillproof.backend.evidence.entity.*;
import com.skillproof.backend.evidence.repository.EvidenceReportRepository;
import com.skillproof.backend.job.entity.JobDescription;
import com.skillproof.backend.job.entity.JobSkillRequirement;
import com.skillproof.backend.job.repository.JobDescriptionRepository;
import com.skillproof.backend.job.repository.JobSkillRequirementRepository;
import com.skillproof.backend.repository.entity.Repository;
import com.skillproof.backend.repository.entity.RepositorySignal;
import com.skillproof.backend.repository.entity.SignalStrength;
import com.skillproof.backend.repository.repository.RepositoryRepository;
import com.skillproof.backend.repository.repository.RepositorySignalRepository;
import com.skillproof.backend.resume.entity.Resume;
import com.skillproof.backend.resume.entity.ResumeClaim;
import com.skillproof.backend.resume.repository.ResumeClaimRepository;
import com.skillproof.backend.resume.repository.ResumeRepository;
import com.skillproof.backend.user.entity.User;
import com.skillproof.backend.user.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class EvidenceMatchingService {

    private final JobDescriptionRepository jobDescriptionRepository;
    private final JobSkillRequirementRepository jobSkillRequirementRepository;
    private final ResumeRepository resumeRepository;
    private final ResumeClaimRepository resumeClaimRepository;
    private final RepositoryRepository repositoryRepository;
    private final RepositorySignalRepository repositorySignalRepository;
    private final EvidenceReportRepository evidenceReportRepository;
    private final UserRepository userRepository;

    public EvidenceMatchingService(JobDescriptionRepository jobDescriptionRepository,
                                   JobSkillRequirementRepository jobSkillRequirementRepository,
                                   ResumeRepository resumeRepository,
                                   ResumeClaimRepository resumeClaimRepository,
                                   RepositoryRepository repositoryRepository,
                                   RepositorySignalRepository repositorySignalRepository,
                                   EvidenceReportRepository evidenceReportRepository,
                                   UserRepository userRepository) {
        this.jobDescriptionRepository = jobDescriptionRepository;
        this.jobSkillRequirementRepository = jobSkillRequirementRepository;
        this.resumeRepository = resumeRepository;
        this.resumeClaimRepository = resumeClaimRepository;
        this.repositoryRepository = repositoryRepository;
        this.repositorySignalRepository = repositorySignalRepository;
        this.evidenceReportRepository = evidenceReportRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public EvidenceReport generateReport(String username, Long jobDescriptionId, Long resumeId, Long repositoryId) {
        User user = userRepository.findByEmail(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        JobDescription jobDescription = jobDescriptionRepository.findById(jobDescriptionId)
                .orElseThrow(() -> new IllegalArgumentException("Job description not found"));

        Resume resume = resumeRepository.findById(resumeId)
                .orElseThrow(() -> new IllegalArgumentException("Resume not found"));

        Repository repository = repositoryRepository.findById(repositoryId)
                .orElseThrow(() -> new IllegalArgumentException("Repository not found"));

        List<JobSkillRequirement> requirements = jobSkillRequirementRepository.findByJobDescriptionId(jobDescriptionId);
        List<ResumeClaim> claims = resumeClaimRepository.findByResumeId(resumeId);
        List<RepositorySignal> signals = repositorySignalRepository.findByRepositoryId(repositoryId);

        EvidenceReport report = new EvidenceReport();
        report.setUser(user);
        report.setJobDescription(jobDescription);
        report.setResume(resume);
        report.setRepository(repository);

        for (JobSkillRequirement requirement : requirements) {
            String skillName = requirement.getSkill().getName();

            Optional<ResumeClaim> matchingClaim = claims.stream()
                    .filter(claim -> claim.getSkill().getId().equals(requirement.getSkill().getId()))
                    .findFirst();

            RepositorySignal bestSignal = signals.stream()
                    .filter(signal -> SkillCategoryKeywords.matches(signal.getCategory(), skillName))
                    .max((a, b) -> compareStrength(a.getStrength(), b.getStrength()))
                    .orElse(null);

            SkillEvidence evidence = new SkillEvidence();
            evidence.setEvidenceReport(report);
            evidence.setJobSkillRequirement(requirement);
            evidence.setResumeClaim(matchingClaim.orElse(null));
            evidence.setRepositorySignal(bestSignal);
            evidence.setRating(deriveRating(matchingClaim.isPresent(), bestSignal));
            evidence.setExplanation(buildExplanation(skillName, matchingClaim.isPresent(), bestSignal));

            report.getSkillEvidences().add(evidence);
        }

        return evidenceReportRepository.save(report);
    }

    private EvidenceRating deriveRating(boolean claimed, RepositorySignal bestSignal) {
        if (bestSignal != null) {
            return switch (bestSignal.getStrength()) {
                case STRONG -> EvidenceRating.STRONG;
                case MEDIUM -> EvidenceRating.MEDIUM;
                case WEAK -> EvidenceRating.WEAK;
            };
        }
        return claimed ? EvidenceRating.CLAIMED_ONLY : EvidenceRating.NO_EVIDENCE;
    }

    private String buildExplanation(String skillName, boolean claimed, RepositorySignal bestSignal) {
        StringBuilder sb = new StringBuilder();
        sb.append(claimed ? "Claimed on resume. " : "Not claimed on resume. ");
        if (bestSignal != null) {
            sb.append(bestSignal.getStrength())
                    .append(" repository evidence found in ")
                    .append(bestSignal.getFilePath() != null ? bestSignal.getFilePath() : "the repository")
                    .append(" (")
                    .append(bestSignal.getCategory())
                    .append(").");
        } else {
            sb.append("No repository evidence found for ").append(skillName).append(".");
        }
        return sb.toString();
    }

    private int compareStrength(SignalStrength a, SignalStrength b) {
        return rank(a) - rank(b);
    }

    private int rank(SignalStrength strength) {
        return switch (strength) {
            case WEAK -> 0;
            case MEDIUM -> 1;
            case STRONG -> 2;
        };
    }
}
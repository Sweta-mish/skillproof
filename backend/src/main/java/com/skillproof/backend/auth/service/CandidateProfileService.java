package com.skillproof.backend.auth.service;

import com.skillproof.backend.common.dto.CandidateProfileRequest;
import com.skillproof.backend.common.dto.CandidateProfileResponse;
import com.skillproof.backend.user.entity.CandidateProfile;
import com.skillproof.backend.user.entity.User;
import com.skillproof.backend.user.repository.CandidateProfileRepository;
import com.skillproof.backend.user.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class CandidateProfileService {

    private final CandidateProfileRepository profileRepository;
    private final UserRepository userRepository;

    public CandidateProfileService(CandidateProfileRepository profileRepository,
                                   UserRepository userRepository) {
        this.profileRepository = profileRepository;
        this.userRepository = userRepository;
    }

    public CandidateProfileResponse getProfile(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return profileRepository.findByUserId(user.getId())
                .map(CandidateProfileResponse::fromEntity)
                .orElseGet(CandidateProfileResponse::empty);
    }

    public CandidateProfileResponse createOrUpdateProfile(String email, CandidateProfileRequest request) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        CandidateProfile profile = profileRepository.findByUserId(user.getId())
                .orElseGet(() -> {
                    CandidateProfile newProfile = new CandidateProfile();
                    newProfile.setUser(user);
                    return newProfile;
                });

        profile.setName(request.getName());
        profile.setCurrentEducation(request.getCurrentEducation());
        profile.setGraduationYear(request.getGraduationYear());
        profile.setPreferredRole(request.getPreferredRole());
        profile.setExperienceLevel(request.getExperienceLevel());

        CandidateProfile saved = profileRepository.save(profile);
        return CandidateProfileResponse.fromEntity(saved);
    }
}
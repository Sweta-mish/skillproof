package com.skillproof.backend.user.controller;

import com.skillproof.backend.common.dto.ApiResponse;
import com.skillproof.backend.common.dto.CandidateProfileRequest;
import com.skillproof.backend.common.dto.CandidateProfileResponse;
import com.skillproof.backend.auth.service.CandidateProfileService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class CandidateProfileController {

    private final CandidateProfileService profileService;

    public CandidateProfileController(CandidateProfileService profileService) {
        this.profileService = profileService;
    }

    @GetMapping("/profile")
    public ApiResponse<CandidateProfileResponse> getProfile(Authentication authentication) {
        String email = authentication.getName();
        CandidateProfileResponse response = profileService.getProfile(email);
        return ApiResponse.success(response);
    }

    @PutMapping("/profile")
    public ApiResponse<CandidateProfileResponse> updateProfile(
            Authentication authentication,
            @Valid @RequestBody CandidateProfileRequest request) {
        String email = authentication.getName();
        CandidateProfileResponse response = profileService.createOrUpdateProfile(email, request);
        return ApiResponse.success(response);
    }
}
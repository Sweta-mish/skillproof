package com.skillproof.backend.job.controller;

import com.skillproof.backend.job.dto.JobDescriptionRequest;
import com.skillproof.backend.job.dto.JobDescriptionResponse;
import com.skillproof.backend.job.service.JobService;
import com.skillproof.backend.user.entity.User;
import com.skillproof.backend.user.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import com.skillproof.backend.common.dto.ApiResponse;

@RestController
@RequestMapping("/job")
public class JobController {

    private final JobService jobService;
    private final UserRepository userRepository;

    public JobController(JobService jobService, UserRepository userRepository) {
        this.jobService = jobService;
        this.userRepository = userRepository;
    }

    @PostMapping("/analyze")
    public ResponseEntity<ApiResponse<JobDescriptionResponse>> analyze(
            @Valid @RequestBody JobDescriptionRequest request,
            Authentication authentication
    ) {
        String email = authentication.getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Authenticated user not found: " + email));


        JobDescriptionResponse response = jobService.analyzeJobDescription(request, user);
        return ResponseEntity.ok(ApiResponse.success(response));
    }
}
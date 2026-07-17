package com.skillproof.backend.repository.controller;

import com.skillproof.backend.common.dto.ApiResponse;
import com.skillproof.backend.repository.dto.RepositoryConnectRequest;
import com.skillproof.backend.repository.dto.RepositorySummaryResponse;
import com.skillproof.backend.repository.service.RepositoryService;
import com.skillproof.backend.user.entity.User;
import com.skillproof.backend.user.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/repository")
public class RepositoryController {

    private final RepositoryService repositoryService;
    private final UserRepository userRepository;

    public RepositoryController(RepositoryService repositoryService, UserRepository userRepository) {
        this.repositoryService = repositoryService;
        this.userRepository = userRepository;
    }

    @PostMapping("/connect")
    public ResponseEntity<ApiResponse<RepositorySummaryResponse>> connect(
            @Valid @RequestBody RepositoryConnectRequest request,
            Authentication authentication
    ) {
        String email = authentication.getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Authenticated user not found: " + email));

        RepositorySummaryResponse response = repositoryService.connectRepository(request.getRepoUrl(), user);
        return ResponseEntity.ok(ApiResponse.success(response));
    }
}
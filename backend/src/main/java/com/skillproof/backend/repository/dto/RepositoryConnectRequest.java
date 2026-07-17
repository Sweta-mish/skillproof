package com.skillproof.backend.repository.dto;

import jakarta.validation.constraints.NotBlank;

public class RepositoryConnectRequest {

    @NotBlank(message = "Repository URL is required")
    private String repoUrl;

    public String getRepoUrl() { return repoUrl; }
    public void setRepoUrl(String repoUrl) { this.repoUrl = repoUrl; }
}
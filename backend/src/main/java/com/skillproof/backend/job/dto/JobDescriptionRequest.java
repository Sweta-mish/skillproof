package com.skillproof.backend.job.dto;

import jakarta.validation.constraints.NotBlank;

public class JobDescriptionRequest {

    @NotBlank(message = "Job description text is required")
    private String rawText;

    public String getRawText() { return rawText; }
    public void setRawText(String rawText) { this.rawText = rawText; }
}
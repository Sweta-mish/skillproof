package com.skillproof.backend.resume.dto;

import java.util.List;

public class ResumeAnalysisResponse {

    private Long id;
    private List<ResumeClaimResponse> claims;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public List<ResumeClaimResponse> getClaims() { return claims; }
    public void setClaims(List<ResumeClaimResponse> claims) { this.claims = claims; }
}
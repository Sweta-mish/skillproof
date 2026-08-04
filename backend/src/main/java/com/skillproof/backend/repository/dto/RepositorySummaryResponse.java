package com.skillproof.backend.repository.dto;

import com.skillproof.backend.repository.entity.BuildTool;

import java.util.List;

public class RepositorySummaryResponse {

    private Long id;
    private String owner;
    private String repoName;
    private String defaultBranch;
    private BuildTool detectedBuildTool;
    private int filesAnalyzed;
    private List<String> filePaths;
    private List<RepositorySignalResponse> signals;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getOwner() { return owner; }
    public void setOwner(String owner) { this.owner = owner; }

    public String getRepoName() { return repoName; }
    public void setRepoName(String repoName) { this.repoName = repoName; }

    public String getDefaultBranch() { return defaultBranch; }
    public void setDefaultBranch(String defaultBranch) { this.defaultBranch = defaultBranch; }

    public BuildTool getDetectedBuildTool() { return detectedBuildTool; }
    public void setDetectedBuildTool(BuildTool detectedBuildTool) { this.detectedBuildTool = detectedBuildTool; }

    public int getFilesAnalyzed() { return filesAnalyzed; }
    public void setFilesAnalyzed(int filesAnalyzed) { this.filesAnalyzed = filesAnalyzed; }

    public List<String> getFilePaths() { return filePaths; }
    public void setFilePaths(List<String> filePaths) { this.filePaths = filePaths; }

    public List<RepositorySignalResponse> getSignals() { return signals; }
    public void setSignals(List<RepositorySignalResponse> signals) { this.signals = signals; }
}
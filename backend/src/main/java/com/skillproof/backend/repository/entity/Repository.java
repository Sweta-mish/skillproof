package com.skillproof.backend.repository.entity;

import com.skillproof.backend.user.entity.User;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "repositories")
public class Repository {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "repo_url", nullable = false)
    private String repoUrl;

    @Column(name = "owner", nullable = false)
    private String owner;

    @Column(name = "repo_name", nullable = false)
    private String repoName;

    @Column(name = "default_branch")
    private String defaultBranch;

    @Enumerated(EnumType.STRING)
    @Column(name = "detected_build_tool", nullable = false)
    private BuildTool detectedBuildTool;

    @Column(name = "connected_at", nullable = false, updatable = false)
    private LocalDateTime connectedAt;

    @OneToMany(mappedBy = "repository", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<RepositoryFile> files = new ArrayList<>();

    @OneToMany(mappedBy = "repository", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<RepositorySignal> signals = new ArrayList<>();

    @PrePersist
    protected void onCreate() {
        this.connectedAt = LocalDateTime.now();
    }

    public Repository() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public String getRepoUrl() { return repoUrl; }
    public void setRepoUrl(String repoUrl) { this.repoUrl = repoUrl; }

    public String getOwner() { return owner; }
    public void setOwner(String owner) { this.owner = owner; }

    public String getRepoName() { return repoName; }
    public void setRepoName(String repoName) { this.repoName = repoName; }

    public String getDefaultBranch() { return defaultBranch; }
    public void setDefaultBranch(String defaultBranch) { this.defaultBranch = defaultBranch; }

    public BuildTool getDetectedBuildTool() { return detectedBuildTool; }
    public void setDetectedBuildTool(BuildTool detectedBuildTool) { this.detectedBuildTool = detectedBuildTool; }

    public LocalDateTime getConnectedAt() { return connectedAt; }
    public void setConnectedAt(LocalDateTime connectedAt) { this.connectedAt = connectedAt; }

    public List<RepositoryFile> getFiles() { return files; }
    public void setFiles(List<RepositoryFile> files) { this.files = files; }

    public List<RepositorySignal> getSignals() { return signals; }
    public void setSignals(List<RepositorySignal> signals) { this.signals = signals; }
}
package com.skillproof.backend.repository.service;

import com.skillproof.backend.repository.entity.BuildTool;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RepositoryDetectionService {

    public BuildTool detectBuildTool(List<GitHubApiService.TreeEntry> treeEntries) {
        boolean hasPomXml = treeEntries.stream()
                .anyMatch(entry -> entry.path().equals("pom.xml"));

        if (hasPomXml) {
            return BuildTool.MAVEN;
        }

        boolean hasGradleBuild = treeEntries.stream()
                .anyMatch(entry -> entry.path().equals("build.gradle") || entry.path().equals("build.gradle.kts"));

        if (hasGradleBuild) {
            return BuildTool.GRADLE;
        }

        return BuildTool.UNKNOWN;
    }

    public List<String> selectRelevantFilePaths(List<GitHubApiService.TreeEntry> treeEntries, BuildTool buildTool) {
        return treeEntries.stream()
                .filter(entry -> entry.type().equals("blob"))
                .map(GitHubApiService.TreeEntry::path)
                .filter(path -> isRelevantFile(path, buildTool))
                .toList();
    }

    private boolean isRelevantFile(String path, BuildTool buildTool) {
        if (path.equals("pom.xml") || path.equals("build.gradle") || path.equals("build.gradle.kts")) {
            return true;
        }

        return path.endsWith(".java") && (path.contains("src/main/java") || path.contains("src/test/java"));
    }
}
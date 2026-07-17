package com.skillproof.backend.repository.service;

import org.springframework.stereotype.Component;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
public class GitHubUrlParser {

    private static final Pattern GITHUB_URL_PATTERN = Pattern.compile(
            "^https?://github\\.com/([A-Za-z0-9_.-]+)/([A-Za-z0-9_.-]+?)(?:\\.git)?/?$"
    );

    public record ParsedRepoUrl(String owner, String repoName) {}

    public ParsedRepoUrl parse(String url) {
        if (url == null || url.isBlank()) {
            throw new RepositoryConnectionException("Repository URL is required.");
        }

        Matcher matcher = GITHUB_URL_PATTERN.matcher(url.trim());

        if (!matcher.matches()) {
            throw new RepositoryConnectionException(
                    "That doesn't look like a valid GitHub repository URL. Expected format: https://github.com/owner/repo"
            );
        }

        String owner = matcher.group(1);
        String repoName = matcher.group(2);

        return new ParsedRepoUrl(owner, repoName);
    }
}
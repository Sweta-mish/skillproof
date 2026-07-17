package com.skillproof.backend.repository.service;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.HttpClientErrorException;

import java.util.Base64;
import java.util.List;

@Service
public class GitHubApiService {

    private final RestClient restClient;

    public GitHubApiService(@Value("${github.token}") String githubToken) {
        this.restClient = RestClient.builder()
                .baseUrl("https://api.github.com")
                .defaultHeader(HttpHeaders.AUTHORIZATION, "Bearer " + githubToken)
                .defaultHeader("Accept", "application/vnd.github+json")
                .defaultHeader("X-GitHub-Api-Version", "2022-11-28")
                .build();
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record RepoMetadata(String name, String full_name, String default_branch, boolean fork) {}

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record TreeEntry(String path, String type) {}

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record TreeResponse(List<TreeEntry> tree, boolean truncated) {}

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record FileContent(String content, String encoding) {}

    public RepoMetadata fetchRepoMetadata(String owner, String repoName) {
        try {
            return restClient.get()
                    .uri("/repos/{owner}/{repo}", owner, repoName)
                    .retrieve()
                    .body(RepoMetadata.class);
        } catch (HttpClientErrorException.NotFound e) {
            throw new RepositoryConnectionException("Repository not found. Make sure it's public and the URL is correct.");
        } catch (HttpClientErrorException.Forbidden e) {
            throw new RepositoryConnectionException("GitHub API rate limit exceeded. Please try again later.");
        }
    }

    public TreeResponse fetchFileTree(String owner, String repoName, String branch) {
        try {
            return restClient.get()
                    .uri("/repos/{owner}/{repo}/git/trees/{branch}?recursive=1", owner, repoName, branch)
                    .retrieve()
                    .body(TreeResponse.class);
        } catch (HttpClientErrorException.NotFound e) {
            throw new RepositoryConnectionException("Could not read the repository's file structure.");
        }
    }

    public String fetchFileContent(String owner, String repoName, String path) {
        try {
            FileContent file = restClient.get()
                    .uri("/repos/{owner}/{repo}/contents/{path}", owner, repoName, path)
                    .retrieve()
                    .body(FileContent.class);

            if (file == null || file.content() == null) {
                return null;
            }

            if ("base64".equals(file.encoding())) {
                String cleaned = file.content().replace("\n", "");
                return new String(Base64.getDecoder().decode(cleaned));
            }

            return file.content();

        } catch (HttpClientErrorException.NotFound e) {
            return null;
        }
    }
}
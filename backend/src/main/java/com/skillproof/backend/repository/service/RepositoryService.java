package com.skillproof.backend.repository.service;

import com.skillproof.backend.repository.dto.RepositorySummaryResponse;
import com.skillproof.backend.repository.entity.BuildTool;
import com.skillproof.backend.repository.entity.Repository;
import com.skillproof.backend.repository.entity.RepositoryFile;
import com.skillproof.backend.repository.repository.RepositoryFileRepository;
import com.skillproof.backend.repository.repository.RepositoryRepository;
import com.skillproof.backend.user.entity.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class RepositoryService {

    private final GitHubUrlParser gitHubUrlParser;
    private final GitHubApiService gitHubApiService;
    private final RepositoryDetectionService repositoryDetectionService;
    private final RepositoryRepository repositoryRepository;
    private final RepositoryFileRepository repositoryFileRepository;

    public RepositoryService(GitHubUrlParser gitHubUrlParser,
                             GitHubApiService gitHubApiService,
                             RepositoryDetectionService repositoryDetectionService,
                             RepositoryRepository repositoryRepository,
                             RepositoryFileRepository repositoryFileRepository) {
        this.gitHubUrlParser = gitHubUrlParser;
        this.gitHubApiService = gitHubApiService;
        this.repositoryDetectionService = repositoryDetectionService;
        this.repositoryRepository = repositoryRepository;
        this.repositoryFileRepository = repositoryFileRepository;
    }

    @Transactional
    public RepositorySummaryResponse connectRepository(String repoUrl, User user) {

        // Step 1: Parse and validate the URL
        GitHubUrlParser.ParsedRepoUrl parsed = gitHubUrlParser.parse(repoUrl);

        // Step 2: Fetch repo metadata from GitHub
        GitHubApiService.RepoMetadata metadata =
                gitHubApiService.fetchRepoMetadata(parsed.owner(), parsed.repoName());

        // Step 3: Fetch the file tree
        GitHubApiService.TreeResponse tree =
                gitHubApiService.fetchFileTree(parsed.owner(), parsed.repoName(), metadata.default_branch());

        // Step 4: Detect the build tool
        BuildTool buildTool = repositoryDetectionService.detectBuildTool(tree.tree());

        // Step 5: Save the Repository entity
        Repository repository = new Repository();
        repository.setUser(user);
        repository.setRepoUrl(repoUrl);
        repository.setOwner(parsed.owner());
        repository.setRepoName(parsed.repoName());
        repository.setDefaultBranch(metadata.default_branch());
        repository.setDetectedBuildTool(buildTool);
        repository = repositoryRepository.save(repository);

        // Step 6: Fetch and save the content of relevant files
        List<String> relevantPaths = repositoryDetectionService.selectRelevantFilePaths(tree.tree(), buildTool);
        List<String> savedPaths = new ArrayList<>();

        for (String path : relevantPaths) {
            String content = gitHubApiService.fetchFileContent(parsed.owner(), parsed.repoName(), path);

            if (content != null) {
                RepositoryFile file = new RepositoryFile();
                file.setRepository(repository);
                file.setPath(path);
                file.setContent(content);
                repositoryFileRepository.save(file);
                savedPaths.add(path);
            }
        }

        // Step 7: Build the response
        RepositorySummaryResponse response = new RepositorySummaryResponse();
        response.setId(repository.getId());
        response.setOwner(repository.getOwner());
        response.setRepoName(repository.getRepoName());
        response.setDefaultBranch(repository.getDefaultBranch());
        response.setDetectedBuildTool(buildTool);
        response.setFilesAnalyzed(savedPaths.size());
        response.setFilePaths(savedPaths);
        return response;
    }
}
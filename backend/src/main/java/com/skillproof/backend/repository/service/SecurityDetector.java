package com.skillproof.backend.repository.service;

import com.skillproof.backend.repository.entity.RepositoryFile;
import com.skillproof.backend.repository.entity.RepositorySignal;
import com.skillproof.backend.repository.entity.SignalCategory;
import com.skillproof.backend.repository.entity.SignalStrength;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class SecurityDetector {

    public List<RepositorySignal> detect(List<RepositoryFile> files) {
        List<RepositorySignal> signals = new ArrayList<>();

        RepositoryFile buildFile = findBuildFile(files);
        boolean hasSecurityDependency = buildFile != null
                && buildFile.getContent().contains("spring-boot-starter-security");

        RepositoryFile filterChainFile = findFileContaining(files, "SecurityFilterChain");
        boolean hasFilterChain = filterChainFile != null;

        RepositoryFile jwtFilterFile = findFileContaining(files, "OncePerRequestFilter");
        boolean hasJwtFilter = jwtFilterFile != null
                && (jwtFilterFile.getContent().contains("Jwt") || jwtFilterFile.getContent().contains("JWT"));

        boolean hasAuthorizationRules = files.stream().anyMatch(f ->
                f.getContent().contains(".hasRole(")
                        || f.getContent().contains(".hasAuthority(")
                        || f.getContent().contains("@PreAuthorize")
        );

        if (hasJwtFilter && hasFilterChain && hasAuthorizationRules) {
            signals.add(signal(SignalCategory.SECURITY, "JWT authentication with authorization rules",
                    SignalStrength.STRONG, jwtFilterFile.getPath()));
        } else if (hasFilterChain) {
            signals.add(signal(SignalCategory.SECURITY, "SecurityFilterChain configured",
                    SignalStrength.MEDIUM, filterChainFile.getPath()));
        } else if (hasSecurityDependency) {
            signals.add(signal(SignalCategory.SECURITY, "Spring Security dependency present",
                    SignalStrength.WEAK, buildFile.getPath()));
        }

        if (hasJwtFilter && !(hasFilterChain && hasAuthorizationRules)) {
            signals.add(signal(SignalCategory.SECURITY, "JWT filter present",
                    SignalStrength.MEDIUM, jwtFilterFile.getPath()));
        }

        return signals;
    }

    private RepositoryFile findBuildFile(List<RepositoryFile> files) {
        return files.stream()
                .filter(f -> f.getPath().equals("pom.xml") || f.getPath().equals("build.gradle"))
                .findFirst()
                .orElse(null);
    }

    private RepositoryFile findFileContaining(List<RepositoryFile> files, String needle) {
        return files.stream()
                .filter(f -> f.getContent() != null && f.getContent().contains(needle))
                .findFirst()
                .orElse(null);
    }

    private RepositorySignal signal(SignalCategory category, String name, SignalStrength strength, String path) {
        RepositorySignal signal = new RepositorySignal();
        signal.setCategory(category);
        signal.setSignalName(name);
        signal.setStrength(strength);
        signal.setFilePath(path);
        return signal;
    }
}
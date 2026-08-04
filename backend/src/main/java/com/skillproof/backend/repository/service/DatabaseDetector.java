package com.skillproof.backend.repository.service;

import com.skillproof.backend.repository.entity.RepositoryFile;
import com.skillproof.backend.repository.entity.RepositorySignal;
import com.skillproof.backend.repository.entity.SignalCategory;
import com.skillproof.backend.repository.entity.SignalStrength;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DatabaseDetector {

    public List<RepositorySignal> detect(List<RepositoryFile> files) {
        List<RepositorySignal> signals = new ArrayList<>();

        RepositoryFile buildFile = findBuildFile(files);
        boolean hasJpaDependency = buildFile != null
                && buildFile.getContent().contains("spring-boot-starter-data-jpa");

        List<RepositoryFile> entityFiles = files.stream()
                .filter(f -> f.getContent() != null && f.getContent().contains("@Entity"))
                .toList();

        boolean hasEntities = !entityFiles.isEmpty();

        boolean hasRelationships = entityFiles.stream().anyMatch(f ->
                f.getContent().contains("@ManyToOne")
                        || f.getContent().contains("@OneToMany")
                        || f.getContent().contains("@OneToOne")
                        || f.getContent().contains("@ManyToMany")
        );

        boolean hasCustomQueryMethods = files.stream().anyMatch(f ->
                f.getContent() != null
                        && f.getContent().contains("interface")
                        && f.getContent().contains("JpaRepository")
                        && (f.getContent().contains("findBy") || f.getContent().contains("@Query"))
        );

        RepositoryFile bestEntityFile = entityFiles.stream()
                .filter(f -> f.getContent().contains("@ManyToOne") || f.getContent().contains("@OneToMany"))
                .findFirst()
                .orElse(entityFiles.isEmpty() ? null : entityFiles.get(0));

        if (hasEntities && hasRelationships && hasCustomQueryMethods) {
            signals.add(signal(SignalCategory.DATABASE, "Entities with relationships and custom queries found",
                    SignalStrength.STRONG, bestEntityFile.getPath()));
        } else if (hasEntities) {
            signals.add(signal(SignalCategory.DATABASE, "JPA entities found",
                    SignalStrength.MEDIUM, entityFiles.get(0).getPath()));
        } else if (hasJpaDependency) {
            signals.add(signal(SignalCategory.DATABASE, "JPA dependency present",
                    SignalStrength.WEAK, buildFile.getPath()));
        }

        return signals;
    }

    private RepositoryFile findBuildFile(List<RepositoryFile> files) {
        return files.stream()
                .filter(f -> f.getPath().equals("pom.xml") || f.getPath().equals("build.gradle"))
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
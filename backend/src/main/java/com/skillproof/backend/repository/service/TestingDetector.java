package com.skillproof.backend.repository.service;

import com.skillproof.backend.repository.entity.RepositoryFile;
import com.skillproof.backend.repository.entity.RepositorySignal;
import com.skillproof.backend.repository.entity.SignalCategory;
import com.skillproof.backend.repository.entity.SignalStrength;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class TestingDetector {

    public List<RepositorySignal> detect(List<RepositoryFile> files) {
        List<RepositorySignal> signals = new ArrayList<>();

        RepositoryFile buildFile = findBuildFile(files);
        boolean hasJUnitDependency = buildFile != null
                && (buildFile.getContent().contains("junit") || buildFile.getContent().contains("spring-boot-starter-test"));
        boolean hasMockitoDependency = buildFile != null
                && buildFile.getContent().contains("mockito");

        List<RepositoryFile> testFiles = files.stream()
                .filter(f -> f.getPath().contains("src/test/java") && f.getPath().endsWith("Test.java"))
                .toList();

        boolean hasTestFiles = !testFiles.isEmpty();

        boolean hasAssertions = testFiles.stream().anyMatch(f ->
                f.getContent().contains("assertEquals")
                        || f.getContent().contains("assertTrue")
                        || f.getContent().contains("assertThat")
                        || f.getContent().contains("assertNotNull")
        );

        boolean hasMockUsage = testFiles.stream().anyMatch(f ->
                f.getContent().contains("@Mock")
                        || f.getContent().contains("Mockito.mock")
                        || f.getContent().contains("when(")
        );

        RepositoryFile strongestTestFile = testFiles.stream()
                .filter(f -> f.getContent().contains("@Mock") || f.getContent().contains("Mockito.mock"))
                .findFirst()
                .orElse(testFiles.isEmpty() ? null : testFiles.get(0));

        if (hasTestFiles && hasAssertions && hasMockUsage) {
            signals.add(signal(SignalCategory.TESTING, "Tests with assertions and mocking found",
                    SignalStrength.STRONG, strongestTestFile.getPath()));
        } else if (hasTestFiles && hasAssertions) {
            signals.add(signal(SignalCategory.TESTING, "Test files with assertions found",
                    SignalStrength.MEDIUM, strongestTestFile.getPath()));
        } else if (hasJUnitDependency || hasMockitoDependency) {
            signals.add(signal(SignalCategory.TESTING, "Testing dependency present",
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
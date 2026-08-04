package com.skillproof.backend.repository.service;

import com.skillproof.backend.repository.entity.RepositoryFile;
import com.skillproof.backend.repository.entity.RepositorySignal;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class RepositoryAnalyzer {

    private final SecurityDetector securityDetector;
    private final TestingDetector testingDetector;
    private final RestApiDetector restApiDetector;
    private final DatabaseDetector databaseDetector;

    public RepositoryAnalyzer(SecurityDetector securityDetector,
                              TestingDetector testingDetector,
                              RestApiDetector restApiDetector,
                              DatabaseDetector databaseDetector) {
        this.securityDetector = securityDetector;
        this.testingDetector = testingDetector;
        this.restApiDetector = restApiDetector;
        this.databaseDetector = databaseDetector;
    }

    public List<RepositorySignal> analyze(List<RepositoryFile> files) {
        List<RepositorySignal> allSignals = new ArrayList<>();

        allSignals.addAll(securityDetector.detect(files));
        allSignals.addAll(testingDetector.detect(files));
        allSignals.addAll(restApiDetector.detect(files));
        allSignals.addAll(databaseDetector.detect(files));

        return allSignals;
    }
}
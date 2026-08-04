package com.skillproof.backend.repository.service;

import com.skillproof.backend.repository.entity.RepositoryFile;
import com.skillproof.backend.repository.entity.RepositorySignal;
import com.skillproof.backend.repository.entity.SignalCategory;
import com.skillproof.backend.repository.entity.SignalStrength;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class RestApiDetector {

    public List<RepositorySignal> detect(List<RepositoryFile> files) {
        List<RepositorySignal> signals = new ArrayList<>();

        List<RepositoryFile> controllerFiles = files.stream()
                .filter(f -> f.getContent() != null && f.getContent().contains("@RestController"))
                .toList();

        if (controllerFiles.isEmpty()) {
            return signals;
        }

        boolean hasEndpointMappings = controllerFiles.stream().anyMatch(f ->
                f.getContent().contains("@GetMapping")
                        || f.getContent().contains("@PostMapping")
                        || f.getContent().contains("@PutMapping")
                        || f.getContent().contains("@DeleteMapping")
                        || f.getContent().contains("@RequestMapping")
        );

        boolean hasValidation = controllerFiles.stream().anyMatch(f ->
                f.getContent().contains("@Valid")
        );

        boolean hasStructuredResponse = controllerFiles.stream().anyMatch(f ->
                f.getContent().contains("ResponseEntity")
        );

        RepositoryFile bestFile = controllerFiles.stream()
                .filter(f -> f.getContent().contains("@Valid") && f.getContent().contains("ResponseEntity"))
                .findFirst()
                .orElse(controllerFiles.get(0));

        if (hasEndpointMappings && hasValidation && hasStructuredResponse) {
            signals.add(signal(SignalCategory.REST_API, "REST endpoints with validation and structured responses",
                    SignalStrength.STRONG, bestFile.getPath()));
        } else if (hasEndpointMappings) {
            signals.add(signal(SignalCategory.REST_API, "REST endpoint mappings found",
                    SignalStrength.MEDIUM, bestFile.getPath()));
        } else {
            signals.add(signal(SignalCategory.REST_API, "REST controller present",
                    SignalStrength.WEAK, controllerFiles.get(0).getPath()));
        }

        return signals;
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
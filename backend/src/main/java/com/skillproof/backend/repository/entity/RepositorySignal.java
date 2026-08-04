package com.skillproof.backend.repository.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "repository_signals")
public class RepositorySignal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "repository_id", nullable = false)
    private Repository repository;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SignalCategory category;

    @Column(name = "signal_name", nullable = false)
    private String signalName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SignalStrength strength;

    @Column(name = "file_path")
    private String filePath;

    public RepositorySignal() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Repository getRepository() { return repository; }
    public void setRepository(Repository repository) { this.repository = repository; }

    public SignalCategory getCategory() { return category; }
    public void setCategory(SignalCategory category) { this.category = category; }

    public String getSignalName() { return signalName; }
    public void setSignalName(String signalName) { this.signalName = signalName; }

    public SignalStrength getStrength() { return strength; }
    public void setStrength(SignalStrength strength) { this.strength = strength; }

    public String getFilePath() { return filePath; }
    public void setFilePath(String filePath) { this.filePath = filePath; }
}
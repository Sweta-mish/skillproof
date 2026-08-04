package com.skillproof.backend.repository.dto;

import com.skillproof.backend.repository.entity.SignalCategory;
import com.skillproof.backend.repository.entity.SignalStrength;

public class RepositorySignalResponse {

    private SignalCategory category;
    private String signalName;
    private SignalStrength strength;
    private String filePath;

    public SignalCategory getCategory() { return category; }
    public void setCategory(SignalCategory category) { this.category = category; }

    public String getSignalName() { return signalName; }
    public void setSignalName(String signalName) { this.signalName = signalName; }

    public SignalStrength getStrength() { return strength; }
    public void setStrength(SignalStrength strength) { this.strength = strength; }

    public String getFilePath() { return filePath; }
    public void setFilePath(String filePath) { this.filePath = filePath; }
}
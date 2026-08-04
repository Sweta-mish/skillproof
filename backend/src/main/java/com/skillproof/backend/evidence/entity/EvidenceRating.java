package com.skillproof.backend.evidence.entity;

public enum EvidenceRating {
    NO_EVIDENCE,      // not claimed on resume, no matching repo signal
    CLAIMED_ONLY,     // claimed on resume, no matching repo signal
    WEAK,             // repo signal exists at weak strength
    MEDIUM,           // repo signal exists at medium strength
    STRONG            // repo signal exists at strong strength
}
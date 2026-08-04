export type EvidenceRating = "STRONG" | "MEDIUM" | "WEAK" | "CLAIMED_ONLY" | "NO_EVIDENCE"
export type Importance = "CRITICAL" | "HIGH" | "MEDIUM" | "LOW"
export type ProficiencyLevel = "BASIC" | "INTERMEDIATE" | "ADVANCED"

export interface EvidenceAnalysisRequest {
    jobDescriptionId: number
    resumeId: number
    repositoryId: number
}

export interface SkillEvidenceResponse {
    skillName: string
    category: string
    importance: Importance
    requiredLevel: ProficiencyLevel
    mandatory: boolean
    claimed: boolean
    claimContext: string | null
    repositoryEvidenceFound: boolean
    repositorySignalName: string | null
    repositoryFilePath: string | null
    rating: EvidenceRating
    explanation: string
}

export interface EvidenceReportResponse {
    id: number
    jobDescriptionId: number
    resumeId: number
    repositoryId: number
    createdAt: string
    skillEvidences: SkillEvidenceResponse[]
}
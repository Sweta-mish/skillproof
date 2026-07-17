export type EvidenceStatus =
    | "CLAIMED"
    | "EVIDENCE_FOUND"
    | "PARTIALLY_VERIFIED"
    | "STRONGLY_VERIFIED"
    | "UNVERIFIED"
    | "EVIDENCE_MISSING"

export interface ResumeClaim {
    skillName: string
    category: string | null
    context: string | null
    evidenceStatus: EvidenceStatus
}

export interface ResumeAnalysisResponse {
    id: number
    claims: ResumeClaim[]
}
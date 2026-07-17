export type Importance = "CRITICAL" | "HIGH" | "MEDIUM" | "LOW"
export type ProficiencyLevel = "BASIC" | "INTERMEDIATE" | "ADVANCED"

export interface SkillRequirement {
    skillName: string
    category: string | null
    importance: Importance
    requiredLevel: ProficiencyLevel
    mandatory: boolean
    explicitExperience: string | null
}

export interface JobDescriptionResponse {
    id: number
    targetRole: string | null
    skills: SkillRequirement[]
}

export interface JobDescriptionRequest {
    rawText: string
}
export type ExperienceLevel =
    | "STUDENT"
    | "ENTRY_LEVEL"
    | "ONE_TO_THREE_YEARS"
    | "THREE_TO_FIVE_YEARS"
    | "FIVE_PLUS_YEARS"

export interface CandidateProfile {
    name: string
    currentEducation: string | null
    graduationYear: number | null
    preferredRole: string | null
    experienceLevel: ExperienceLevel | null
}

export interface CandidateProfileRequest {
    name: string
    currentEducation: string | null
    graduationYear: number | null
    preferredRole: string | null
    experienceLevel: ExperienceLevel | null
}
export type BuildTool = "MAVEN" | "GRADLE" | "UNKNOWN"
export type SignalCategory = "PROJECT_CONFIG" | "REST_API" | "DATABASE" | "SECURITY" | "TESTING"
export type SignalStrength = "WEAK" | "MEDIUM" | "STRONG"

export interface RepositorySignal {
    category: SignalCategory
    signalName: string
    strength: SignalStrength
    filePath: string
}

export interface RepositoryConnectRequest {
    repoUrl: string
}

export interface RepositorySummaryResponse {
    id: number
    owner: string
    repoName: string
    defaultBranch: string
    detectedBuildTool: BuildTool
    filesAnalyzed: number
    filePaths: string[]
    signals: RepositorySignal[]
}
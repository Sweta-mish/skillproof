import { apiPostFile } from "./client"
import type { ApiResponse } from "../types/ApiResponse"
import type { ResumeAnalysisResponse } from "../types/resume"

function unwrap<T>(res: ApiResponse<T>): T {
    if (!res.success || res.data === null) {
        throw new Error(res.error?.message || "Request failed")
    }
    return res.data
}

export async function analyzeResume(file: File): Promise<ResumeAnalysisResponse> {
    const res = await apiPostFile<ApiResponse<ResumeAnalysisResponse>>("/resume/analyze", file, true)
    return unwrap(res)
}
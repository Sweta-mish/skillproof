import { apiPost } from "./client"
import type { EvidenceAnalysisRequest, EvidenceReportResponse } from "../types/evidence"

interface ApiResponse<T> {
    success: boolean
    data: T
    error: string | null
}

export async function analyzeEvidence(
    request: EvidenceAnalysisRequest
): Promise<EvidenceReportResponse> {
    const response = await apiPost<ApiResponse<EvidenceReportResponse>>(
        "/evidence/analyze",
        request,
        true
    )
    return response.data
}
import { apiPost } from "./client"
import type { ApiResponse } from "../types/ApiResponse"
import type { JobDescriptionRequest, JobDescriptionResponse } from "../types/job"

function unwrap<T>(res: ApiResponse<T>): T {
    if (!res.success || res.data === null) {
        throw new Error(res.error?.message || "Request failed")
    }
    return res.data
}

export async function analyzeJobDescription(
    payload: JobDescriptionRequest
): Promise<JobDescriptionResponse> {
    const res = await apiPost<ApiResponse<JobDescriptionResponse>>("/job/analyze", payload, true)
    return unwrap(res)
}
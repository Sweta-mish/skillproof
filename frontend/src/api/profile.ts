import { apiGet, apiPut } from "./client"
import type { ApiResponse } from "../types/ApiResponse"
import type { CandidateProfile, CandidateProfileRequest } from "../types/profile"

function unwrap<T>(res: ApiResponse<T>): T {
    if (!res.success || res.data === null) {
        throw new Error(res.error?.message || "Request failed")
    }
    return res.data
}

export async function getProfile(): Promise<CandidateProfile> {
    const res = await apiGet<ApiResponse<CandidateProfile>>("/user/profile", true)
    return unwrap(res)
}

export async function updateProfile(payload: CandidateProfileRequest): Promise<CandidateProfile> {
    const res = await apiPut<ApiResponse<CandidateProfile>>("/user/profile", payload, true)
    return unwrap(res)
}
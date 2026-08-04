import { apiPost } from "./client"
import type { ApiResponse } from "../types/ApiResponse"
import type { RepositoryConnectRequest, RepositorySummaryResponse } from "../types/repository"

function unwrap<T>(res: ApiResponse<T>): T {
    if (!res.success || res.data === null) {
        throw new Error(res.error?.message || "Request failed")
    }
    return res.data
}

export async function connectRepository(payload: RepositoryConnectRequest): Promise<RepositorySummaryResponse> {
    const res = await apiPost<ApiResponse<RepositorySummaryResponse>>("/repository/connect", payload, true)
    return unwrap(res)
}
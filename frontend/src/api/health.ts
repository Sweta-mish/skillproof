import { apiGet } from "./client"
import type { ApiResponse } from "../types/ApiResponse"

export interface HealthData {
    status: string
    database: string
}

export async function fetchHealth(): Promise<ApiResponse<HealthData>> {
    return apiGet<ApiResponse<HealthData>>("/health")
}
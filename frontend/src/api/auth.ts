import { apiGet, apiPost } from "./client"
import type { ApiResponse } from "../types/ApiResponse"
import type { AuthData, LoginPayload, RegisterPayload, User } from "../types/auth"

function unwrap<T>(res: ApiResponse<T>): T {
    if (res.data === null || res.data === undefined) {
        throw new Error("Request succeeded but no data was returned")
    }
    return res.data
}

export async function login(payload: LoginPayload): Promise<AuthData> {
    const res = await apiPost<ApiResponse<AuthData>>("/auth/login", payload)
    return unwrap(res)
}

export async function register(payload: RegisterPayload): Promise<AuthData> {
    const res = await apiPost<ApiResponse<AuthData>>("/auth/register", payload)
    return unwrap(res)
}

export async function fetchCurrentUser(): Promise<User> {
    const res = await apiGet<ApiResponse<User>>("/auth/me", true)
    return unwrap(res)
}
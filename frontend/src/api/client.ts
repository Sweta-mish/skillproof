const BASE_URL = "http://localhost:8080"

function getAuthHeaders(): HeadersInit {
    const token = localStorage.getItem("skillproof_token")
    return token ? { Authorization: `Bearer ${token}` } : {}
}

async function extractErrorMessage(response: Response, fallback: string): Promise<string> {
    try {
        const data = await response.json()
        return data?.error?.message || data?.message || fallback
    } catch {
        return fallback
    }
}

export async function apiGet<T>(path: string, auth = false): Promise<T> {
    const response = await fetch(`${BASE_URL}${path}`, {
        headers: auth ? getAuthHeaders() : undefined,
    })

    if (!response.ok) {
        throw new Error(await extractErrorMessage(response, `Request failed with status ${response.status}`))
    }

    return response.json()
}

export async function apiPost<T>(path: string, body: unknown, auth = false): Promise<T> {
    const response = await fetch(`${BASE_URL}${path}`, {
        method: "POST",
        headers: {
            "Content-Type": "application/json",
            ...(auth ? getAuthHeaders() : {}),
        },
        body: JSON.stringify(body),
    })

    if (!response.ok) {
        throw new Error(await extractErrorMessage(response, `Request failed with status ${response.status}`))
    }

    return response.json()
}

export async function apiPut<T>(path: string, body: unknown, auth = false): Promise<T> {
    const response = await fetch(`${BASE_URL}${path}`, {
        method: "PUT",
        headers: {
            "Content-Type": "application/json",
            ...(auth ? getAuthHeaders() : {}),
        },
        body: JSON.stringify(body),
    })

    if (!response.ok) {
        throw new Error(await extractErrorMessage(response, `Request failed with status ${response.status}`))
    }

    return response.json()
}

export async function apiPostFile<T>(path: string, file: File, auth = false): Promise<T> {
    const formData = new FormData()
    formData.append("file", file)

    const response = await fetch(`${BASE_URL}${path}`, {
        method: "POST",
        headers: auth ? getAuthHeaders() : undefined,
        body: formData,
    })

    if (!response.ok) {
        throw new Error(await extractErrorMessage(response, `Request failed with status ${response.status}`))
    }

    return response.json()
}
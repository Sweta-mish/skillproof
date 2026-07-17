export interface User {
    email: string
    role: string
}

export interface AuthData {
    token: string
    email: string
    role: string
}

export interface LoginPayload {
    email: string
    password: string
}

export interface RegisterPayload {
    name: string
    email: string
    password: string
}
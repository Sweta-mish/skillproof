import { createContext, useContext, useEffect, useState } from "react"
import type { ReactNode } from "react"
import { login as apiLogin, register as apiRegister, fetchCurrentUser } from "../api/auth"
import type { User, LoginPayload, RegisterPayload } from "../types/auth"

const TOKEN_KEY = "skillproof_token"

interface AuthContextValue {
    user: User | null
    isLoading: boolean
    login: (payload: LoginPayload) => Promise<void>
    register: (payload: RegisterPayload) => Promise<void>
    logout: () => void
}

const AuthContext = createContext<AuthContextValue | undefined>(undefined)

export function AuthProvider({ children }: { children: ReactNode }) {
    const [user, setUser] = useState<User | null>(null)
    const [isLoading, setIsLoading] = useState(true)

    useEffect(() => {
        async function restoreSession() {
            const token = localStorage.getItem(TOKEN_KEY)
            if (!token) {
                setIsLoading(false)
                return
            }
            try {
                const currentUser = await fetchCurrentUser()
                setUser(currentUser)
            } catch {
                localStorage.removeItem(TOKEN_KEY)
            } finally {
                setIsLoading(false)
            }
        }
        void restoreSession()
    }, [])

    async function login(payload: LoginPayload) {
        const data = await apiLogin(payload)
        localStorage.setItem(TOKEN_KEY, data.token)
        setUser({ email: data.email, role: data.role })
    }

    async function register(payload: RegisterPayload) {
        const data = await apiRegister(payload)
        localStorage.setItem(TOKEN_KEY, data.token)
        setUser({ email: data.email, role: data.role })
    }

    function logout() {
        localStorage.removeItem(TOKEN_KEY)
        setUser(null)
    }

    return (
        <AuthContext.Provider value={{ user, isLoading, login, register, logout }}>
            {children}
        </AuthContext.Provider>
    )
}

export function useAuth(): AuthContextValue {
    const ctx = useContext(AuthContext)
    if (!ctx) throw new Error("useAuth must be used within an AuthProvider")
    return ctx
}
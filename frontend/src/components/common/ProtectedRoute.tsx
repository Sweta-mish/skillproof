import { Navigate, useLocation } from "react-router-dom"
import type { ReactNode } from "react"
import { useAuth } from "../../context/AuthContext"
import { Spinner } from "./Spinner"

export function ProtectedRoute({ children }: { children: ReactNode }) {
    const { user, isLoading } = useAuth()
    const location = useLocation()

    if (isLoading) {
        return (
            <div className="min-h-screen bg-paper flex items-center justify-center">
                <Spinner label="Checking your session…" />
            </div>
        )
    }

    if (!user) {
        return <Navigate to="/login" state={{ from: location }} replace />
    }

    return <>{children}</>
}
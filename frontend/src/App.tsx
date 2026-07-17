import { Routes, Route, Navigate } from "react-router-dom"
import HealthCheckPage from "./pages/HealthCheckPage"
import LoginPage from "./pages/LoginPage"
import RegisterPage from "./pages/RegisterPage"
import DashboardPage from "./pages/DashboardPage"
import JobAnalysisPage from "./pages/JobAnalysisPage"
import LandingPage from "./pages/LandingPage"
import { ProtectedRoute } from "./components/common/ProtectedRoute"
import { useAuth } from "./context/AuthContext"
import ResumeAnalysisPage from "./pages/ResumeAnalysisPage"

function HomeRoute() {
    const { user, isLoading } = useAuth()

    if (isLoading) {
        return <div>Loading...</div>
    }

    if (user) {
        return <Navigate to="/dashboard" replace />
    }

    return <LandingPage />
}

function App() {
    return (
        <Routes>
            <Route path="/" element={<HomeRoute />} />
            <Route path="/health" element={<HealthCheckPage />} />
            <Route path="/login" element={<LoginPage />} />
            <Route path="/register" element={<RegisterPage />} />
            <Route
                path="/dashboard"
                element={
                    <ProtectedRoute>
                        <DashboardPage />
                    </ProtectedRoute>
                }
            />
            <Route
                path="/analyze"
                element={
                    <ProtectedRoute>
                        <JobAnalysisPage />
                    </ProtectedRoute>
                }
            />
            <Route
                path="/resume"
                element={
                    <ProtectedRoute>
                        <ResumeAnalysisPage />
                    </ProtectedRoute>
                }
            />
            <Route path="*" element={<Navigate to="/dashboard" replace />} />
        </Routes>
    )
}

export default App
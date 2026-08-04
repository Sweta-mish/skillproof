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
import RepositoryAnalysisPage from "./pages/RepositoryAnalysisPage"
import NotFoundPage from "./pages/NotFoundPage"
import { Spinner } from "./components/common/Spinner"
import EvidenceReportPage from "./pages/EvidenceReportPage"


function HomeRoute() {
    const { user, isLoading } = useAuth()

    if (isLoading) {
        return (
            <div className="min-h-screen bg-paper flex items-center justify-center">
                <Spinner />
            </div>
        )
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
            <Route
                path="/repository"
                element={
                    <ProtectedRoute>
                        <RepositoryAnalysisPage />
                    </ProtectedRoute>
                }
            />
            <Route
                path="/evidence"
                element={
                    <ProtectedRoute>
                        <EvidenceReportPage />
                    </ProtectedRoute>
                }
            />
            <Route path="*" element={<NotFoundPage />} />
        </Routes>


    )
}

export default App
import { useNavigate, useLocation } from "react-router-dom"
import { useAuth } from "../../context/AuthContext"


const NAV_LINKS = [
    { label: "Dashboard", path: "/dashboard" },
    { label: "Analyze a Job", path: "/analyze" },
    { label: "Upload Resume", path: "/resume" },
    { label: "Connect Repository", path: "/repository" },
    { label: "Evidence Report", path: "/evidence" },
]

export function AppHeader() {
    const { user, logout } = useAuth()
    const navigate = useNavigate()
    const location = useLocation()

    function handleLogout() {
        logout()
        navigate("/login")
    }

    return (
        <header className="sticky top-0 z-20 bg-white border-b border-line">
            <div className="max-w-6xl mx-auto px-6 flex items-center justify-between h-16">
                <div className="flex items-center gap-8">
                    <span
                        className="font-display font-semibold text-lg tracking-tight text-ink cursor-pointer"
                        onClick={() => navigate("/dashboard")}
                    >
                        SkillProof
                    </span>
                    <nav className="hidden sm:flex items-center gap-1">
                        {NAV_LINKS.map((link) => {
                            const isActive = location.pathname === link.path
                            return (
                                <button
                                    key={link.path}
                                    onClick={() => navigate(link.path)}
                                    className={`px-3 py-1.5 rounded-md text-sm font-medium whitespace-nowrap transition-colors ${
                                        isActive
                                            ? "bg-signal/10 text-signal"
                                            : "text-ink/60 hover:text-ink hover:bg-ink/5"
                                    }`}
                                >
                                    {link.label}
                                </button>
                            )
                        })}
                    </nav>
                </div>

                <div className="flex items-center gap-4">
                    <span className="hidden sm:inline text-sm text-ink/50 font-mono">
                        {user?.email}
                    </span>
                    <button
                        onClick={handleLogout}
                        className="text-sm font-medium text-ink/70 hover:text-ink border border-line rounded-md px-3 py-1.5 transition-colors"
                    >
                        Log out
                    </button>
                </div>
            </div>
        </header>
    )
}
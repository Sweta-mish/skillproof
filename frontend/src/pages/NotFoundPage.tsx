import { useNavigate } from "react-router-dom"

export default function NotFoundPage() {
    const navigate = useNavigate()

    return (
        <div className="min-h-screen bg-paper flex items-center justify-center px-6">
            <div className="text-center max-w-sm">
                <div className="font-mono text-xs uppercase tracking-widest text-signal border border-signal/30 rounded-full px-3 py-1 inline-block mb-6">
                    404
                </div>
                <h1 className="font-display text-2xl font-semibold text-ink mb-2">
                    No evidence found here
                </h1>
                <p className="text-sm text-ink/50 mb-8">
                    This page doesn't exist, or the link is out of date.
                </p>
                <button
                    onClick={() => navigate("/dashboard")}
                    className="bg-ink text-paper font-medium text-sm px-5 py-2.5 rounded-md hover:bg-ink/90 transition-colors"
                >
                    Back to dashboard
                </button>
            </div>
        </div>
    )
}
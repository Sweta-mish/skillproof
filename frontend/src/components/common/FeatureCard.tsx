import { useNavigate } from "react-router-dom"
import type { ReactNode } from "react"

interface FeatureCardProps {
    icon: ReactNode
    title: string
    description: string
    ctaLabel: string
    path: string
    accent?: "signal" | "evidence"
}

export function FeatureCard({ icon, title, description, ctaLabel, path, accent = "signal" }: FeatureCardProps) {
    const navigate = useNavigate()

    const accentColor = accent === "signal" ? "text-signal" : "text-evidence"
    const accentBg = accent === "signal" ? "bg-signal/10" : "bg-evidence/10"

    return (
        <button
            onClick={() => navigate(path)}
            className="group text-left bg-white border border-line rounded-xl p-5 hover:border-ink/20 hover:shadow-sm transition-all"
        >
            <div className={`w-9 h-9 rounded-lg ${accentBg} ${accentColor} flex items-center justify-center mb-4`}>
                {icon}
            </div>
            <h3 className="font-display font-semibold text-ink mb-1">{title}</h3>
            <p className="text-sm text-ink/50 mb-4 leading-relaxed">{description}</p>
            <span className={`inline-flex items-center gap-1 text-sm font-medium ${accentColor} group-hover:gap-2 transition-all`}>
                {ctaLabel}
                <span aria-hidden="true">→</span>
            </span>
        </button>
    )
}
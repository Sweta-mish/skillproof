import type { ReactNode } from "react"
import { useNavigate } from "react-router-dom"

const CHECKMARKS = [
    { top: "10%", left: "10%", size: 14, rotate: -15, opacity: 0.22 },
    { top: "80%", left: "88%", size: 18, rotate: 12, opacity: 0.2 },
    { top: "65%", left: "8%", size: 12, rotate: 20, opacity: 0.24 },
    { top: "18%", left: "85%", size: 16, rotate: -10, opacity: 0.2 },
    { top: "45%", left: "94%", size: 12, rotate: 8, opacity: 0.18 },
    { top: "88%", left: "20%", size: 14, rotate: -22, opacity: 0.2 },
]

function ScatteredMarks() {
    return (
        <div className="absolute inset-0 overflow-hidden pointer-events-none">
            {CHECKMARKS.map((mark, i) => (
                <svg
                    key={i}
                    viewBox="0 0 24 24"
                    style={{
                        position: "absolute",
                        top: mark.top,
                        left: mark.left,
                        width: mark.size,
                        height: mark.size,
                        transform: `rotate(${mark.rotate}deg)`,
                        opacity: mark.opacity,
                    }}
                    fill="none"
                    stroke="#4F46E5"
                    strokeWidth="2.5"
                    strokeLinecap="round"
                    strokeLinejoin="round"
                >
                    <polyline points="4 12 10 18 20 6" />
                </svg>
            ))}
        </div>
    )
}

export function AuthLayout({ title, subtitle, children }: { title: string; subtitle: string; children: ReactNode }) {
    const navigate = useNavigate()

    return (
        <div className="relative min-h-screen bg-paper flex items-center justify-center px-6 overflow-hidden">
            <ScatteredMarks />

            <div className="relative z-10 w-full max-w-sm">
                <div className="text-center mb-8">
                    <span
                        className="font-display font-semibold text-lg tracking-tight text-ink cursor-pointer"
                        onClick={() => navigate("/")}
                    >
                        SkillProof
                    </span>
                </div>

                <div className="bg-white border border-line rounded-xl p-8 shadow-sm">
                    <h1 className="font-display text-xl font-semibold text-ink mb-1">{title}</h1>
                    <p className="text-sm text-ink/50 mb-6">{subtitle}</p>
                    {children}
                </div>
            </div>
        </div>
    )
}
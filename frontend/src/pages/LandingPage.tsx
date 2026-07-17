import { useNavigate } from "react-router-dom"
import { SkillStamp } from "../components/common/SkillStamp"

const CHECKMARKS = [
    { top: "12%", left: "8%", size: 16, rotate: -15, opacity: 0.3 },
    { top: "22%", left: "88%", size: 20, rotate: 10, opacity: 0.25 },
    { top: "68%", left: "6%", size: 18, rotate: 20, opacity: 0.28 },
    { top: "78%", left: "92%", size: 16, rotate: -8, opacity: 0.32 },
    { top: "8%", left: "45%", size: 14, rotate: 5, opacity: 0.22 },
    { top: "35%", left: "15%", size: 12, rotate: -25, opacity: 0.25 },
    { top: "50%", left: "94%", size: 18, rotate: 12, opacity: 0.25 },
    { top: "85%", left: "35%", size: 14, rotate: -10, opacity: 0.3 },
    { top: "15%", left: "70%", size: 12, rotate: 22, opacity: 0.22 },
    { top: "62%", left: "80%", size: 16, rotate: -18, opacity: 0.26 },
    { top: "40%", left: "3%", size: 20, rotate: 8, opacity: 0.18 },
    { top: "90%", left: "60%", size: 12, rotate: -5, opacity: 0.28 },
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

function EvidenceRow({
                         name,
                         level,
                         stamp,
                     }: {
    name: string
    level: string
    stamp: React.ReactNode
}) {
    return (
        <div className="flex items-center justify-between py-3 px-4 border-b border-line last:border-b-0">
            <div className="flex items-baseline gap-3">
                <span className="font-mono text-sm text-ink">{name}</span>
                <span className="font-mono text-xs text-ink/40">{level}</span>
            </div>
            {stamp}
        </div>
    )
}

export default function LandingPage() {
    const navigate = useNavigate()

    return (
        <div className="relative min-h-screen bg-paper overflow-hidden">
            <ScatteredMarks />

            <div
                className="absolute top-[-10%] left-1/2 -translate-x-1/2 w-[600px] h-[400px] rounded-full pointer-events-none"
                style={{
                    background:
                        "radial-gradient(ellipse at center, rgba(79,70,229,0.08) 0%, transparent 70%)",
                }}
            />

            <header className="relative z-10 flex items-center justify-between px-8 py-6 max-w-6xl mx-auto">
                <span className="font-display font-semibold text-lg tracking-tight text-ink">
                    SkillProof
                </span>
                <button
                    onClick={() => navigate("/login")}
                    className="text-sm text-ink/70 hover:text-ink transition-colors"
                >
                    Log in
                </button>
            </header>

            <main className="relative z-10 flex flex-col items-center text-center px-6 pt-20 pb-32 max-w-4xl mx-auto">
                <span className="animate-fade-in-up font-mono text-xs uppercase tracking-widest text-signal border border-signal/30 rounded-full px-3 py-1 mb-8">
                    Built for Java Backend roles
                </span>

                <h1
                    className="animate-fade-in-up font-display font-semibold text-5xl sm:text-6xl leading-[1.05] tracking-tight text-ink mb-6"
                    style={{ animationDelay: "0.08s" }}
                >
                    Turn job requirements into skills you{" "}
                    <span className="relative inline-block">
        can prove
        <svg
            className="absolute left-0 -bottom-1 w-full"
            height="8"
            viewBox="0 0 200 8"
            preserveAspectRatio="none"
        >
            <path
                d="M2 6 Q 50 2, 100 5 T 198 4"
                stroke="#4F46E5"
                strokeWidth="3"
                fill="none"
                strokeLinecap="round"
            />
        </svg>
    </span>
                </h1>

                <p
                    className="animate-fade-in-up text-lg text-ink/60 max-w-xl mb-10"
                    style={{ animationDelay: "0.16s" }}
                >
                    SkillProof reads a job description, checks it against your resume and
                    real code, and shows you exactly what's missing — before a recruiter does.
                </p>

                <div
                    className="animate-fade-in-up flex flex-col sm:flex-row items-center gap-3 mb-16"
                    style={{ animationDelay: "0.24s" }}
                >
                    <button
                        onClick={() => navigate("/register")}
                        className="bg-ink text-paper font-medium px-6 py-3 rounded-lg hover:bg-ink/90 transition-colors w-full sm:w-auto"
                    >
                        Get started
                    </button>
                    <button
                        onClick={() => navigate("/login")}
                        className="border border-line text-ink font-medium px-6 py-3 rounded-lg hover:bg-white transition-colors w-full sm:w-auto"
                    >
                        Log in
                    </button>
                </div>

                <div
                    className="animate-fade-in-up w-full max-w-md"
                    style={{ animationDelay: "0.32s" }}
                >
                    <p className="font-mono text-[11px] uppercase tracking-widest text-ink/35 mb-3 text-left">
                        Sample evidence report
                    </p>
                    <div className="bg-white border border-line rounded-lg overflow-hidden text-left shadow-sm">
                        <EvidenceRow
                            name="Java"
                            level="Advanced"
                            stamp={<SkillStamp variant="critical" label="Critical" />}
                        />
                        <EvidenceRow
                            name="Spring Boot"
                            level="Advanced"
                            stamp={<SkillStamp variant="critical" label="Critical" />}
                        />
                        <EvidenceRow
                            name="Docker"
                            level="—"
                            stamp={<SkillStamp variant="missing" label="No evidence" />}
                        />
                    </div>
                </div>

                <div
                    className="animate-fade-in-up flex items-center gap-2 font-mono text-xs text-ink/40 tracking-tight mt-10"
                    style={{ animationDelay: "0.4s" }}
                >
                    <span>Job description</span>
                    <span className="text-signal">→</span>
                    <span>extracted skills</span>
                    <span className="text-signal">→</span>
                    <span>evidence</span>
                    <span className="text-signal">→</span>
                    <span>proof</span>
                </div>
            </main>
        </div>
    )
}
import { useState } from "react"
import type { FormEvent } from "react"
import { analyzeJobDescription } from "../api/job"
import type { JobDescriptionResponse, ProficiencyLevel } from "../types/job"
import { AppHeader } from "../components/common/AppHeader"
import { SkillStamp, importanceToVariant } from "../components/common/SkillStamp"

const LEVEL_LABELS: Record<ProficiencyLevel, string> = {
    BASIC: "Basic",
    INTERMEDIATE: "Intermediate",
    ADVANCED: "Advanced",
}

function StatBox({ label, value }: { label: string; value: number }) {
    return (
        <div className="border border-line rounded-lg px-4 py-3 bg-white">
            <div className="font-display text-2xl font-semibold text-ink">{value}</div>
            <div className="font-mono text-[11px] uppercase tracking-wider text-ink/45 mt-0.5">
                {label}
            </div>
        </div>
    )
}

export default function JobAnalysisPage() {
    const [rawText, setRawText] = useState("")
    const [result, setResult] = useState<JobDescriptionResponse | null>(null)
    const [isLoading, setIsLoading] = useState(false)
    const [error, setError] = useState<string | null>(null)

    async function handleSubmit(e: FormEvent) {
        e.preventDefault()
        setError(null)
        setResult(null)
        setIsLoading(true)
        try {
            const data = await analyzeJobDescription({ rawText })
            setResult(data)
        } catch (err) {
            setError(err instanceof Error ? err.message : "Failed to analyze job description")
        } finally {
            setIsLoading(false)
        }
    }

    const criticalCount = result?.skills.filter((s) => s.importance === "CRITICAL").length ?? 0
    const mandatoryCount = result?.skills.filter((s) => s.mandatory).length ?? 0

    return (
        <div className="min-h-screen bg-paper">
            <AppHeader />

            <main className="max-w-5xl mx-auto px-6 py-10">
                <div className="mb-8">
                    <h1 className="font-display text-2xl font-semibold text-ink mb-1">
                        Analyze a job description
                    </h1>
                    <p className="text-sm text-ink/50">
                        Paste a job posting to extract required skills, importance, and level.
                    </p>
                </div>

                <div className="bg-white rounded-xl border border-line p-6 mb-8">
                    <form onSubmit={handleSubmit}>
                        {error && (
                            <div className="mb-4 text-sm text-red-700 bg-red-50 border border-red-200 rounded-md px-3 py-2">
                                {error}
                            </div>
                        )}

                        <label className="block mb-4">
                            <span className="block text-xs font-mono uppercase tracking-wider text-ink/50 mb-2">
                                Job description
                            </span>
                            <textarea
                                required
                                rows={8}
                                value={rawText}
                                onChange={(e) => setRawText(e.target.value)}
                                placeholder="Paste the full job description here..."
                                className="w-full border border-line rounded-md px-3 py-2.5 text-sm text-ink placeholder:text-ink/30 focus:outline-none focus:ring-2 focus:ring-signal/40 focus:border-signal transition-colors"
                            />
                        </label>

                        <button
                            type="submit"
                            disabled={isLoading || rawText.trim().length === 0}
                            className="bg-ink text-paper font-medium text-sm px-5 py-2.5 rounded-md hover:bg-ink/90 disabled:opacity-40 disabled:cursor-not-allowed transition-colors"
                        >
                            {isLoading ? "Analyzing…" : "Analyze"}
                        </button>
                    </form>
                </div>

                {result && (
                    <>
                        <div className="grid grid-cols-3 gap-4 mb-6">
                            <StatBox label="Skills detected" value={result.skills.length} />
                            <StatBox label="Critical" value={criticalCount} />
                            <StatBox label="Mandatory" value={mandatoryCount} />
                        </div>

                        <div className="bg-white rounded-xl border border-line overflow-hidden">
                            <div className="px-6 py-4 border-b border-line flex items-center justify-between">
                                <div>
                                    <h2 className="font-display font-semibold text-ink">
                                        {result.targetRole || "Detected role"}
                                    </h2>
                                    <p className="text-xs text-ink/45 font-mono mt-0.5">
                                        skill requirement extraction
                                    </p>
                                </div>
                            </div>

                            <table className="w-full text-sm">
                                <thead>
                                <tr className="text-left border-b border-line bg-paper/60">
                                    <th className="py-2.5 px-6 font-mono text-[11px] uppercase tracking-wider text-ink/45 font-medium">
                                        Skill
                                    </th>
                                    <th className="py-2.5 px-6 font-mono text-[11px] uppercase tracking-wider text-ink/45 font-medium">
                                        Importance
                                    </th>
                                    <th className="py-2.5 px-6 font-mono text-[11px] uppercase tracking-wider text-ink/45 font-medium">
                                        Level
                                    </th>
                                    <th className="py-2.5 px-6 font-mono text-[11px] uppercase tracking-wider text-ink/45 font-medium">
                                        Type
                                    </th>
                                </tr>
                                </thead>
                                <tbody>
                                {result.skills.map((skill) => (
                                    <tr
                                        key={skill.skillName}
                                        className="border-b border-line last:border-b-0 hover:bg-paper/40 transition-colors"
                                    >
                                        <td className="py-3 px-6 font-mono text-ink font-medium">
                                            {skill.skillName}
                                        </td>
                                        <td className="py-3 px-6">
                                            <SkillStamp
                                                variant={importanceToVariant(skill.importance)}
                                                label={skill.importance}
                                            />
                                        </td>
                                        <td className="py-3 px-6 text-ink/70">
                                            {LEVEL_LABELS[skill.requiredLevel]}
                                        </td>
                                        <td className="py-3 px-6 text-ink/70">
                                            {skill.mandatory ? "Mandatory" : "Preferred"}
                                        </td>
                                    </tr>
                                ))}
                                </tbody>
                            </table>
                        </div>
                    </>
                )}
            </main>
        </div>
    )
}
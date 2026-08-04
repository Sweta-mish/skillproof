import { useState } from "react"
import type { FormEvent } from "react"
import { analyzeEvidence } from "../api/evidence"
import type { EvidenceReportResponse, SkillEvidenceResponse, EvidenceRating, Importance } from "../types/evidence"
import { AppHeader } from "../components/common/AppHeader"
import { EvidenceStamp, SkillStamp, importanceToVariant } from "../components/common/SkillStamp"

const IMPORTANCE_LABELS: Record<Importance, string> = {
    CRITICAL: "Critical",
    HIGH: "High",
    MEDIUM: "Medium",
    LOW: "Low",
}

const RATING_ORDER: EvidenceRating[] = ["STRONG", "MEDIUM", "WEAK", "CLAIMED_ONLY", "NO_EVIDENCE"]

const RATING_LABELS: Record<EvidenceRating, string> = {
    STRONG: "Strong evidence",
    MEDIUM: "Medium evidence",
    WEAK: "Weak evidence",
    CLAIMED_ONLY: "Claimed only",
    NO_EVIDENCE: "No evidence",
}

function groupByRating(skillEvidences: SkillEvidenceResponse[]) {
    const groups = new Map<EvidenceRating, SkillEvidenceResponse[]>()
    for (const evidence of skillEvidences) {
        if (!groups.has(evidence.rating)) groups.set(evidence.rating, [])
        groups.get(evidence.rating)!.push(evidence)
    }
    return RATING_ORDER
        .filter((rating) => groups.has(rating))
        .map((rating) => [rating, groups.get(rating)!] as const)
}

function SkillEvidenceRow({ evidence }: { evidence: SkillEvidenceResponse }) {
    return (
        <div className="border border-line rounded-md px-4 py-3">
            <div className="flex items-start justify-between gap-4 mb-2">
                <div className="min-w-0">
                    <p className="text-sm font-medium text-ink truncate">{evidence.skillName}</p>
                    <p className="text-xs text-ink/45 mt-0.5">{evidence.category}</p>
                </div>
                <div className="flex items-center gap-2 shrink-0">
                    {evidence.rating === "STRONG" || evidence.rating === "MEDIUM" || evidence.rating === "WEAK" ? (
                        <EvidenceStamp strength={evidence.rating} />
                    ) : (
                        <SkillStamp variant="missing" label={RATING_LABELS[evidence.rating]} />
                    )}
                    <SkillStamp
                        variant={importanceToVariant(evidence.importance)}
                        label={IMPORTANCE_LABELS[evidence.importance]}
                    />
                    {evidence.mandatory && (
                        <SkillStamp variant="critical" label="Mandatory" />
                    )}
                </div>
            </div>

            <p className="text-xs text-ink/60 mb-2">{evidence.explanation}</p>

            <div className="flex flex-wrap gap-x-4 gap-y-1 text-xs text-ink/40 font-mono">
                <span>{evidence.claimed ? "✓ claimed on resume" : "✗ not claimed on resume"}</span>
                {evidence.repositoryEvidenceFound && evidence.repositoryFilePath && (
                    <span className="truncate">repo: {evidence.repositoryFilePath}</span>
                )}
            </div>
        </div>
    )
}

export default function EvidenceReportPage() {
    const [jobDescriptionId, setJobDescriptionId] = useState("")
    const [resumeId, setResumeId] = useState("")
    const [repositoryId, setRepositoryId] = useState("")
    const [result, setResult] = useState<EvidenceReportResponse | null>(null)
    const [isLoading, setIsLoading] = useState(false)
    const [error, setError] = useState<string | null>(null)

    async function handleSubmit(e: FormEvent) {
        e.preventDefault()
        setError(null)
        setResult(null)
        setIsLoading(true)
        try {
            const data = await analyzeEvidence({
                jobDescriptionId: Number(jobDescriptionId),
                resumeId: Number(resumeId),
                repositoryId: Number(repositoryId),
            })
            setResult(data)
        } catch (err) {
            setError(err instanceof Error ? err.message : "Failed to generate evidence report")
        } finally {
            setIsLoading(false)
        }
    }

    const groupedEvidences = result ? groupByRating(result.skillEvidences) : []
    const isFormValid = jobDescriptionId.trim() && resumeId.trim() && repositoryId.trim()

    return (
        <div className="min-h-screen bg-paper">
            <AppHeader />

            <main className="max-w-3xl mx-auto px-6 py-10">
                <div className="mb-8">
                    <h1 className="font-display text-2xl font-semibold text-ink mb-1">
                        Skill evidence report
                    </h1>
                    <p className="text-sm text-ink/50">
                        See how well your resume and repository back up what this job requires.
                    </p>
                </div>

                <div className="bg-white rounded-xl border border-line p-6 mb-8">
                    <form onSubmit={handleSubmit}>
                        {error && (
                            <div className="mb-4 text-sm text-red-700 bg-red-50 border border-red-200 rounded-md px-3 py-2">
                                {error}
                            </div>
                        )}

                        <div className="grid grid-cols-3 gap-4 mb-4">
                            <label className="block">
                                <span className="block text-xs font-mono uppercase tracking-wider text-ink/50 mb-2">
                                    Job description ID
                                </span>
                                <input
                                    type="number"
                                    required
                                    value={jobDescriptionId}
                                    onChange={(e) => setJobDescriptionId(e.target.value)}
                                    className="w-full border border-line rounded-md px-3 py-2.5 text-sm text-ink focus:outline-none focus:ring-2 focus:ring-signal/40 focus:border-signal transition-colors font-mono"
                                />
                            </label>

                            <label className="block">
                                <span className="block text-xs font-mono uppercase tracking-wider text-ink/50 mb-2">
                                    Resume ID
                                </span>
                                <input
                                    type="number"
                                    required
                                    value={resumeId}
                                    onChange={(e) => setResumeId(e.target.value)}
                                    className="w-full border border-line rounded-md px-3 py-2.5 text-sm text-ink focus:outline-none focus:ring-2 focus:ring-signal/40 focus:border-signal transition-colors font-mono"
                                />
                            </label>

                            <label className="block">
                                <span className="block text-xs font-mono uppercase tracking-wider text-ink/50 mb-2">
                                    Repository ID
                                </span>
                                <input
                                    type="number"
                                    required
                                    value={repositoryId}
                                    onChange={(e) => setRepositoryId(e.target.value)}
                                    className="w-full border border-line rounded-md px-3 py-2.5 text-sm text-ink focus:outline-none focus:ring-2 focus:ring-signal/40 focus:border-signal transition-colors font-mono"
                                />
                            </label>
                        </div>

                        <button
                            type="submit"
                            disabled={isLoading || !isFormValid}
                            className="bg-ink text-paper font-medium text-sm px-5 py-2.5 rounded-md hover:bg-ink/90 disabled:opacity-40 disabled:cursor-not-allowed transition-colors"
                        >
                            {isLoading ? "Analyzing…" : "Generate evidence report"}
                        </button>
                    </form>
                </div>

                {result && (
                    <div className="bg-white rounded-xl border border-line overflow-hidden">
                        <div className="px-6 py-4 border-b border-line">
                            <p className="text-xs text-ink/45 font-mono">
                                {result.skillEvidences.length} skill{result.skillEvidences.length === 1 ? "" : "s"} evaluated
                            </p>
                        </div>

                        <div className="divide-y divide-line">
                            {groupedEvidences.map(([rating, evidences]) => (
                                <div key={rating} className="px-6 py-4">
                                    <h3 className="font-mono text-[11px] uppercase tracking-wider text-ink/40 mb-3">
                                        {RATING_LABELS[rating]} ({evidences.length})
                                    </h3>
                                    <div className="space-y-2">
                                        {evidences.map((evidence, i) => (
                                            <SkillEvidenceRow key={i} evidence={evidence} />
                                        ))}
                                    </div>
                                </div>
                            ))}
                        </div>
                    </div>
                )}
            </main>
        </div>
    )
}
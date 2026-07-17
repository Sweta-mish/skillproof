import { useState, useRef } from "react"
import { analyzeResume } from "../api/resume"
import type { ResumeAnalysisResponse } from "../types/resume"
import { AppHeader } from "../components/common/AppHeader"

function ClaimStamp() {
    return (
        <span className="inline-flex items-center gap-1 border border-dashed border-ink/25 text-ink/45 px-2 py-1 font-mono text-[10px] uppercase tracking-wider">
            <span className="w-1 h-1 rounded-full bg-ink/30" />
            Claimed
        </span>
    )
}

function groupByCategory(claims: ResumeAnalysisResponse["claims"]) {
    const groups = new Map<string, typeof claims>()
    for (const claim of claims) {
        const key = claim.category || "Other"
        if (!groups.has(key)) groups.set(key, [])
        groups.get(key)!.push(claim)
    }
    return Array.from(groups.entries())
}

export default function ResumeAnalysisPage() {
    const [file, setFile] = useState<File | null>(null)
    const [result, setResult] = useState<ResumeAnalysisResponse | null>(null)
    const [isLoading, setIsLoading] = useState(false)
    const [error, setError] = useState<string | null>(null)
    const fileInputRef = useRef<HTMLInputElement>(null)

    async function handleUpload() {
        if (!file) return
        setError(null)
        setResult(null)
        setIsLoading(true)
        try {
            const data = await analyzeResume(file)
            setResult(data)
        } catch (err) {
            setError(err instanceof Error ? err.message : "Failed to analyze resume")
        } finally {
            setIsLoading(false)
        }
    }

    function handleFileChange(e: React.ChangeEvent<HTMLInputElement>) {
        const selected = e.target.files?.[0] ?? null
        setFile(selected)
        setResult(null)
        setError(null)
    }

    const groupedClaims = result ? groupByCategory(result.claims) : []

    return (
        <div className="min-h-screen bg-paper">
            <AppHeader />

            <main className="max-w-3xl mx-auto px-6 py-10">
                <div className="mb-8">
                    <h1 className="font-display text-2xl font-semibold text-ink mb-1">
                        Upload your resume
                    </h1>
                    <p className="text-sm text-ink/50">
                        We'll extract the skills you claim — nothing here counts as evidence yet.
                    </p>
                </div>

                <div className="bg-white rounded-xl border border-line p-6 mb-8">
                    {error && (
                        <div className="mb-4 text-sm text-red-700 bg-red-50 border border-red-200 rounded-md px-3 py-2">
                            {error}
                        </div>
                    )}

                    <label className="block mb-4">
                        <span className="block text-xs font-mono uppercase tracking-wider text-ink/50 mb-2">
                            Resume (PDF, max 5MB)
                        </span>
                        <input
                            ref={fileInputRef}
                            type="file"
                            accept="application/pdf"
                            onChange={handleFileChange}
                            className="block w-full text-sm text-ink/70 file:mr-4 file:py-2 file:px-4 file:rounded-md file:border file:border-line file:bg-paper file:text-sm file:font-medium file:text-ink hover:file:bg-ink/5 file:cursor-pointer cursor-pointer"
                        />
                    </label>

                    <button
                        onClick={handleUpload}
                        disabled={!file || isLoading}
                        className="bg-ink text-paper font-medium text-sm px-5 py-2.5 rounded-md hover:bg-ink/90 disabled:opacity-40 disabled:cursor-not-allowed transition-colors"
                    >
                        {isLoading ? "Analyzing…" : "Analyze resume"}
                    </button>
                </div>

                {result && (
                    <div className="bg-white rounded-xl border border-line overflow-hidden">
                        <div className="px-6 py-4 border-b border-line">
                            <h2 className="font-display font-semibold text-ink">
                                {result.claims.length} skill{result.claims.length === 1 ? "" : "s"} found
                            </h2>
                            <p className="text-xs text-ink/45 font-mono mt-0.5">
                                claimed — not yet verified against real evidence
                            </p>
                        </div>

                        <div className="divide-y divide-line">
                            {groupedClaims.map(([category, claims]) => (
                                <div key={category} className="px-6 py-4">
                                    <h3 className="font-mono text-[11px] uppercase tracking-wider text-ink/40 mb-3">
                                        {category}
                                    </h3>
                                    <div className="flex flex-wrap gap-2">
                                        {claims.map((claim) => (
                                            <div
                                                key={claim.skillName}
                                                className="group relative"
                                                title={claim.context || undefined}
                                            >
                                                <div className="flex items-center gap-2 border border-line rounded-md px-3 py-1.5 hover:border-ink/20 transition-colors">
                                                    <span className="font-mono text-sm text-ink">
                                                        {claim.skillName}
                                                    </span>
                                                    <ClaimStamp />
                                                </div>
                                            </div>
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
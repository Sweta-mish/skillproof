import { useState } from "react"
import type { FormEvent } from "react"
import { connectRepository } from "../api/repository"
import type { RepositorySummaryResponse, BuildTool, SignalCategory } from "../types/repository"
import { AppHeader } from "../components/common/AppHeader"
import { EvidenceStamp } from "../components/common/SkillStamp"

const BUILD_TOOL_LABELS: Record<BuildTool, string> = {
    MAVEN: "Maven",
    GRADLE: "Gradle",
    UNKNOWN: "Not detected",
}

const CATEGORY_LABELS: Record<SignalCategory, string> = {
    PROJECT_CONFIG: "Project configuration",
    REST_API: "REST API",
    DATABASE: "Database",
    SECURITY: "Security",
    TESTING: "Testing",
}

function BuildToolBadge({ tool }: { tool: BuildTool }) {
    if (tool === "UNKNOWN") {
        return (
            <span className="inline-flex items-center gap-1.5 border border-dashed border-ink/25 text-ink/45 px-2.5 py-1 rounded-md font-mono text-xs uppercase tracking-wider">
                <span className="w-1.5 h-1.5 rounded-full bg-ink/30" />
                {BUILD_TOOL_LABELS[tool]}
            </span>
        )
    }

    return (
        <span className="inline-flex items-center gap-1.5 border border-signal/30 text-signal px-2.5 py-1 rounded-md font-mono text-xs uppercase tracking-wider">
            <span className="w-1.5 h-1.5 rounded-full bg-signal" />
            {BUILD_TOOL_LABELS[tool]}
        </span>
    )
}

function groupByCategory(signals: RepositorySummaryResponse["signals"]) {
    const groups = new Map<SignalCategory, typeof signals>()
    for (const signal of signals) {
        if (!groups.has(signal.category)) groups.set(signal.category, [])
        groups.get(signal.category)!.push(signal)
    }
    return Array.from(groups.entries())
}

export default function RepositoryAnalysisPage() {
    const [repoUrl, setRepoUrl] = useState("")
    const [result, setResult] = useState<RepositorySummaryResponse | null>(null)
    const [isLoading, setIsLoading] = useState(false)
    const [error, setError] = useState<string | null>(null)

    async function handleSubmit(e: FormEvent) {
        e.preventDefault()
        setError(null)
        setResult(null)
        setIsLoading(true)
        try {
            const data = await connectRepository({ repoUrl })
            setResult(data)
        } catch (err) {
            setError(err instanceof Error ? err.message : "Failed to connect repository")
        } finally {
            setIsLoading(false)
        }
    }

    const groupedSignals = result ? groupByCategory(result.signals) : []

    return (
        <div className="min-h-screen bg-paper">
            <AppHeader />

            <main className="max-w-3xl mx-auto px-6 py-10">
                <div className="mb-8">
                    <h1 className="font-display text-2xl font-semibold text-ink mb-1">
                        Connect a repository
                    </h1>
                    <p className="text-sm text-ink/50">
                        Link a public GitHub repository to build real evidence for your skills.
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
                                GitHub repository URL
                            </span>
                            <input
                                type="url"
                                required
                                value={repoUrl}
                                onChange={(e) => setRepoUrl(e.target.value)}
                                placeholder="https://github.com/owner/repo"
                                className="w-full border border-line rounded-md px-3 py-2.5 text-sm text-ink placeholder:text-ink/30 focus:outline-none focus:ring-2 focus:ring-signal/40 focus:border-signal transition-colors font-mono"
                            />
                        </label>

                        <button
                            type="submit"
                            disabled={isLoading || repoUrl.trim().length === 0}
                            className="bg-ink text-paper font-medium text-sm px-5 py-2.5 rounded-md hover:bg-ink/90 disabled:opacity-40 disabled:cursor-not-allowed transition-colors"
                        >
                            {isLoading ? "Connecting…" : "Connect repository"}
                        </button>
                    </form>
                </div>

                {result && (
                    <div className="bg-white rounded-xl border border-line overflow-hidden">
                        <div className="px-6 py-4 border-b border-line flex items-center justify-between">
                            <div>
                                <h2 className="font-display font-semibold text-ink">
                                    {result.owner}/{result.repoName}
                                </h2>
                                <p className="text-xs text-ink/45 font-mono mt-0.5">
                                    branch: {result.defaultBranch}
                                </p>
                            </div>
                            <BuildToolBadge tool={result.detectedBuildTool} />
                        </div>

                        {result.detectedBuildTool === "UNKNOWN" ? (
                            <div className="px-6 py-8 text-center">
                                <p className="text-sm text-ink/60 max-w-sm mx-auto">
                                    We couldn't detect a Java project at the root of this
                                    repository. SkillProof currently looks for{" "}
                                    <span className="font-mono text-ink/80">pom.xml</span> or{" "}
                                    <span className="font-mono text-ink/80">build.gradle</span> in
                                    the top-level folder — nested or multi-module projects aren't
                                    supported yet.
                                </p>
                            </div>
                        ) : (
                            <>
                                <div className="px-6 py-3 border-b border-line bg-paper/40">
                                    <p className="text-xs text-ink/50">
                                        {result.filesAnalyzed} file{result.filesAnalyzed === 1 ? "" : "s"} scanned
                                        {" · "}
                                        {result.signals.length} evidence signal{result.signals.length === 1 ? "" : "s"} found
                                    </p>
                                </div>

                                {result.signals.length === 0 ? (
                                    <div className="px-6 py-8 text-center">
                                        <p className="text-sm text-ink/40">
                                            No evidence signals detected yet in the scanned files.
                                        </p>
                                    </div>
                                ) : (
                                    <div className="divide-y divide-line">
                                        {groupedSignals.map(([category, signals]) => (
                                            <div key={category} className="px-6 py-4">
                                                <h3 className="font-mono text-[11px] uppercase tracking-wider text-ink/40 mb-3">
                                                    {CATEGORY_LABELS[category]}
                                                </h3>
                                                <div className="space-y-2">
                                                    {signals.map((signal, i) => (
                                                        <div
                                                            key={i}
                                                            className="flex items-center justify-between gap-4 border border-line rounded-md px-3 py-2"
                                                        >
                                                            <div className="min-w-0">
                                                                <p className="text-sm text-ink truncate">
                                                                    {signal.signalName}
                                                                </p>
                                                                <p className="font-mono text-xs text-ink/40 truncate">
                                                                    {signal.filePath}
                                                                </p>
                                                            </div>
                                                            <EvidenceStamp strength={signal.strength} />
                                                        </div>
                                                    ))}
                                                </div>
                                            </div>
                                        ))}
                                    </div>
                                )}
                            </>
                        )}
                    </div>
                )}
            </main>
        </div>
    )
}
import { useState, useEffect } from "react"
import type { FormEvent } from "react"
import { getProfile, updateProfile } from "../api/profile"
import type { CandidateProfile, ExperienceLevel } from "../types/profile"
import { AppHeader } from "../components/common/AppHeader"
import { FeatureCard } from "../components/common/FeatureCard"
import { Spinner } from "../components/common/Spinner"
import { useAuth } from "../context/AuthContext"

const EXPERIENCE_LEVELS: ExperienceLevel[] = [
    "STUDENT",
    "ENTRY_LEVEL",
    "ONE_TO_THREE_YEARS",
    "THREE_TO_FIVE_YEARS",
    "FIVE_PLUS_YEARS",
]

const EXPERIENCE_LABELS: Record<ExperienceLevel, string> = {
    STUDENT: "Student",
    ENTRY_LEVEL: "Entry level",
    ONE_TO_THREE_YEARS: "1–3 years",
    THREE_TO_FIVE_YEARS: "3–5 years",
    FIVE_PLUS_YEARS: "5+ years",
}

const inputClass =
    "w-full border border-line rounded-md px-3 py-2.5 text-sm text-ink placeholder:text-ink/30 focus:outline-none focus:ring-2 focus:ring-signal/40 focus:border-signal transition-colors"
const labelClass = "block text-xs font-mono uppercase tracking-wider text-ink/50 mb-2"

const PROFILE_FIELDS: Array<{ key: keyof CandidateProfile; label: string }> = [
    { key: "currentEducation", label: "Education" },
    { key: "graduationYear", label: "Graduation year" },
    { key: "preferredRole", label: "Preferred role" },
    { key: "experienceLevel", label: "Experience level" },
]

function getCompleteness(profile: CandidateProfile | null): number {
    if (!profile) return 0
    const fields = [profile.name, profile.currentEducation, profile.graduationYear, profile.preferredRole, profile.experienceLevel]
    const filled = fields.filter((f) => f !== null && f !== undefined && f !== "").length
    return Math.round((filled / fields.length) * 100)
}

function getInitials(name: string): string {
    const parts = name.trim().split(/\s+/)
    if (parts.length === 1) return parts[0].slice(0, 2).toUpperCase()
    return (parts[0][0] + parts[parts.length - 1][0]).toUpperCase()
}

function SummaryField({ label, value }: { label: string; value: string }) {
    return (
        <div className="border border-line rounded-lg px-4 py-3">
            <div className="font-mono text-[10px] uppercase tracking-wider text-ink/40 mb-1">
                {label}
            </div>
            <div className="text-sm text-ink font-medium">{value}</div>
        </div>
    )
}

function JobIcon() {
    return (
        <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2" strokeLinecap="round" strokeLinejoin="round">
            <rect x="3" y="7" width="18" height="13" rx="2" />
            <path d="M8 7V5a2 2 0 0 1 2-2h4a2 2 0 0 1 2 2v2" />
        </svg>
    )
}

function ResumeIcon() {
    return (
        <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2" strokeLinecap="round" strokeLinejoin="round">
            <path d="M14 2H6a2 2 0 0 0-2 2v16a2 2 0 0 0 2 2h12a2 2 0 0 0 2-2V8z" />
            <path d="M14 2v6h6" />
            <path d="M9 13h6M9 17h6" />
        </svg>
    )
}

function RepoIcon() {
    return (
        <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2" strokeLinecap="round" strokeLinejoin="round">
            <circle cx="6" cy="6" r="2" />
            <circle cx="6" cy="18" r="2" />
            <circle cx="18" cy="6" r="2" />
            <path d="M6 8v8" />
            <path d="M8 6h5a3 3 0 0 1 3 3v7" />
        </svg>
    )
}

function EvidenceIcon() {
    return (
        <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2" strokeLinecap="round" strokeLinejoin="round">
            <path d="M9 11l3 3L22 4" />
            <path d="M21 12v7a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2V5a2 2 0 0 1 2-2h11" />
        </svg>
    )
}

export default function DashboardPage() {
    const { user } = useAuth()
    const [profile, setProfile] = useState<CandidateProfile | null>(null)
    const [isLoading, setIsLoading] = useState(true)
    const [isSaving, setIsSaving] = useState(false)
    const [isEditing, setIsEditing] = useState(false)
    const [error, setError] = useState<string | null>(null)

    const [name, setName] = useState("")
    const [currentEducation, setCurrentEducation] = useState("")
    const [graduationYear, setGraduationYear] = useState("")
    const [preferredRole, setPreferredRole] = useState("")
    const [experienceLevel, setExperienceLevel] = useState<ExperienceLevel | "">("")

    const hasSavedProfile = Boolean(profile?.name)
    const completeness = getCompleteness(profile)

    useEffect(() => {
        async function loadProfile() {
            try {
                const data = await getProfile()
                setProfile(data)
                setName(data.name || "")
                setCurrentEducation(data.currentEducation || "")
                setGraduationYear(data.graduationYear ? String(data.graduationYear) : "")
                setPreferredRole(data.preferredRole || "")
                setExperienceLevel(data.experienceLevel || "")
                setIsEditing(!data.name)
            } catch (err) {
                setError(err instanceof Error ? err.message : "Failed to load profile")
            } finally {
                setIsLoading(false)
            }
        }
        void loadProfile()
    }, [])

    async function handleSubmit(e: FormEvent) {
        e.preventDefault()
        setError(null)
        setIsSaving(true)
        try {
            const updated = await updateProfile({
                name,
                currentEducation: currentEducation || null,
                graduationYear: graduationYear ? Number(graduationYear) : null,
                preferredRole: preferredRole || null,
                experienceLevel: experienceLevel || null,
            })
            setProfile(updated)
            setIsEditing(false)
        } catch (err) {
            setError(err instanceof Error ? err.message : "Failed to save profile")
        } finally {
            setIsSaving(false)
        }
    }

    const firstName = profile?.name?.split(" ")[0] || user?.email?.split("@")[0] || "there"

    return (
        <div className="min-h-screen bg-paper">
            <AppHeader />

            <main className="max-w-4xl mx-auto px-6 py-10">
                <div className="mb-8">
                    <h1 className="font-display text-2xl font-semibold text-ink mb-1">
                        Welcome back, {firstName}
                    </h1>
                    <p className="text-sm text-ink/50">
                        Build your evidence — start with a job, a resume, or a repository.
                    </p>
                </div>

                <div className="grid sm:grid-cols-4 gap-4 mb-10">
                    <FeatureCard
                        icon={<JobIcon />}
                        title="Analyze a job"
                        description="Paste a job description to extract required skills and importance."
                        ctaLabel="Analyze"
                        path="/analyze"
                        accent="signal"
                    />
                    <FeatureCard
                        icon={<ResumeIcon />}
                        title="Upload resume"
                        description="Extract the skills you claim — a starting point, not yet proof."
                        ctaLabel="Upload"
                        path="/resume"
                        accent="evidence"
                    />
                    <FeatureCard
                        icon={<RepoIcon />}
                        title="Connect repository"
                        description="Link a public GitHub repo to start building real evidence."
                        ctaLabel="Connect"
                        path="/repository"
                        accent="signal"
                    />
                    <FeatureCard
                        icon={<EvidenceIcon />}
                        title="Evidence report"
                        description="See how your resume and repo evidence stack up against a job's requirements."
                        ctaLabel="View report"
                        path="/evidence"
                        accent="evidence"
                    />
                </div>

                <div>
                    <h2 className="font-mono text-xs uppercase tracking-wider text-ink/40 mb-3">
                        Candidate profile
                    </h2>

                    <div className="bg-white rounded-xl border border-line p-6">
                        {isLoading ? (
                            <Spinner label="Loading profile…" />
                        ) : !isEditing && hasSavedProfile ? (
                            <>
                                <div className="flex items-start justify-between mb-6">
                                    <div className="flex items-center gap-4">
                                        <div className="w-14 h-14 rounded-full bg-ink text-paper flex items-center justify-center font-display font-semibold text-lg flex-shrink-0">
                                            {getInitials(profile!.name)}
                                        </div>
                                        <div>
                                            <div className="font-display font-semibold text-ink text-lg">
                                                {profile!.name}
                                            </div>
                                            <div className="text-sm text-ink/50">
                                                {profile!.preferredRole || "No preferred role set"}
                                            </div>
                                        </div>
                                    </div>
                                    <button
                                        onClick={() => setIsEditing(true)}
                                        className="text-sm font-medium text-ink/70 hover:text-ink border border-line rounded-md px-3 py-1.5 transition-colors flex-shrink-0"
                                    >
                                        Edit profile
                                    </button>
                                </div>

                                <div className="mb-6">
                                    <div className="flex items-center justify-between mb-1.5">
                                        <span className="font-mono text-[10px] uppercase tracking-wider text-ink/40">
                                            Profile completeness
                                        </span>
                                        <span className="font-mono text-xs text-ink/60">
                                            {completeness}%
                                        </span>
                                    </div>
                                    <div className="h-1.5 bg-line rounded-full overflow-hidden">
                                        <div
                                            className="h-full bg-signal rounded-full transition-all duration-500"
                                            style={{ width: `${completeness}%` }}
                                        />
                                    </div>
                                </div>

                                <div className="grid sm:grid-cols-2 gap-3">
                                    {PROFILE_FIELDS.map(({ key, label }) => {
                                        const raw = profile![key]
                                        const value =
                                            key === "experienceLevel" && raw
                                                ? EXPERIENCE_LABELS[raw as ExperienceLevel]
                                                : raw
                                                    ? String(raw)
                                                    : "—"
                                        return <SummaryField key={key} label={label} value={value} />
                                    })}
                                </div>
                            </>
                        ) : (
                            <form onSubmit={handleSubmit}>
                                {error && (
                                    <div className="mb-4 text-sm text-red-700 bg-red-50 border border-red-200 rounded-md px-3 py-2">
                                        {error}
                                    </div>
                                )}

                                <label className="block mb-4">
                                    <span className={labelClass}>Name</span>
                                    <input
                                        type="text"
                                        required
                                        value={name}
                                        onChange={(e) => setName(e.target.value)}
                                        className={inputClass}
                                    />
                                </label>

                                <label className="block mb-4">
                                    <span className={labelClass}>Current education</span>
                                    <input
                                        type="text"
                                        value={currentEducation}
                                        onChange={(e) => setCurrentEducation(e.target.value)}
                                        placeholder="e.g. B.Tech CSE, Final Year"
                                        className={inputClass}
                                    />
                                </label>

                                <label className="block mb-4">
                                    <span className={labelClass}>Graduation year</span>
                                    <input
                                        type="number"
                                        value={graduationYear}
                                        onChange={(e) => setGraduationYear(e.target.value)}
                                        placeholder="e.g. 2027"
                                        className={inputClass}
                                    />
                                </label>

                                <label className="block mb-4">
                                    <span className={labelClass}>Preferred role</span>
                                    <input
                                        type="text"
                                        value={preferredRole}
                                        onChange={(e) => setPreferredRole(e.target.value)}
                                        placeholder="e.g. Backend Engineer"
                                        className={inputClass}
                                    />
                                </label>

                                <label className="block mb-6">
                                    <span className={labelClass}>Experience level</span>
                                    <select
                                        value={experienceLevel}
                                        onChange={(e) => setExperienceLevel(e.target.value as ExperienceLevel)}
                                        className={inputClass}
                                    >
                                        <option value="">Select…</option>
                                        {EXPERIENCE_LEVELS.map((level) => (
                                            <option key={level} value={level}>
                                                {EXPERIENCE_LABELS[level]}
                                            </option>
                                        ))}
                                    </select>
                                </label>

                                <div className="flex items-center gap-2">
                                    <button
                                        type="submit"
                                        disabled={isSaving}
                                        className="bg-ink text-paper font-medium text-sm px-5 py-2.5 rounded-md hover:bg-ink/90 disabled:opacity-40 transition-colors"
                                    >
                                        {isSaving ? "Saving…" : "Save profile"}
                                    </button>
                                    {hasSavedProfile && (
                                        <button
                                            type="button"
                                            onClick={() => setIsEditing(false)}
                                            className="text-sm font-medium text-ink/60 hover:text-ink px-3 py-2.5 transition-colors"
                                        >
                                            Cancel
                                        </button>
                                    )}
                                </div>
                            </form>
                        )}
                    </div>
                </div>
            </main>
        </div>
    )
}
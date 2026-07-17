import { useState, useEffect } from "react"
import type { FormEvent } from "react"
import { getProfile, updateProfile } from "../api/profile"
import type { CandidateProfile, ExperienceLevel } from "../types/profile"
import { AppHeader } from "../components/common/AppHeader"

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

function SummaryRow({ label, value }: { label: string; value: string }) {
    return (
        <div className="flex items-center justify-between py-3 border-b border-line last:border-b-0">
            <span className="font-mono text-xs uppercase tracking-wider text-ink/45">{label}</span>
            <span className="text-sm text-ink font-medium">{value}</span>
        </div>
    )
}

export default function DashboardPage() {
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

    return (
        <div className="min-h-screen bg-paper">
            <AppHeader />

            <main className="max-w-2xl mx-auto px-6 py-10">
                <div className="mb-8">
                    <h1 className="font-display text-2xl font-semibold text-ink mb-1">
                        Candidate profile
                    </h1>
                    <p className="text-sm text-ink/50">
                        This information is used to personalize your evidence reports.
                    </p>
                </div>

                <div className="bg-white rounded-xl border border-line p-6">
                    {isLoading ? (
                        <p className="text-sm text-ink/50">Loading profile…</p>
                    ) : !isEditing && hasSavedProfile ? (
                        <>
                            <div className="flex items-center justify-between mb-2">
                                <span className="inline-flex items-center gap-1.5 text-xs font-mono uppercase tracking-wider text-signal">
                                    <span className="w-1.5 h-1.5 rounded-full bg-signal" />
                                    Profile saved
                                </span>
                                <button
                                    onClick={() => setIsEditing(true)}
                                    className="text-sm font-medium text-ink/70 hover:text-ink border border-line rounded-md px-3 py-1.5 transition-colors"
                                >
                                    Edit profile
                                </button>
                            </div>

                            <div className="mt-4">
                                <SummaryRow label="Name" value={profile!.name} />
                                <SummaryRow
                                    label="Current education"
                                    value={profile!.currentEducation || "—"}
                                />
                                <SummaryRow
                                    label="Graduation year"
                                    value={profile!.graduationYear ? String(profile!.graduationYear) : "—"}
                                />
                                <SummaryRow
                                    label="Preferred role"
                                    value={profile!.preferredRole || "—"}
                                />
                                <SummaryRow
                                    label="Experience level"
                                    value={
                                        profile!.experienceLevel
                                            ? EXPERIENCE_LABELS[profile!.experienceLevel]
                                            : "—"
                                    }
                                />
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
            </main>
        </div>
    )
}
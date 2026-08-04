export type StampVariant = "critical" | "high" | "medium" | "low" | "missing"
export type EvidenceStrength = "STRONG" | "MEDIUM" | "WEAK"

const VARIANT_STYLES: Record<StampVariant, string> = {
    critical: "text-signal border-signal",
    high: "text-evidence border-evidence",
    medium: "text-ink/60 border-ink/30",
    low: "text-ink/40 border-ink/20",
    missing: "text-ink/35 border-ink/25 border-dashed",
}

export function SkillStamp({ variant, label }: { variant: StampVariant; label: string }) {
    return (
        <span className="relative inline-block leading-none">
            <span
                className={`absolute inset-0 border ${VARIANT_STYLES[variant]} opacity-40`}
                style={{ margin: 2 }}
            />
            <span
                className={`relative inline-block border px-2 py-1 font-mono text-[10px] uppercase tracking-wider ${VARIANT_STYLES[variant]}`}
            >
                {label}
            </span>
        </span>
    )
}

export function importanceToVariant(importance: string): StampVariant {
    switch (importance) {
        case "CRITICAL":
            return "critical"
        case "HIGH":
            return "high"
        case "MEDIUM":
            return "medium"
        default:
            return "low"
    }
}

const STRENGTH_STYLES: Record<EvidenceStrength, string> = {
    STRONG: "text-signal border-signal bg-signal/5",
    MEDIUM: "text-evidence border-evidence bg-evidence/5",
    WEAK: "text-ink/40 border-ink/25 border-dashed",
}

export function EvidenceStamp({ strength }: { strength: EvidenceStrength }) {
    return (
        <span
            className={`inline-flex items-center gap-1.5 border px-2.5 py-1 rounded-md font-mono text-[10px] uppercase tracking-wider ${STRENGTH_STYLES[strength]}`}
        >
            <span className={`w-1.5 h-1.5 rounded-full ${strength === "WEAK" ? "bg-ink/30" : strength === "STRONG" ? "bg-signal" : "bg-evidence"}`} />
            {strength}
        </span>
    )
}
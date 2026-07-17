import { useEffect, useState } from "react"
import { fetchHealth, type HealthData } from "../api/health"
import type { ApiResponse } from "../types/ApiResponse"

export default function HealthCheckPage() {
    const [data, setData] = useState<HealthData | null>(null)
    const [error, setError] = useState<string | null>(null)
    const [loading, setLoading] = useState(true)

    useEffect(() => {
        fetchHealth()
            .then((res: ApiResponse<HealthData>) => {
                if (res.success && res.data) {
                    setData(res.data)
                } else {
                    setError(res.error?.message ?? "Unknown error")
                }
            })
            .catch((err) => {
                setError(err.message)
            })
            .finally(() => {
                setLoading(false)
            })
    }, [])

    return (
        <div className="min-h-screen bg-slate-900 flex items-center justify-center">
            <div className="bg-slate-800 rounded-xl p-8 shadow-lg text-center">
                <h1 className="text-2xl font-bold text-white mb-4">
                    SkillProof — Backend Connection
                </h1>

                {loading && <p className="text-slate-400">Checking backend...</p>}

                {!loading && error && (
                    <p className="text-red-400">Error: {error}</p>
                )}

                {!loading && data && (
                    <div className="text-left space-y-2">
                        <p className="text-green-400">
                            Status: <span className="font-mono">{data.status}</span>
                        </p>
                        <p className="text-green-400">
                            Database: <span className="font-mono">{data.database}</span>
                        </p>
                    </div>
                )}
            </div>
        </div>
    )
}
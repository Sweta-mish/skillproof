import { useState } from "react"
import type { FormEvent } from "react"
import { useNavigate, Link } from "react-router-dom"
import { useAuth } from "../context/AuthContext"
import { AuthLayout } from "../components/common/AuthLayout"

const inputClass =
    "w-full border border-line rounded-md px-3 py-2.5 text-sm text-ink placeholder:text-ink/30 focus:outline-none focus:ring-2 focus:ring-signal/40 focus:border-signal transition-colors"
const labelClass = "block text-xs font-mono uppercase tracking-wider text-ink/50 mb-2"

export default function RegisterPage() {
    const { register } = useAuth()
    const navigate = useNavigate()

    const [name, setName] = useState("")
    const [email, setEmail] = useState("")
    const [password, setPassword] = useState("")
    const [error, setError] = useState<string | null>(null)
    const [shake, setShake] = useState(false)
    const [isSubmitting, setIsSubmitting] = useState(false)

    const isDuplicateError = error?.toLowerCase().includes("already exists") ?? false

    async function handleSubmit(e: FormEvent) {
        e.preventDefault()
        setError(null)
        setIsSubmitting(true)
        try {
            await register({ name, email, password })
            navigate("/dashboard")
        } catch (err) {
            setError(err instanceof Error ? err.message : "Registration failed")
            setShake(true)
            setTimeout(() => setShake(false), 500)
        } finally {
            setIsSubmitting(false)
        }
    }

    return (
        <AuthLayout title="Create your account" subtitle="Start building proof of your skills">
            <form onSubmit={handleSubmit}>
                {error && (
                    <div
                        className={`mb-4 flex items-start gap-2 text-sm rounded-md px-3 py-2.5 border ${
                            isDuplicateError
                                ? "text-evidence bg-evidence/5 border-evidence/25"
                                : "text-red-700 bg-red-50 border-red-200"
                        } ${shake ? "animate-shake" : ""}`}
                    >
                        <span className="font-mono text-xs mt-0.5">
                            {isDuplicateError ? "!" : "×"}
                        </span>
                        <span>
                            {error}
                            {isDuplicateError && (
                                <>
                                    {" "}
                                    <Link to="/login" className="underline font-medium">
                                        Log in instead
                                    </Link>
                                </>
                            )}
                        </span>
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
                    <span className={labelClass}>Email</span>
                    <input
                        type="email"
                        required
                        value={email}
                        onChange={(e) => setEmail(e.target.value)}
                        className={inputClass}
                    />
                </label>

                <label className="block mb-6">
                    <span className={labelClass}>Password</span>
                    <input
                        type="password"
                        required
                        minLength={8}
                        value={password}
                        onChange={(e) => setPassword(e.target.value)}
                        className={inputClass}
                    />
                </label>

                <button
                    type="submit"
                    disabled={isSubmitting}
                    className="w-full bg-ink text-paper font-medium text-sm py-2.5 rounded-md hover:bg-ink/90 disabled:opacity-40 transition-colors"
                >
                    {isSubmitting ? "Creating account…" : "Register"}
                </button>

                <p className="mt-5 text-sm text-ink/50 text-center">
                    Already have an account?{" "}
                    <Link to="/login" className="text-signal hover:underline font-medium">
                        Log in
                    </Link>
                </p>
            </form>
        </AuthLayout>
    )
}
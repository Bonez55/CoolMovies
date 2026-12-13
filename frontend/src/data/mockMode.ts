/**
 * Admin/moderation windows run on built-in sample content by default, because the backend
 * has no endpoints for several of them (see the notes in moderation.ts, actors.ts, reports.ts).
 * Set VITE_ADMIN_MOCK=false to talk to the real backend instead.
 */
export const MOCK = import.meta.env.VITE_ADMIN_MOCK !== 'false'

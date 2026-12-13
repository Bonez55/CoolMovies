import { api } from './auth'
import { MOCK } from './mockMode'
import { APPROVED, HIDDEN, PENDING, mockComments, unsupported } from './adminMock'
import { findMovie, movies } from './movies'
import { getComments } from './reviews'

export interface ModComment {
  id: number
  movieId: number
  username: string
  text: string
  status: string // LAUKIA | PATVIRTINTAS | PASLEPTAS
  reason: string | null // why the comment was reported (mock only: the backend has no reports)
  createdAt: string // yyyy-mm-dd
}

/*
 * Backend check (ModeratorController):
 *   PUT /api/moderator/comments/{id}/approve  - exists
 *   PUT /api/moderator/comments/{id}/hide     - exists, takes no reason
 * Missing: listing pending/reported comments, reading one comment, rejecting, un-hiding, reporting.
 * In real mode the lists are built from the public per-movie comment endpoint, which already
 * returns every comment except hidden ones; pending = LAUKIA, "flagged" = approved ones the
 * moderator may still want to hide.
 */
async function loadAll(): Promise<ModComment[]> {
  if (MOCK) return mockComments.map((c) => ({ ...c }))
  const perMovie = await Promise.all(movies.map((m) => getComments(m.id)))
  return perMovie.flat().map((c) => ({
    id: c.id, movieId: c.movieId, username: c.username, text: c.text,
    status: c.status, reason: null, createdAt: c.createdAt,
  }))
}

export const loadPendingComments = async () => (await loadAll()).filter((c) => c.status === PENDING)
export const loadFlaggedComments = async () =>
  (await loadAll()).filter((c) => (MOCK ? c.reason !== null : c.status === APPROVED))

export async function getModComment(id: number): Promise<ModComment> {
  const comment = (await loadAll()).find((c) => c.id === id)
  if (!comment) throw new Error('Komentaras nerastas')
  return comment
}

function setMockStatus(id: number, status: string) {
  const c = mockComments.find((x) => x.id === id)
  if (!c) throw new Error('Komentaras nerastas')
  c.status = status
}

export async function approveComment(id: number) {
  if (MOCK) return setMockStatus(id, APPROVED)
  await api('PUT', `/api/moderator/comments/${id}/approve`)
}

export async function hideComment(id: number) {
  if (MOCK) return setMockStatus(id, HIDDEN)
  await api('PUT', `/api/moderator/comments/${id}/hide`)
}

export async function unhideComment(id: number) {
  if (MOCK) return setMockStatus(id, APPROVED)
  return unsupported()
}

export const isHidden = (c: Pick<ModComment, 'status'>) => c.status === HIDDEN
export const isPending = (c: Pick<ModComment, 'status'>) => c.status === PENDING
export const movieTitle = (c: Pick<ModComment, 'movieId'>) => findMovie(c.movieId)?.title ?? `Filmas #${c.movieId}`
export const formatDate = (iso: string) => {
  const d = new Date(iso)
  return Number.isNaN(d.getTime()) ? '' : d.toLocaleDateString('lt-LT', { dateStyle: 'medium' })
}

/**
 * Backend check: PUT /api/moderator/movies/{id}/description reads the raw request body as the new
 * text (@RequestBody String), so it is sent as text/plain and not through the JSON helper.
 */
export async function updateMovieDescription(movieId: number, text: string) {
  if (!MOCK) {
    await api('PUT', `/api/moderator/movies/${movieId}/description`, text, true)
  }
  const movie = findMovie(movieId)
  if (movie) movie.description = text || undefined
}

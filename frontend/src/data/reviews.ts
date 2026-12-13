import { api } from './auth'
import { setAverage } from './movies'

export interface Comment {
  id: number
  movieId: number
  username: string
  text: string
  rating: number | null
  status: string
  createdAt: string
  editedAt: string | null
}

export interface MyReview {
  movieId: number
  title: string
  rating: number | null
  commentId: number | null
  comment: string | null
}

interface RatingDTO { movieId: number; score: number | null; averageRating: number | null }

// --- Komentarai ---

export const getComments = (movieId: number) => api<Comment[]>('GET', `/api/reviews/movies/${movieId}/comments`)

export const addComment = (movieId: number, text: string) =>
  api<Comment>('POST', `/api/reviews/movies/${movieId}/comments`, { text })

export const editComment = (commentId: number, text: string) =>
  api<Comment>('PUT', `/api/reviews/comments/${commentId}`, { text })

export const deleteComment = (commentId: number) => api('DELETE', `/api/reviews/comments/${commentId}`)

// --- Vertinimai ---

export async function getMyRating(movieId: number) {
  return (await api<RatingDTO>('GET', `/api/reviews/movies/${movieId}/rate`)).score
}

/** Saves the user's rating (null removes it, `edit` changes an existing one) and updates the movie's average. */
export async function saveRating(movieId: number, score: number | null, edit = false) {
  const result = score === null
    ? await api<RatingDTO>('DELETE', `/api/reviews/movies/${movieId}/rate`)
    : await api<RatingDTO>(edit ? 'PUT' : 'POST', `/api/reviews/movies/${movieId}/rate`, { score })
  setAverage(movieId, result.averageRating)
  return result.score
}

export const getMyReviews = () => api<MyReview[]>('GET', '/api/reviews/mine')

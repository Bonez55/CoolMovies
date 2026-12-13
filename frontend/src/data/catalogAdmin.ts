import { api } from './auth'
import { findMovie, type MovieDTO } from './movies'
import { MOCK } from './mockMode'
import { MOCK_GENRES } from './adminMock'

export interface GenreOption {
  id: number
  name: string
  description: string | null
}

export interface MovieInput {
  title: string
  releaseYear: number
  description: string
  posterUrl: string
  genreIds: number[]
}

export const loadCatalogGenres = async () =>
  MOCK ? MOCK_GENRES.map((g) => ({ ...g })) : api<GenreOption[]>('GET', '/api/admin/genres')
export const createCatalogGenre = (name: string) =>
  api<GenreOption>('POST', '/api/admin/genres', { name })
export const updateCatalogGenre = (id: number, name: string) =>
  api<GenreOption>('PUT', `/api/admin/genres/${id}`, { name })
export const deleteCatalogGenre = (id: number) =>
  api('DELETE', `/api/admin/genres/${id}`)
export const createCatalogMovie = (movie: MovieInput) =>
  api<MovieDTO>('POST', '/api/admin/movies', movie)
export const updateCatalogMovie = async (id: number, movie: MovieInput): Promise<MovieDTO> => {
  if (!MOCK) return api<MovieDTO>('PUT', `/api/admin/movies/${id}`, movie)
  const current = findMovie(id)
  return {
    id,
    title: movie.title,
    description: movie.description || null,
    releaseYear: movie.releaseYear,
    averageRating: current?.rating ?? null,
    genres: MOCK_GENRES.filter((g) => movie.genreIds.includes(g.id)).map((g) => g.name),
    genreIds: [...movie.genreIds],
    actors: current?.actors ?? [],
    posterUrl: movie.posterUrl || null,
  }
}
export const deleteCatalogMovie = (id: number) =>
  api('DELETE', `/api/admin/movies/${id}`)

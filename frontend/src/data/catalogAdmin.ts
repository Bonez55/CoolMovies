import { api } from './auth'
import type { MovieDTO } from './movies'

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

export const loadCatalogGenres = () => api<GenreOption[]>('GET', '/api/admin/genres')
export const createCatalogGenre = (name: string) =>
  api<GenreOption>('POST', '/api/admin/genres', { name })
export const updateCatalogGenre = (id: number, name: string) =>
  api<GenreOption>('PUT', `/api/admin/genres/${id}`, { name })
export const deleteCatalogGenre = (id: number) =>
  api('DELETE', `/api/admin/genres/${id}`)
export const createCatalogMovie = (movie: MovieInput) =>
  api<MovieDTO>('POST', '/api/admin/movies', movie)
export const updateCatalogMovie = (id: number, movie: MovieInput) =>
  api<MovieDTO>('PUT', `/api/admin/movies/${id}`, movie)
export const archiveCatalogMovie = (id: number) =>
  api('DELETE', `/api/admin/movies/${id}`)

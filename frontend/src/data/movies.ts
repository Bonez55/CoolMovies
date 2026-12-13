import { reactive } from 'vue'
import { api } from './auth'
import { MOCK } from './mockMode'
import { MOCK_GENRES, MOCK_MOVIES } from './adminMock'

export interface Movie {
  id: number
  title: string
  genre?: string
  genres?: string[]
  year?: number
  duration?: number
  rating?: number
  description?: string
  actors?: string[]
  posterUrl?: string
  genreIds?: number[]
}

// What the Spring Boot API returns (MovieDTO)
export interface MovieDTO {
  id: number
  title: string
  description: string | null
  releaseYear: number | null
  averageRating: number | null
  genres: string[]
  genreIds: number[]
  actors: string[]
  posterUrl: string | null
}

export const toMovie = (m: MovieDTO): Movie => ({
  id: m.id,
  title: m.title,
  genre: m.genres.length ? m.genres.join(', ') : undefined,
  genres: m.genres,
  year: m.releaseYear ?? undefined,
  rating: m.averageRating ?? undefined,
  description: m.description ?? undefined,
  actors: m.actors,
  posterUrl: m.posterUrl ?? undefined,
  genreIds: m.genreIds,
})

// Filled from the API; views read them reactively
export const movies = reactive<Movie[]>([])
export const genres = reactive<string[]>([])

export function upsertMovie(movieDto: MovieDTO) {
  const updated = toMovie(movieDto)
  const index = movies.findIndex((movie) => movie.id === updated.id)
  if (index < 0) movies.push(updated)
  else movies.splice(index, 1, updated)
}

let loading: Promise<void> | null = null

/** Loads movies and genres once; later calls wait for the same request. */
export function loadMovies(): Promise<void> {
  loading ??= Promise.all([
    api<MovieDTO[]>('GET', '/api/movies'),
    api<string[]>('GET', '/api/movies/genres'),
  ])
    .then(([list, names]) => {
      movies.splice(0, movies.length, ...list.map(toMovie))
      genres.splice(0, genres.length, ...names)
    })
    .catch((e) => {
      loading = null   // try again next time
      console.error('Nepavyko įkelti filmų:', e)
      if (MOCK && !movies.length) {   // demo content for the admin windows when no backend is running
        movies.splice(0, 0, ...MOCK_MOVIES.map(toMovie))
        genres.splice(0, genres.length, ...MOCK_GENRES.map((g) => g.name))
      }
    })
  return loading
}

export const findMovie = (id: unknown) => movies.find((m) => m.id === Number(id))
export const meta = (m: Movie) =>
  `${m.genre ?? 'Žanras'} · ${m.year ?? 'Metai'}`

/** Films picked for the logged-in user, best match first. */
export const getRecommendations = async () => (await api<MovieDTO[]>('GET', '/api/recommendations')).map(toMovie)

/** Updates the average shown for a movie after the user rated it. */
export function setAverage(id: number, average: number | null) {
  const movie = findMovie(id)
  if (movie) movie.rating = average ?? undefined
}

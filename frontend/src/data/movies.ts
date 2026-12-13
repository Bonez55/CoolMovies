export interface Movie { id: number; title: string; genre?: string; year?: number; duration?: number; rating?: number }

// Replaced by the films from the database when the app starts (loadMovies)
export const movies: Movie[] = [1, 2, 3].map((id) => ({ id, title: `Filmo pavadinimas ${id}` }))
export const genres = ['drama', 'komedija', 'trileris']

export const findMovie = (id: unknown) => movies.find((m) => m.id === Number(id))
export const meta = (m: Movie) =>
  `${m.genre ?? 'Žanras'} · ${m.year ?? 'Metai'} · ${m.duration ? `${m.duration} min.` : 'Trukmė'}`

export async function loadMovies() {
  try {
    const response = await fetch('/api/movies')
    if (!response.ok) return
    const data: { id: number; title: string; releaseYear: number }[] = await response.json()
    movies.splice(0, movies.length, ...data.map((m) => ({ id: m.id, title: m.title, year: m.releaseYear })))
  } catch { /* backend unreachable: keep the sample films */ }
}

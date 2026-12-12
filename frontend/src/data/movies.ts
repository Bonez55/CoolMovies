import { reactive } from 'vue'

export interface Movie { id: number; title: string; genre?: string; year?: number; duration?: number; rating?: number }

// Sample data until the Spring Boot API exists
export const movies: Movie[] = [1, 2, 3].map((id) => ({ id, title: `Filmo pavadinimas ${id}` }))
export const favorites = reactive(new Set<number>([1, 2, 3]))
export const genres = ['drama', 'komedija', 'trileris']

export const findMovie = (id: unknown) => movies.find((m) => m.id === Number(id))
export const meta = (m: Movie) =>
  `${m.genre ?? 'Žanras'} · ${m.year ?? 'Metai'} · ${m.duration ? `${m.duration} min.` : 'Trukmė'}`

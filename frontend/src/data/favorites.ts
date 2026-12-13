import type { Ref } from 'vue'
import type { Router } from 'vue-router'
import { authRequest, isLoggedIn } from './auth'
import type { Movie } from './movies'

interface MovieDto { id: number; title: string; releaseYear: number }

const toMovies = (list: MovieDto[]): Movie[] => list.map((m) => ({ id: m.id, title: m.title, year: m.releaseYear }))

export const loadFavorites = async () => toMovies(await authRequest('/api/favorites'))
export const addFavorite = async (id: number) => toMovies(await authRequest(`/api/favorites/${id}`, { method: 'POST' }))
export const removeFavorite = async (id: number) => toMovies(await authRequest(`/api/favorites/${id}`, { method: 'DELETE' }))

// The „Į mėgstamus“ button: add, then show the updated list
export function useAddFavorite(router: Router, error: Ref<string>) {
  return async (id: number) => {
    error.value = ''
    if (!isLoggedIn.value) return router.push('/prisijungimas')
    try {
      await addFavorite(id)
      await router.push('/megstami')
    } catch (e) {
      if (!isLoggedIn.value) await router.push('/prisijungimas')
      else error.value = (e as Error).message
    }
  }
}

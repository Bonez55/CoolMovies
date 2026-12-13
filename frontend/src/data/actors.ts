import { reactive } from 'vue'
import { MOCK } from './mockMode'
import { MOCK_ACTORS, unsupported } from './adminMock'
import { movies } from './movies'

export interface Actor {
  id: number
  name: string
  biography: string | null
}

export interface ActorInput {
  name: string
  biography: string
}

/*
 * Backend check: only POST /api/moderator/movies/{movieId}/actors/{actorId} exists (assigns an
 * existing actor to a film). There is no way to list, create or edit actors, so these calls
 * only work in mock mode. Needed on the backend: GET/POST /api/admin/actors, GET/PUT /api/admin/actors/{id}.
 */
const store = reactive<Actor[]>(MOCK_ACTORS.map((a) => ({ ...a })))
const find = (id: number) => store.find((a) => a.id === id)

export const loadActors = async (): Promise<Actor[]> => (MOCK ? [...store] : unsupported())

export async function getActor(id: number): Promise<Actor> {
  if (!MOCK) return unsupported()
  const actor = find(id)
  if (!actor) throw new Error('Aktorius nerastas')
  return { ...actor }
}

export async function createActor(input: ActorInput): Promise<Actor> {
  if (!MOCK) return unsupported()
  const actor = { id: Math.max(0, ...store.map((a) => a.id)) + 1, name: input.name, biography: input.biography || null }
  store.push(actor)
  return { ...actor }
}

export async function updateActor(id: number, input: ActorInput): Promise<Actor> {
  if (!MOCK) return unsupported()
  const actor = find(id)
  if (!actor) throw new Error('Aktorius nerastas')
  actor.name = input.name
  actor.biography = input.biography || null
  return { ...actor }
}

/** Titles of the catalogue films this actor appears in (the movie list already carries cast names). */
export const filmographyOf = (name: string) =>
  movies.filter((m) => m.actors?.includes(name)).map((m) => m.title)

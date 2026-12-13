import { computed, ref, watch } from 'vue'

interface Session { email: string; token: string }

const KEY = 'session'

function read(): Session | null {
  try { return JSON.parse(localStorage.getItem(KEY) ?? 'null') } catch { return null }
}

const session = ref<Session | null>(read())

watch(session, (value) => {
  try {
    if (value) localStorage.setItem(KEY, JSON.stringify(value))
    else localStorage.removeItem(KEY)
  } catch { /* storage unavailable */ }
})

export const isLoggedIn = computed(() => session.value !== null)

export function logout() {
  session.value = null
}

const unreachable = 'Nepavyko pasiekti serverio. Bandykite dar kartą.'

// The backend answers errors with a plain text message meant for the user
async function request(path: string, init?: RequestInit) {
  try {
    return await fetch(path, init)
  } catch {
    throw new Error(unreachable)
  }
}

async function post(path: string, body: object) {
  const response = await request(path, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(body),
  })
  if ([400, 401, 409].includes(response.status)) throw new Error(await response.text())
  if (!response.ok) throw new Error(unreachable)
  return response.json()
}

// Requests of a logged-in user. An expired or unknown token ends the session.
export async function authRequest(path: string, init: RequestInit = {}) {
  const response = await request(path, {
    ...init,
    headers: { ...init.headers, Authorization: `Bearer ${session.value?.token}` },
  })
  if (response.status === 401 || response.status === 403) {
    logout()
    throw new Error('Sesija baigėsi. Prisijunkite iš naujo.')
  }
  if ([400, 409, 503].includes(response.status)) throw new Error(await response.text())
  if (!response.ok) throw new Error(unreachable)
  return response.json()
}

/**
 * Calls the backend API, sending the login token when there is one.
 * The backend answers errors with a plain text message meant for the user.
 */
export async function api<T = unknown>(method: string, path: string, body?: unknown, rawText = false): Promise<T> {
  const headers: Record<string, string> = {}
  // rawText: the body is a plain string that the server reads as-is (e.g. @RequestBody String)
  if (body !== undefined) headers['Content-Type'] = rawText ? 'text/plain;charset=UTF-8' : 'application/json'
  if (session.value) headers.Authorization = `Bearer ${session.value.token}`

  let response: Response
  try {
    response = await fetch(path, { method, headers, body: body === undefined ? undefined : rawText ? String(body) : JSON.stringify(body) })
  } catch {
    throw new Error(unreachable)
  }
  // The token expired or the server was restarted: the user has to log in again
  if (response.status === 401 && session.value) logout()

  const text = await response.text()
  if (!response.ok) {
    const isMessage = text && text.length < 300 && !text.trimStart().startsWith('<') && !text.trimStart().startsWith('{')
    throw new Error(isMessage ? text : unreachable)
  }
  if (!text) return undefined as T
  try { return JSON.parse(text) as T } catch { return text as T }
}


export async function login(email: string, password: string) {
  const data = await post('/api/auth/login', { email, password })
  session.value = { email: data.email, token: data.token }
}

export async function register(username: string, email: string, password: string): Promise<string> {
  const data = await post('/api/auth/register', { username, email, password })
  return data.message
}

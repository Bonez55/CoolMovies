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

// The backend answers errors with a plain text message meant for the user
async function post(path: string, body: object) {
  const unreachable = 'Nepavyko pasiekti serverio. Bandykite dar kartą.'
  let response: Response
  try {
    response = await fetch(path, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(body),
    })
  } catch {
    throw new Error(unreachable)
  }
  if ([400, 401, 409].includes(response.status)) throw new Error(await response.text())
  if (!response.ok) throw new Error(unreachable)
  return response.json()
}

export async function login(email: string, password: string) {
  const data = await post('/api/auth/login', { email, password })
  session.value = { email: data.email, token: data.token }
}

export async function register(username: string, email: string, password: string): Promise<string> {
  const data = await post('/api/auth/register', { username, email, password })
  return data.message
}

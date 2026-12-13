import { ref, watch } from 'vue'

// Demo only: replace with real authentication once the backend login exists.
function read() {
  try { return localStorage.getItem('loggedIn') === '1' } catch { return false }
}

export const isLoggedIn = ref(read())

watch(isLoggedIn, (value) => {
  try { localStorage.setItem('loggedIn', value ? '1' : '0') } catch { /* storage unavailable */ }
})

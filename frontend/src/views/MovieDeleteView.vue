<script setup lang="ts">
import { computed, ref } from 'vue'
import { useRouter } from 'vue-router'
import AdminTitle from '../components/AdminTitle.vue'
import { deleteCatalogMovie } from '../data/catalogAdmin' // Pakeiskite importą
import { movies } from '../data/movies'

const router = useRouter()
const selectedId = ref<number | undefined>(movies[0]?.id)
const selectedMovie = computed(() => movies.find((movie) => movie.id === selectedId.value))
const error = ref('')
const busy = ref(false)

// Pervadiname funkciją ir pranešimus
async function deleteMovie() {
  if (busy.value || !selectedMovie.value) return

  // 3 žingsnis iš sekų diagramos: Patvirtinimo pranešimas
  if (!window.confirm(`Ar tikrai norite ištrinti filmą „${selectedMovie.value.title}“? Visi susiję komentarai ir vertinimai bus ištrinti.`)) return

  error.value = ''
  busy.value = true
  try {
    const movieId = selectedMovie.value.id
    await deleteCatalogMovie(movieId) // Iškviečiame trynimo API

    const index = movies.findIndex((movie) => movie.id === movieId)
    if (index >= 0) movies.splice(index, 1)

    // 8 žingsnis: Pranešimas apie sėkmę
    alert('Filmas sėkmingai ištrintas!') // Arba naudokite gražų pranešimą
    await router.push('/administravimas')
  } catch (e) {
    error.value = (e as Error).message
  } finally {
    busy.value = false
  }
}
</script>

<template>
  <!-- Pakeistas pavadinimas -->
  <AdminTitle title="Filmo ištrynimo forma" />
  <p class="mb-5 text-muted">Filmas ir visi su juo susiję duomenys bus negrįžtamai ištrinti.</p>

  <label v-if="movies.length" class="mb-6 block font-semibold">
    Pasirinkite filmą šalinimui
    <select v-model.number="selectedId" class="input mt-2">
      <option v-for="movie in movies" :key="movie.id" :value="movie.id">{{ movie.title }}</option>
    </select>
  </label>
  <p v-else class="card mb-6 p-5 text-muted">Kataloge nėra filmų, kuriuos būtų galima ištrinti.</p>

  <p v-if="error" class="mb-5 font-semibold text-red-700" role="alert">{{ error }}</p>

  <div class="form-actions">
    <!-- Mygtukas "Ištrinti" -->
    <button class="btn btn-primary" :disabled="!selectedMovie || busy" @click="deleteMovie">Ištrinti filmą</button>
    <button class="btn" :disabled="busy" @click="router.back()">Atšaukti</button>
  </div>
</template>
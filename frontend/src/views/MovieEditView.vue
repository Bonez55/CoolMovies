<script setup lang="ts">
import { computed, onMounted, ref } from 'vue'
import { useRouter } from 'vue-router'
import AdminTitle from '../components/AdminTitle.vue'
import MovieForm from '../components/MovieForm.vue'
import { loadCatalogGenres, updateCatalogMovie, type GenreOption, type MovieInput } from '../data/catalogAdmin'
import { movies, upsertMovie } from '../data/movies'

const router = useRouter()
const genres = ref<GenreOption[]>([])
const selectedId = ref<number | undefined>()
const selectedMovie = computed(() => movies.find((movie) => movie.id === selectedId.value))
const initial = computed<MovieInput | undefined>(() => {
  const movie = selectedMovie.value
  if (!movie) return undefined
  return {
    title: movie.title,
    releaseYear: movie.year ?? new Date().getFullYear(),
    description: movie.description ?? '',
    posterUrl: movie.posterUrl ?? '',
    genreIds: movie.genreIds ?? [],
  }
})
const error = ref('')
const busy = ref(false)

onMounted(async () => {
  selectedId.value = movies[0]?.id
  try {
    genres.value = await loadCatalogGenres()
  } catch (e) {
    error.value = (e as Error).message
  }
})

async function save(form: MovieInput) {
  if (busy.value || !selectedMovie.value) return
  error.value = ''
  busy.value = true
  try {
    upsertMovie(await updateCatalogMovie(selectedMovie.value.id, form))
    await router.push('/administravimas')
  } catch (e) {
    error.value = (e as Error).message
  } finally {
    busy.value = false
  }
}
</script>

<template>
  <AdminTitle title="Filmo koregavimo forma" />
  <label v-if="movies.length" class="mb-6 block font-semibold">
    Pasirinkite filmą
    <select v-model.number="selectedId" class="input mt-2">
      <option v-for="movie in movies" :key="movie.id" :value="movie.id">{{ movie.title }}</option>
    </select>
  </label>
  <p v-else class="card mb-6 p-5 text-muted">Kataloge nėra filmų, kuriuos būtų galima redaguoti.</p>
  <p v-if="error" class="mb-5 font-semibold text-red-700" role="alert">{{ error }}</p>
  <MovieForm
    v-if="selectedMovie"
    :key="selectedMovie.id"
    :genres="genres"
    :initial="initial"
    submit-label="Išsaugoti pakeitimus"
    name-placeholder="Filmo pavadinimas"
    @submit="save"
    @cancel="router.back()"
  />
</template>

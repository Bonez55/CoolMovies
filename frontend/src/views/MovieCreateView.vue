<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { useRouter } from 'vue-router'
import AdminTitle from '../components/AdminTitle.vue'
import MovieForm from '../components/MovieForm.vue'
import { createCatalogMovie, loadCatalogGenres, type GenreOption, type MovieInput } from '../data/catalogAdmin'
import { upsertMovie } from '../data/movies'

const router = useRouter()
const genres = ref<GenreOption[]>([])
const error = ref('')
const busy = ref(false)

onMounted(async () => {
  try {
    genres.value = await loadCatalogGenres()
  } catch (e) {
    error.value = (e as Error).message
  }
})

async function save(form: MovieInput) {
  if (busy.value) return
  error.value = ''
  busy.value = true
  try {
    upsertMovie(await createCatalogMovie(form))
    await router.push('/administravimas')
  } catch (e) {
    error.value = (e as Error).message
  } finally {
    busy.value = false
  }
}
</script>

<template>
  <AdminTitle title="Filmo pridėjimo forma" />
  <p v-if="error" class="mb-5 font-semibold text-red-700" role="alert">{{ error }}</p>
  <MovieForm
    :genres="genres"
    submit-label="Pridėti filmą"
    name-placeholder="Įveskite filmo pavadinimą"
    @submit="save"
    @cancel="router.back()"
  />
</template>

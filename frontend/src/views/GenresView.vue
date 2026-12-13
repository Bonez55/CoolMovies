<script setup lang="ts">
import { onMounted, ref } from 'vue'
import AdminTitle from '../components/AdminTitle.vue'
import DataTable from '../components/DataTable.vue'
import {
  createCatalogGenre,
  deleteCatalogGenre,
  loadCatalogGenres,
  updateCatalogGenre,
  type GenreOption,
} from '../data/catalogAdmin'
import { genres as filterGenres } from '../data/movies'

const name = ref('')
const error = ref('')
const genres = ref<GenreOption[]>([])
const busy = ref(false)

onMounted(async () => {
  try {
    genres.value = await loadCatalogGenres()
    filterGenres.splice(0, filterGenres.length, ...genres.value.map((genre) => genre.name))
  } catch (e) {
    error.value = (e as Error).message
  }
})

async function add() {
  const value = name.value.trim()
  if (!value) {
    error.value = 'Įveskite žanro pavadinimą.'
    return
  }
  error.value = ''
  busy.value = true
  try {
    genres.value.push(await createCatalogGenre(value))
    filterGenres.splice(0, filterGenres.length, ...genres.value.map((genre) => genre.name))
    name.value = ''
  } catch (e) {
    error.value = (e as Error).message
  } finally {
    busy.value = false
  }
}

async function rename(genre: GenreOption) {
  error.value = ''
  busy.value = true
  try {
    const updated = await updateCatalogGenre(genre.id, genre.name.trim())
    Object.assign(genre, updated)
    filterGenres.splice(0, filterGenres.length, ...genres.value.map((item) => item.name))
  } catch (e) {
    error.value = (e as Error).message
  } finally {
    busy.value = false
  }
}

async function remove(genre: GenreOption) {
  if (!window.confirm(`Ištrinti žanrą „${genre.name}“?`)) return
  error.value = ''
  busy.value = true
  try {
    await deleteCatalogGenre(genre.id)
    genres.value = genres.value.filter((item) => item.id !== genre.id)
    filterGenres.splice(0, filterGenres.length, ...genres.value.map((item) => item.name))
  } catch (e) {
    error.value = (e as Error).message
  } finally {
    busy.value = false
  }
}
</script>

<template>
  <AdminTitle title="Žanrų valdymo langas" />

  <form class="mb-6 grid gap-4 sm:grid-cols-[1fr_auto]" @submit.prevent="add">
    <input v-model="name" class="input" type="text" maxlength="255" placeholder="Įveskite žanro pavadinimą" aria-label="Žanro pavadinimas" required />
    <button type="submit" class="btn btn-primary" :disabled="busy">Pridėti žanrą</button>
  </form>
  <p v-if="error" class="mb-5 font-semibold text-red-700" role="alert">{{ error }}</p>

  <DataTable>
    <thead>
      <tr><th>Žanro pavadinimas</th><th>Veiksmai</th></tr>
    </thead>
    <tbody>
      <tr v-for="genre in genres" :key="genre.id">
        <td><input v-model="genre.name" class="input" maxlength="255" :aria-label="`Žanras: ${genre.name}`" /></td>
        <td class="flex flex-wrap gap-2">
          <button type="button" class="btn btn-primary" :disabled="busy" @click="rename(genre)">Išsaugoti</button>
          <button type="button" class="btn" :disabled="busy" @click="remove(genre)">Ištrinti</button>
        </td>
      </tr>
      <tr v-if="!genres.length"><td colspan="2" class="text-muted">Žanrų dar nėra.</td></tr>
    </tbody>
  </DataTable>
</template>

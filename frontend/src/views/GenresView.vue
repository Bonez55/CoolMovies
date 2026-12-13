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
const successMessage = ref('')
const genres = ref<GenreOption[]>([])
const busy = ref(false)

// NAUJAS: Kintamasis, kuris saugos klaidos pranešimą (su filmais) modaliniame lange
const deleteErrorModal = ref('')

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
  successMessage.value = ''
  busy.value = true
  try {
    genres.value.push(await createCatalogGenre(value))
    filterGenres.splice(0, filterGenres.length, ...genres.value.map((genre) => genre.name))
    name.value = ''
    successMessage.value = 'Žanras sėkmingai sukurtas!'
  } catch (e) {
    error.value = (e as Error).message
  } finally {
    busy.value = false
  }
}

async function rename(genre: GenreOption) {
  error.value = ''
  successMessage.value = ''
  busy.value = true
  try {
    const updated = await updateCatalogGenre(genre.id, genre.name.trim())
    Object.assign(genre, updated)
    filterGenres.splice(0, filterGenres.length, ...genres.value.map((item) => item.name))
    successMessage.value = 'Žanras sėkmingai atnaujintas!'
  } catch (e) {
    error.value = (e as Error).message
  } finally {
    busy.value = false
  }
}

async function remove(genre: GenreOption) {
  if (!window.confirm(`Ištrinti žanrą „${genre.name}“?`)) return

  error.value = ''
  successMessage.value = ''
  deleteErrorModal.value = '' // Išvalome seną klaidą
  busy.value = true

  try {
    await deleteCatalogGenre(genre.id)
    genres.value = genres.value.filter((item) => item.id !== genre.id)
    filterGenres.splice(0, filterGenres.length, ...genres.value.map((item) => item.name))
    successMessage.value = 'Žanras sėkmingai ištrintas!'
  } catch (e) {
    // Jei įvyko klaida (žanras naudojamas), atidarome modalinį langą
    deleteErrorModal.value = (e as Error).message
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

  <p v-if="error" class="mb-5 p-3 bg-red-100 text-red-700 rounded font-semibold" role="alert">{{ error }}</p>
  <p v-if="successMessage" class="mb-5 p-3 bg-green-100 text-green-700 rounded font-semibold">{{ successMessage }}</p>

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

  <!-- ======================================================= -->
  <!-- SUSIJUSIŲ FILMŲ SĄRAŠO LANGAS (Kai negalima ištrinti)   -->
  <!-- ======================================================= -->
  <div v-if="deleteErrorModal" class="fixed inset-0 flex items-center justify-center bg-black bg-opacity-50 z-50">
    <div class="bg-white p-6 rounded-lg shadow-xl max-w-lg w-full">
      <div class="flex items-center gap-3 mb-4 text-red-600">
        <svg xmlns="http://www.w3.org/2000/svg" class="h-8 w-8" fill="none" viewBox="0 0 24 24" stroke="currentColor">
          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 9v2m0 4h.01m-6.938 4h13.856c1.54 0 2.502-1.667 1.732-3L13.732 4c-.77-1.333-2.694-1.333-3.464 0L3.34 16c-.77 1.333.192 3 1.732 3z" />
        </svg>
        <h3 class="text-xl font-bold">Negalima ištrinti žanro</h3>
      </div>

      <!-- Čia atvaizduojamas klaidos tekstas su filmų sąrašu -->
      <p class="mb-6 text-gray-700 whitespace-pre-wrap">{{ deleteErrorModal }}</p>

      <div class="flex justify-end">
        <button
          @click="deleteErrorModal = ''"
          class="px-4 py-2 bg-gray-200 rounded hover:bg-gray-300 font-semibold"
        >
          Supratau
        </button>
      </div>
    </div>
  </div>
</template>
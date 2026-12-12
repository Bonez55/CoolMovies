<script setup lang="ts">
import { ref } from 'vue'
import AdminTitle from '../components/AdminTitle.vue'
import DataTable from '../components/DataTable.vue'

const name = ref('')
const error = ref('')
const genres = ref(['Pavyzdinis žanras 1', 'Pavyzdinis žanras 2', 'Pavyzdinis žanras 3', 'Pavyzdinis žanras 4'])

function add() {
  const value = name.value.trim()
  if (!value) { error.value = 'Įveskite žanro pavadinimą.'; return }
  error.value = ''
  genres.value.push(value)
  name.value = ''
}
</script>

<template>
  <AdminTitle title="Žanrų valdymo langas" />

  <form class="mb-6 grid gap-4 sm:grid-cols-[1fr_auto]" @submit.prevent="add">
    <input class="input" v-model="name" type="text" placeholder="Įveskite žanro pavadinimą" aria-label="Žanro pavadinimas" />
    <button type="submit" class="btn btn-primary">Pridėti žanrą</button>
  </form>
  <p v-if="error" class="mt-4 font-semibold text-red-700" role="alert">{{ error }}</p>

  <DataTable>
    <thead>
      <tr><th>Žanro pavadinimas</th><th>Filmų skaičius</th><th>Būsena</th></tr>
    </thead>
    <tbody>
      <tr v-for="g in genres" :key="g">
        <td>{{ g }}</td>
        <td class="text-muted">—</td>
        <td class="text-muted">Pavyzdinis įrašas</td>
      </tr>
    </tbody>
  </DataTable>

  <button type="button" class="btn btn-primary mt-6">Išsaugoti pakeitimus</button>
</template>


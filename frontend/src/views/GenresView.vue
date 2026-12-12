<script setup lang="ts">
import { ref } from 'vue'
import AdminTitle from '../../components/AdminTitle.vue'
import DataTable from '../../components/DataTable.vue'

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

  <form class="add" @submit.prevent="add">
    <input v-model="name" type="text" placeholder="Įveskite žanro pavadinimą" aria-label="Žanro pavadinimas" />
    <button type="submit" class="btn btn-primary">Pridėti žanrą</button>
  </form>
  <p v-if="error" class="form-message" role="alert">{{ error }}</p>

  <DataTable class="table">
    <thead>
      <tr><th>Žanro pavadinimas</th><th>Filmų skaičius</th><th>Būsena</th></tr>
    </thead>
    <tbody>
      <tr v-for="g in genres" :key="g">
        <td>{{ g }}</td>
        <td class="muted">—</td>
        <td class="muted">Pavyzdinis įrašas</td>
      </tr>
    </tbody>
  </DataTable>

  <button type="button" class="btn save">Išsaugoti pakeitimus</button>
</template>

<style scoped>
.add { display: grid; grid-template-columns: 1fr 336px; gap: 24px; margin-bottom: 40px; }
input { height: 48px; padding: 0 16px; border: 1px solid var(--border); background: #fff; color: var(--text); font: inherit; min-width: 0; }
input::placeholder { color: var(--muted); }
.form-message { margin: -24px 0 24px; }
.muted { color: var(--muted); }
.save { margin-top: 32px; min-width: 267px; }
@media (max-width: 700px) { .add { grid-template-columns: 1fr; } }
</style>

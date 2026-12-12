<script setup lang="ts">
import { reactive, ref } from 'vue'
import AdminTitle from '../components/AdminTitle.vue'
import DataTable from '../components/DataTable.vue'

const form = reactive({ name: '', bio: '' })
const error = ref('')
const actors = ref([1, 2, 3, 4].map((n) => ({
  id: n,
  name: `Aktoriaus vardas ${n}`,
  bio: 'Pavyzdinis biografijos tekstas...',
})))

function save() {
  const name = form.name.trim()
  if (!name) { error.value = 'Įveskite aktoriaus vardą ir pavardę.'; return }
  error.value = ''
  actors.value.push({ id: Date.now(), name, bio: form.bio.trim() || '—' })
  form.name = form.bio = ''
}
</script>

<template>
  <AdminTitle title="Aktorių tvarkymo langas" />

  <h2 class="mb-6 text-xl font-bold">Aktoriaus duomenys</h2>
  <form class="mb-6 grid gap-4 md:grid-cols-[1fr_1fr_auto]" @submit.prevent="save">
    <input class="input" v-model="form.name" type="text" placeholder="Vardas ir pavardė" aria-label="Vardas ir pavardė" />
    <input class="input" v-model="form.bio" type="text" placeholder="Trumpa biografija" aria-label="Trumpa biografija" />
    <button type="submit" class="btn btn-primary">Išsaugoti aktorių</button>
  </form>
  <p v-if="error" class="mb-4 font-semibold text-red-700" role="alert">{{ error }}</p>

  <DataTable>
    <thead>
      <tr><th>Aktorius</th><th>Biografija</th><th>Filmografija</th></tr>
    </thead>
    <tbody>
      <tr v-for="a in actors" :key="a.id">
        <td>{{ a.name }}</td>
        <td class="text-muted">{{ a.bio }}</td>
        <td class="text-muted">Filmų sąrašo vieta</td>
      </tr>
    </tbody>
  </DataTable>
</template>


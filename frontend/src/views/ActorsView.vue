<script setup lang="ts">
import { reactive, ref } from 'vue'
import AdminTitle from '../../components/AdminTitle.vue'
import DataTable from '../../components/DataTable.vue'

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

  <h2>Aktoriaus duomenys</h2>
  <form class="add" @submit.prevent="save">
    <input v-model="form.name" type="text" placeholder="Vardas ir pavardė" aria-label="Vardas ir pavardė" />
    <input v-model="form.bio" type="text" placeholder="Trumpa biografija" aria-label="Trumpa biografija" />
    <button type="submit" class="btn btn-primary">Išsaugoti aktorių</button>
  </form>
  <p v-if="error" class="form-message" role="alert">{{ error }}</p>

  <DataTable>
    <thead>
      <tr><th>Aktorius</th><th>Biografija</th><th>Filmografija</th></tr>
    </thead>
    <tbody>
      <tr v-for="a in actors" :key="a.id">
        <td>{{ a.name }}</td>
        <td class="muted">{{ a.bio }}</td>
        <td class="muted">Filmų sąrašo vieta</td>
      </tr>
    </tbody>
  </DataTable>
</template>

<style scoped>
h2 { font-size: 22px; }
.add { display: grid; grid-template-columns: 1fr 1.05fr 263px; gap: 24px; margin: 24px 0 40px; }
input { height: 48px; padding: 0 16px; border: 1px solid var(--border); background: #fff; color: var(--text); font: inherit; min-width: 0; }
input::placeholder { color: var(--muted); }
.form-message { margin: -24px 0 24px; }
.muted { color: var(--muted); }
@media (max-width: 900px) { .add { grid-template-columns: 1fr; gap: 16px; } }
</style>

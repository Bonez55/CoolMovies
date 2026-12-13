<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import AdminTitle from '../components/AdminTitle.vue'
import DataTable from '../components/DataTable.vue'
import { createActor, filmographyOf, loadActors, type Actor } from '../data/actors'

const form = reactive({ name: '', biography: '' })
const actors = ref<Actor[]>([])
const error = ref('')
const loading = ref(true)
const busy = ref(false)

onMounted(async () => {
  try {
    actors.value = await loadActors()
  } catch (e) {
    error.value = (e as Error).message
  } finally {
    loading.value = false
  }
})

async function save() {
  const name = form.name.trim()
  if (!name) { error.value = 'Įveskite aktoriaus vardą ir pavardę.'; return }
  if (busy.value) return
  error.value = ''
  busy.value = true
  try {
    actors.value.push(await createActor({ name, biography: form.biography.trim() }))
    form.name = form.biography = ''
  } catch (e) {
    error.value = (e as Error).message
  } finally {
    busy.value = false
  }
}
</script>

<template>
  <AdminTitle title="Aktorių tvarkymo langas" />

  <h2 class="mb-6 text-xl font-bold">Naujas aktorius</h2>
  <form class="mb-6 grid gap-4 md:grid-cols-[1fr_1fr_auto]" @submit.prevent="save">
    <input class="input" v-model="form.name" type="text" maxlength="255" placeholder="Vardas ir pavardė" aria-label="Vardas ir pavardė" />
    <input class="input" v-model="form.biography" type="text" placeholder="Trumpa biografija" aria-label="Trumpa biografija" />
    <button type="submit" class="btn btn-primary" :disabled="busy">Išsaugoti aktorių</button>
  </form>
  <p v-if="error" class="mb-4 font-semibold text-red-700" role="alert">{{ error }}</p>

  <p v-if="loading" class="text-muted">Kraunama...</p>
  <DataTable v-else>
    <thead>
      <tr><th>Aktorius</th><th>Biografija</th><th>Filmografija</th><th class="!text-center">Veiksmas</th></tr>
    </thead>
    <tbody>
      <tr v-for="a in actors" :key="a.id">
        <td class="font-semibold">{{ a.name }}</td>
        <td class="text-muted">{{ a.biography || '—' }}</td>
        <td class="text-muted">{{ filmographyOf(a.name).join(', ') || '—' }}</td>
        <td class="text-center">
          <RouterLink :to="`/administravimas/aktoriai/${a.id}/koreguoti`" class="btn">Koreguoti</RouterLink>
        </td>
      </tr>
      <tr v-if="!actors.length"><td colspan="4" class="text-muted">Aktorių dar nėra.</td></tr>
    </tbody>
  </DataTable>
</template>

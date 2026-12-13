<script setup lang="ts">
import { computed, onMounted, ref } from 'vue'
import AdminTitle from '../components/AdminTitle.vue'
import DataTable from '../components/DataTable.vue'
import SelectBox from '../components/SelectBox.vue'
import { isHidden, loadFlaggedComments, movieTitle, type ModComment } from '../data/moderation'

const statuses = ['Matomas', 'Paslėptas']
const rows = ref<ModComment[]>([])
const loading = ref(true)
const error = ref('')
const query = ref('')
const reason = ref('')
const status = ref('')

onMounted(async () => {
  try {
    rows.value = await loadFlaggedComments()
  } catch (e) {
    error.value = (e as Error).message
  } finally {
    loading.value = false
  }
})

const reasons = computed(() => [...new Set(rows.value.map((r) => r.reason).filter((r): r is string => !!r))])
const label = (c: ModComment) => `${c.username} · ${movieTitle(c)}`
const filtered = computed(() => {
  const q = query.value.trim().toLowerCase()
  return rows.value.filter((r) =>
    (!q || label(r).toLowerCase().includes(q) || r.text.toLowerCase().includes(q)) &&
    (!reason.value || r.reason === reason.value) &&
    (!status.value || (isHidden(r) ? 'Paslėptas' : 'Matomas') === status.value),
  )
})
</script>

<template>
  <AdminTitle title="Netinkamų komentarų sąrašas" />

  <div class="mb-5 flex flex-wrap items-baseline justify-between gap-2 border-b border-line pb-3 text-muted [&_h2]:text-ink">
    <h2 class="text-xl font-bold">Pažymėti komentarai</h2>
    <span v-if="!loading && !error">Iš viso: {{ rows.length }}</span>
  </div>

  <div class="mb-5 grid gap-4 md:grid-cols-[2fr_1fr_1fr]">
    <input class="input" v-model="query" type="search" placeholder="Ieškoti pagal vartotoją, filmą ar tekstą" aria-label="Paieška" />
    <SelectBox v-model="reason" :options="reasons" placeholder="Priežastis: visos" />
    <SelectBox v-model="status" :options="statuses" placeholder="Būsena: visos" />
  </div>

  <p v-if="error" class="mb-4 font-semibold text-red-700" role="alert">{{ error }}</p>
  <p v-else-if="loading" class="text-muted">Kraunama...</p>
  <DataTable v-else strong>
    <thead>
      <tr><th>Komentaras</th><th>Priežastis</th><th>Būsena</th><th class="!text-center">Veiksmas</th></tr>
    </thead>
    <tbody>
      <tr v-for="r in filtered" :key="r.id">
        <td>
          <span class="block font-semibold">{{ label(r) }}</span>
          <span class="block max-w-xl truncate text-sm text-muted">{{ r.text }}</span>
        </td>
        <td class="text-muted">{{ r.reason || '—' }}</td>
        <td class="text-muted">{{ isHidden(r) ? 'Paslėptas' : 'Matomas' }}</td>
        <td class="text-center">
          <RouterLink :to="`/moderavimas/netinkami/${r.id}/slepimas`" class="btn min-w-28" :class="{ 'btn-primary': !isHidden(r) }">
            {{ isHidden(r) ? 'Rodyti' : 'Slėpti' }}
          </RouterLink>
        </td>
      </tr>
      <tr v-if="!filtered.length"><td colspan="4" class="text-muted">Komentarų pagal pasirinktus kriterijus nerasta.</td></tr>
    </tbody>
  </DataTable>
</template>

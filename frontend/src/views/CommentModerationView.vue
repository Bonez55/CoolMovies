<script setup lang="ts">
import { computed, onMounted, ref } from 'vue'
import AdminTitle from '../components/AdminTitle.vue'
import DataTable from '../components/DataTable.vue'
import SelectBox from '../components/SelectBox.vue'
import {
  formatDate, isHidden, loadFlaggedComments, loadPendingComments, movieTitle, type ModComment,
} from '../data/moderation'

// Two independent sections: a failure in one list must not hide the other
const pending = ref<ModComment[]>([])
const pendingLoading = ref(true)
const pendingError = ref('')

const flagged = ref<ModComment[]>([])
const flaggedLoading = ref(true)
const flaggedError = ref('')

const query = ref('')
const reason = ref('')
const status = ref('')
const statuses = ['Matomas', 'Paslėptas']

onMounted(() => {
  loadPendingComments()
    .then((r) => (pending.value = r))
    .catch((e: Error) => (pendingError.value = e.message))
    .finally(() => (pendingLoading.value = false))
  loadFlaggedComments()
    .then((r) => (flagged.value = r))
    .catch((e: Error) => (flaggedError.value = e.message))
    .finally(() => (flaggedLoading.value = false))
})

const reasons = computed(() => [...new Set(flagged.value.map((r) => r.reason).filter((r): r is string => !!r))])
const label = (c: ModComment) => `${c.username} · ${movieTitle(c)}`
const filtered = computed(() => {
  const q = query.value.trim().toLowerCase()
  return flagged.value.filter((r) =>
    (!q || label(r).toLowerCase().includes(q) || r.text.toLowerCase().includes(q)) &&
    (!reason.value || r.reason === reason.value) &&
    (!status.value || (isHidden(r) ? 'Paslėptas' : 'Matomas') === status.value),
  )
})
</script>

<template>
  <AdminTitle title="Komentarų moderavimo langas" />

  <section class="mb-12">
    <div class="mb-5 flex flex-wrap items-baseline justify-between gap-2 border-b border-line pb-3 text-muted [&_h2]:text-ink">
      <h2 class="text-xl font-bold">Peržiūros laukiantys komentarai</h2>
      <span v-if="!pendingLoading && !pendingError">Iš viso: {{ pending.length }}</span>
    </div>

    <p v-if="pendingError" class="mb-4 font-semibold text-red-700" role="alert">{{ pendingError }}</p>
    <p v-else-if="pendingLoading" class="text-muted">Kraunama...</p>
    <template v-else>
      <article class="card mb-4 flex flex-wrap items-center justify-between gap-4 p-5" v-for="c in pending" :key="c.id">
        <div class="min-w-0 flex-1">
          <h3 class="font-bold">{{ label(c) }}</h3>
          <p class="mt-1 text-sm text-muted">{{ formatDate(c.createdAt) }}</p>
          <p class="mt-2 text-muted">{{ c.text }}</p>
        </div>
        <RouterLink :to="`/moderavimas/komentarai/${c.id}/tvirtinimas`" class="btn btn-primary">Peržiūrėti ir tvirtinti</RouterLink>
      </article>
      <p v-if="!pending.length" class="card p-8 text-center text-muted">Peržiūros laukiančių komentarų nėra.</p>
    </template>
  </section>

  <section>
    <div class="mb-5 flex flex-wrap items-baseline justify-between gap-2 border-b border-line pb-3 text-muted [&_h2]:text-ink">
      <h2 class="text-xl font-bold">Pažymėti (netinkami) komentarai</h2>
      <span v-if="!flaggedLoading && !flaggedError">Iš viso: {{ flagged.length }}</span>
    </div>

    <div class="mb-5 grid gap-4 md:grid-cols-[2fr_1fr_1fr]">
      <input class="input" v-model="query" type="search" placeholder="Ieškoti pagal vartotoją, filmą ar tekstą" aria-label="Paieška" />
      <SelectBox v-model="reason" :options="reasons" placeholder="Priežastis: visos" />
      <SelectBox v-model="status" :options="statuses" placeholder="Būsena: visos" />
    </div>

    <p v-if="flaggedError" class="mb-4 font-semibold text-red-700" role="alert">{{ flaggedError }}</p>
    <p v-else-if="flaggedLoading" class="text-muted">Kraunama...</p>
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
            <RouterLink :to="`/moderavimas/komentarai/${r.id}/slepimas`" class="btn min-w-28" :class="{ 'btn-primary': !isHidden(r) }">
              {{ isHidden(r) ? 'Rodyti' : 'Slėpti' }}
            </RouterLink>
          </td>
        </tr>
        <tr v-if="!filtered.length"><td colspan="4" class="text-muted">Komentarų pagal pasirinktus kriterijus nerasta.</td></tr>
      </tbody>
    </DataTable>
  </section>
</template>

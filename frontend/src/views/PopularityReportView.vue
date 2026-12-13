<script setup lang="ts">
import { ref } from 'vue'
import AdminTitle from '../components/AdminTitle.vue'
import DataTable from '../components/DataTable.vue'
import { downloadText, loadPopularityReport, popularityCsv, type PopularityRow } from '../data/reports'

const rows = ref<PopularityRow[] | null>(null)
const generatedAt = ref('')
const busy = ref(false)
const error = ref('')

async function generate() {
  if (busy.value) return
  error.value = ''
  busy.value = true
  try {
    rows.value = await loadPopularityReport()
    generatedAt.value = new Date().toLocaleString('lt-LT', { dateStyle: 'medium', timeStyle: 'short' })
  } catch (e) {
    error.value = (e as Error).message
  } finally {
    busy.value = false
  }
}

const downloadCsv = () => rows.value && downloadText('populiarumo-ataskaita.csv', popularityCsv(rows.value))
// The browser's print dialog offers "Save as PDF"
const downloadPdf = () => window.print()
</script>

<template>
  <AdminTitle title="Populiarumo ataskaitos langas" />

  <h2 class="mb-5 text-xl font-bold print:hidden">Ataskaitos parametrai</h2>
  <form class="card mb-10 flex flex-wrap items-center justify-between gap-4 p-6 print:hidden" @submit.prevent="generate">
    <p class="text-muted">Filmai išrikiuoti pagal vidutinį vertinimą ir patvirtintų komentarų skaičių.</p>
    <button type="submit" class="btn btn-primary sm:min-w-56" :disabled="busy">Generuoti ataskaitą</button>
  </form>

  <p v-if="error" class="mb-4 font-semibold text-red-700" role="alert">{{ error }}</p>

  <template v-if="rows">
    <div class="mb-6 flex flex-wrap items-center justify-between gap-3">
      <h2 class="text-xl font-bold">Populiariausi filmai</h2>
      <span class="text-muted">Sugeneruota: {{ generatedAt }}</span>
    </div>

    <DataTable strong>
      <thead>
        <tr><th>Filmas</th><th>Vidurkis</th><th>Patvirtinti komentarai</th></tr>
      </thead>
      <tbody>
        <tr v-for="r in rows" :key="r.movieTitle">
          <td class="font-semibold">{{ r.movieTitle }}</td>
          <td class="text-muted">{{ r.averageRating !== null ? r.averageRating.toFixed(1) + ' / 10' : 'Nevertinta' }}</td>
          <td class="text-muted">{{ r.totalComments }}</td>
        </tr>
        <tr v-if="!rows.length"><td colspan="3" class="text-muted">Kataloge filmų nėra.</td></tr>
      </tbody>
    </DataTable>

    <div class="mt-6 flex flex-wrap items-center gap-3 print:hidden">
      <button type="button" class="btn" @click="downloadPdf">Atsisiųsti PDF</button>
      <button type="button" class="btn" :disabled="!rows.length" @click="downloadCsv">Atsisiųsti CSV</button>
    </div>
  </template>
  <p v-else-if="!busy" class="card p-8 text-center text-muted print:hidden">Sugeneruokite ataskaitą, kad pamatytumėte rezultatus.</p>
</template>

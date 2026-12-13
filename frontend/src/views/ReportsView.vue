<script setup lang="ts">
import { computed, ref } from 'vue'
import AdminTitle from '../components/AdminTitle.vue'
import DataTable from '../components/DataTable.vue'
import SelectBox from '../components/SelectBox.vue'
import { movies } from '../data/movies'

const types = ['Populiariausi filmai', 'Geriausiai įvertinti filmai', 'Daugiausia komentuoti filmai']
const periods = ['Paskutinės 7 dienos', 'Paskutinės 30 dienų', 'Paskutinės 90 dienų']
const formats = ['PDF', 'CSV']

const type = ref(types[0])
const period = ref(periods[1])
const format = ref(formats[0])
const rows = computed(() => movies.slice(0, 4))

const generate = () => console.log('Generuoti (demo):', { type: type.value, period: period.value, format: format.value })
const download = (kind: 'PDF' | 'CSV') => console.log('Atsisiųsti (demo):', kind)
</script>

<template>
  <AdminTitle title="Ataskaitų generavimo langas" />

  <h2 class="mb-5 text-xl font-bold">Ataskaitos parametrai</h2>
  <form class="card mb-10 p-6" @submit.prevent="generate">
    <div class="grid items-end gap-4 sm:grid-cols-2 lg:grid-cols-4">
      <SelectBox v-model="type" label="Ataskaitos tipas" :options="types" />
      <SelectBox v-model="period" label="Laikotarpis" :options="periods" />
      <SelectBox v-model="format" label="Formatas" :options="formats" />
      <button type="submit" class="btn btn-primary">Generuoti ataskaitą</button>
    </div>
    <p class="mt-4 text-sm text-muted">Ataskaita bus sugeneruota pagal peržiūras, vertinimus ir komentarus.</p>
  </form>

  <div class="mb-6 flex flex-wrap items-center justify-between gap-3">
    <h2 class="text-xl font-bold">Ataskaitos peržiūra</h2>
    <span class="text-muted">Laikotarpis: {{ period.toLowerCase() }}</span>
  </div>

  <DataTable strong>
    <thead>
      <tr><th>Filmas</th><th>Peržiūros</th><th>Vertinimai</th><th>Vidurkis</th></tr>
    </thead>
    <tbody>
      <tr v-for="m in rows" :key="m.id">
        <td>{{ m.title }}</td>
        <td class="text-muted">—</td>
        <td class="text-muted">—</td>
        <td class="text-muted">— / 10</td>
      </tr>
    </tbody>
  </DataTable>

  <div class="mt-6 flex flex-wrap items-center gap-3">
    <button type="button" class="btn" @click="download('PDF')">Atsisiųsti PDF</button>
    <button type="button" class="btn" @click="download('CSV')">Atsisiųsti CSV</button>
    <span class="text-sm text-muted">Ataskaitos maketas. Rodiklių duomenys nepateikti.</span>
  </div>
</template>


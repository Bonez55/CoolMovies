<script setup lang="ts">
import { ref } from 'vue'
import AdminTitle from '../../components/AdminTitle.vue'
import DataTable from '../../components/DataTable.vue'
import SelectBox from '../../components/SelectBox.vue'
import { movies } from '../../data/movies'

const types = ['Populiariausi filmai', 'Geriausiai įvertinti filmai', 'Daugiausia komentuoti filmai']
const periods = ['Paskutinės 7 dienos', 'Paskutinės 30 dienų', 'Paskutinės 90 dienų']
const formats = ['PDF', 'CSV']

const type = ref(types[0])
const period = ref(periods[1])
const format = ref(formats[0])
const rows = movies.slice(0, 4)

const generate = () => console.log('Generuoti (demo):', { type: type.value, period: period.value, format: format.value })
const download = (kind: 'PDF' | 'CSV') => console.log('Atsisiųsti (demo):', kind)
</script>

<template>
  <AdminTitle title="Ataskaitų generavimo langas" />

  <h2>Ataskaitos parametrai</h2>
  <form class="card" @submit.prevent="generate">
    <div class="params">
      <SelectBox v-model="type" label="Ataskaitos tipas" :options="types" />
      <SelectBox v-model="period" label="Laikotarpis" :options="periods" />
      <SelectBox v-model="format" label="Formatas" :options="formats" />
      <button type="submit" class="btn btn-primary">Generuoti ataskaitą</button>
    </div>
    <p class="note">Ataskaita bus sugeneruota pagal peržiūras, vertinimus ir komentarus.</p>
  </form>

  <div class="section-head">
    <h2>Ataskaitos peržiūra</h2>
    <span>Laikotarpis: {{ period.toLowerCase() }}</span>
  </div>

  <DataTable strong>
    <thead>
      <tr><th>Filmas</th><th>Peržiūros</th><th>Vertinimai</th><th>Vidurkis</th></tr>
    </thead>
    <tbody>
      <tr v-for="m in rows" :key="m.id">
        <td>{{ m.title }}</td>
        <td class="muted">—</td>
        <td class="muted">—</td>
        <td class="muted">— / 10</td>
      </tr>
    </tbody>
  </DataTable>

  <div class="downloads">
    <button type="button" class="btn" @click="download('PDF')">Atsisiųsti PDF</button>
    <button type="button" class="btn" @click="download('CSV')">Atsisiųsti CSV</button>
    <span class="note">Ataskaitos maketas. Rodiklių duomenys nepateikti.</span>
  </div>
</template>

<style scoped>
h2 { font-size: 22px; }
.card { background: #fff; border: 1px solid var(--border); padding: 24px 24px 28px; margin: 36px 0 40px; }
.params { display: grid; grid-template-columns: 1.45fr 1.45fr 1fr 1.25fr; gap: 24px; align-items: end; }
.params .btn { height: 48px; }
.note, .section-head span { color: var(--muted); font-size: 13px; }
.card .note { margin-top: 28px; }

.section-head { display: flex; flex-wrap: wrap; align-items: center; justify-content: space-between; gap: 8px; margin-bottom: 36px; }
.muted { color: var(--muted); }
.downloads { display: flex; flex-wrap: wrap; align-items: center; gap: 16px; margin-top: 36px; }
.downloads .btn { min-width: 174px; background: var(--bg); }
.downloads .note { margin-left: 8px; }

@media (max-width: 1100px) { .params { grid-template-columns: 1fr 1fr; } }
@media (max-width: 600px) { .params { grid-template-columns: 1fr; } }
</style>

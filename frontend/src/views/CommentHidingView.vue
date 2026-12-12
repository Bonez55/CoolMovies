<script setup lang="ts">
import { computed, ref } from 'vue'
import AdminTitle from '../components/AdminTitle.vue'
import DataTable from '../components/DataTable.vue'
import SelectBox from '../components/SelectBox.vue'

const reasons = ['Įžeidžianti kalba', 'Šlamštas', 'Spoileriai', 'Netinkamas turinys']
const statuses = ['Matomas', 'Paslėptas']

const seed = () => [
  { id: 1, reason: reasons[0], hidden: false },
  { id: 2, reason: reasons[1], hidden: false },
  { id: 3, reason: reasons[2], hidden: true },
  { id: 4, reason: reasons[3], hidden: false },
].map((r) => ({ ...r, label: `Vartotojo vardas ${r.id} · Filmo pavadinimas ${r.id}` }))

const rows = ref(seed())
const query = ref('')
const reason = ref('')
const status = ref('')

const filtered = computed(() => {
  const q = query.value.trim().toLowerCase()
  return rows.value.filter((r) =>
    (!q || r.label.toLowerCase().includes(q)) &&
    (!reason.value || r.reason === reason.value) &&
    (!status.value || (r.hidden ? 'Paslėptas' : 'Matomas') === status.value),
  )
})

const toggle = (row: { hidden: boolean }) => (row.hidden = !row.hidden)
const reset = () => (rows.value = seed())
const save = () => console.log('Paslėpti (demo):', rows.value.filter((r) => r.hidden).map((r) => r.id))
</script>

<template>
  <AdminTitle title="Netinkamų komentarų slėpimo langas" />

  <div class="mb-5 flex flex-wrap items-baseline justify-between gap-2 border-b border-line pb-3 text-muted [&_h2]:text-ink">
    <h2 class="text-xl font-bold">Pažymėti komentarai</h2>
    <span>Demonstraciniai įrašai</span>
  </div>

  <div class="mb-5 grid gap-4 md:grid-cols-[2fr_1fr_1fr]">
    <input class="input" v-model="query" type="search" placeholder="Ieškoti pagal vartotoją ar filmą" aria-label="Paieška" />
    <SelectBox v-model="reason" :options="reasons" placeholder="Priežastis: visos" />
    <SelectBox v-model="status" :options="statuses" placeholder="Būsena: visos" />
  </div>

  <DataTable strong>
    <thead>
      <tr><th>Komentaras</th><th>Priežastis</th><th>Būsena</th><th class="!text-center">Veiksmas</th></tr>
    </thead>
    <tbody>
      <tr v-for="r in filtered" :key="r.id">
        <td>{{ r.label }}</td>
        <td class="text-muted">{{ r.reason }}</td>
        <td class="text-muted">{{ r.hidden ? 'Paslėptas' : 'Matomas' }}</td>
        <td class="text-center">
          <button type="button" class="btn min-w-28" :class="{ 'btn-primary': !r.hidden }" @click="toggle(r)">
            {{ r.hidden ? 'Rodyti' : 'Slėpti' }}
          </button>
        </td>
      </tr>
      <tr v-if="!filtered.length"><td colspan="4" class="text-muted">Komentarų pagal pasirinktus kriterijus nerasta.</td></tr>
    </tbody>
  </DataTable>

  <div class="form-actions">
    <button type="button" class="btn btn-primary" @click="save">Išsaugoti pakeitimus</button>
    <button type="button" class="btn" @click="reset">Atšaukti</button>
  </div>
  <p class="mt-4 text-sm text-muted">Paslėpti komentarai nebus rodomi filmo puslapyje.</p>
</template>


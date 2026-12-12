<script setup lang="ts">
import { computed, ref } from 'vue'
import AdminTitle from '../../components/AdminTitle.vue'
import DataTable from '../../components/DataTable.vue'
import SelectBox from '../../components/SelectBox.vue'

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

  <div class="section-head">
    <h2>Pažymėti komentarai</h2>
    <span>Demonstraciniai įrašai</span>
  </div>

  <div class="filters">
    <input v-model="query" type="search" placeholder="Ieškoti pagal vartotoją ar filmą" aria-label="Paieška" />
    <SelectBox v-model="reason" :options="reasons" placeholder="Priežastis: visos" />
    <SelectBox v-model="status" :options="statuses" placeholder="Būsena: visos" />
  </div>

  <DataTable strong>
    <thead>
      <tr><th>Komentaras</th><th>Priežastis</th><th>Būsena</th><th class="center">Veiksmas</th></tr>
    </thead>
    <tbody>
      <tr v-for="r in filtered" :key="r.id">
        <td>{{ r.label }}</td>
        <td class="muted">{{ r.reason }}</td>
        <td class="muted">{{ r.hidden ? 'Paslėptas' : 'Matomas' }}</td>
        <td class="center">
          <button type="button" class="btn toggle" :class="r.hidden ? 'show' : 'btn-primary'" @click="toggle(r)">
            {{ r.hidden ? 'Rodyti' : 'Slėpti' }}
          </button>
        </td>
      </tr>
      <tr v-if="!filtered.length"><td colspan="4" class="muted">Komentarų pagal pasirinktus kriterijus nerasta.</td></tr>
    </tbody>
  </DataTable>

  <div class="form-actions">
    <button type="button" class="btn btn-primary" @click="save">Išsaugoti pakeitimus</button>
    <button type="button" class="btn" @click="reset">Atšaukti</button>
  </div>
  <p class="note">Paslėpti komentarai nebus rodomi filmo puslapyje.</p>
</template>

<style scoped>
.section-head { display: flex; flex-wrap: wrap; align-items: center; justify-content: space-between; gap: 8px; margin-bottom: 32px; }
h2 { font-size: 22px; }
.section-head span, .note, .muted { color: var(--muted); font-size: 13px; }
.muted { font-size: inherit; }

.filters { display: grid; grid-template-columns: 1.55fr 0.63fr 0.65fr; gap: 20px; margin-bottom: 28px; }
input { height: 48px; padding: 0 16px; border: 1px solid var(--border); background: #fff; color: var(--text); font: inherit; min-width: 0; }
input::placeholder { color: var(--muted); }

th.center, td.center { text-align: center; width: 270px; }
.toggle { min-width: 137px; }
.show { background: var(--bg); }

.form-actions { margin-top: 30px; }
.form-actions .btn-primary { min-width: 187px; }
.form-actions .btn:last-child { min-width: 119px; }
.note { margin-top: 24px; }

@media (max-width: 900px) { .filters { grid-template-columns: 1fr; } }
</style>

<script setup lang="ts">
import PageTitle from '../components/PageTitle.vue'
import { movies, type Movie } from '../data/movies'

// The design has no selection step, so compare the first two
const selected = movies.slice(0, 2)
const rows: [string, (m: Movie) => string][] = [
  ['Žanras', (m) => m.genre ?? 'Žanro vieta'],
  ['Metai', (m) => String(m.year ?? '—')],
  ['Trukmė', (m) => `${m.duration ?? '—'} min.`],
  ['Įvertinimas', (m) => `${m.rating ?? '—'} / 10`],
  ['Režisierius', () => 'Vardas ir pavardė'],
]
</script>

<template>
  <PageTitle title="Filmų palyginimo langas" />
  <div class="toolbar">
    <h2>Palyginkite pasirinktus filmus</h2>
    <RouterLink to="/filmai" class="btn">Grįžti į filmų sąrašą</RouterLink>
  </div>
  <div class="scroll">
    <table>
      <thead>
        <tr><th>Savybė</th><th v-for="m in selected" :key="m.id">{{ m.title }}</th></tr>
      </thead>
      <tbody>
        <tr v-for="[label, value] in rows" :key="label">
          <th scope="row">{{ label }}</th>
          <td v-for="m in selected" :key="m.id">{{ value(m) }}</td>
        </tr>
      </tbody>
    </table>
  </div>
</template>

<style scoped>
.toolbar { display: flex; flex-wrap: wrap; justify-content: space-between; gap: 16px; margin-bottom: 36px; }
h2 { font-size: 22px; }
.btn { min-width: 247px; }
.scroll { overflow-x: auto; }
table { width: 100%; min-width: 560px; border-collapse: collapse; background: #fff; border: 1px solid var(--border); }
th, td { text-align: left; font-weight: 400; padding: 23px; border-bottom: 2px solid var(--border); }
thead th { background: var(--panel); font-size: 16px; padding-block: 22px; }
th:first-child { color: var(--muted); width: 33%; }
</style>

<script setup lang="ts">
import { computed } from 'vue'
import PageTitle from '../components/PageTitle.vue'
import { movies, type Movie } from '../data/movies'

// The design has no selection step, so compare the first two
const selected = computed(() => movies.slice(0, 2))
const rows: [string, (m: Movie) => string][] = [
  ['Žanras', (m) => m.genre ?? 'Žanro vieta'],
  ['Metai', (m) => String(m.year ?? '—')],
  ['Trukmė', (m) => `${m.duration ?? '—'} min.`],
  ['Įvertinimas', (m) => `${m.rating ?? '—'} / 10`],
  ['Režisierius', () => 'Vardas ir pavardė'],
]
</script>

<template>
  <PageTitle title="Filmų palyginimas" />
  <div class="mb-6 flex flex-wrap items-center justify-between gap-4">
    <h2 class="text-xl font-bold">Palyginkite pasirinktus filmus</h2>
    <RouterLink to="/filmai" class="btn">Grįžti į filmų sąrašą</RouterLink>
  </div>
  <div class="card overflow-x-auto">
    <table class="w-full min-w-[35rem] border-collapse text-left [&_td]:border-t [&_td]:border-line [&_td]:p-5 [&_th]:p-5 [&_thead]:bg-ink [&_thead]:text-white">
      <thead>
        <tr><th>Savybė</th><th v-for="m in selected" :key="m.id">{{ m.title }}</th></tr>
      </thead>
      <tbody>
        <tr v-for="[label, value] in rows" :key="label">
          <th scope="row" class="w-1/3 border-t border-line font-semibold text-muted">{{ label }}</th>
          <td v-for="m in selected" :key="m.id">{{ value(m) }}</td>
        </tr>
      </tbody>
    </table>
  </div>
</template>


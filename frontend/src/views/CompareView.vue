<script setup lang="ts">
import { computed, ref } from 'vue'
import PageTitle from '../components/PageTitle.vue'
import { movies, type Movie } from '../data/movies'

const firstId = ref<number | undefined>(movies[0]?.id)
const secondId = ref<number | undefined>(movies[1]?.id)
const selected = computed(() => [firstId.value, secondId.value]
  .map((id) => movies.find((movie) => movie.id === id))
  .filter((movie): movie is Movie => movie !== undefined))
const rows: [string, (m: Movie) => string][] = [
  ['Žanras', (m) => m.genre ?? 'Žanro vieta'],
  ['Metai', (m) => String(m.year ?? '—')],
  ['Įvertinimas', (m) => `${m.rating ?? '—'} / 10`],
  ['Aktoriai', (m) => m.actors?.join(', ') || '—'],
  ['Aprašymas', (m) => m.description ?? '—'],
]
</script>

<template>
  <PageTitle title="Filmų palyginimas" />
  <div class="mb-6 flex flex-wrap items-center justify-between gap-4">
    <h2 class="text-xl font-bold">Palyginkite pasirinktus filmus</h2>
    <RouterLink to="/filmai" class="btn">Grįžti į filmų sąrašą</RouterLink>
  </div>
  <div class="mb-6 grid gap-4 sm:grid-cols-2">
    <label class="font-semibold">Pirmas filmas
      <select v-model.number="firstId" class="input mt-2">
        <option v-for="m in movies" :key="m.id" :value="m.id">{{ m.title }}</option>
      </select>
    </label>
    <label class="font-semibold">Antras filmas
      <select v-model.number="secondId" class="input mt-2">
        <option v-for="m in movies" :key="m.id" :value="m.id" :disabled="m.id === firstId">{{ m.title }}</option>
      </select>
    </label>
  </div>
  <div v-if="selected.length === 2" class="card overflow-x-auto">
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
  <p v-else class="card p-8 text-center text-muted">Palyginimui kataloge reikia bent dviejų filmų.</p>
</template>


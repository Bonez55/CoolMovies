<script setup lang="ts">
import { computed } from 'vue'
import { meta, type Movie } from '../data/movies'

const props = defineProps<{ heading: string; items: Movie[] }>()
const count = computed(() => {
  const n = props.items.length
  const d = n % 10, h = n % 100
  const word = d === 0 || (h > 10 && h < 20) ? 'filmų' : d === 1 ? 'filmas' : 'filmai'
  return `${n} ${word}`
})
</script>

<template>
  <div class="mb-5 mt-10 flex flex-wrap items-baseline justify-between gap-2 border-b border-line pb-3">
    <h2 class="text-xl font-bold">{{ heading }}</h2>
    <span class="text-sm text-muted">{{ count }} (pavyzdiniai duomenys)</span>
  </div>
  <div class="grid grid-cols-[repeat(auto-fill,minmax(min(16rem,100%),1fr))] gap-6">
    <article v-for="movie in items" :key="movie.id" class="card flex flex-col overflow-hidden hover:border-ink">
      <div class="poster aspect-[4/3] !rounded-none">Filmo plakatas</div>
      <div class="flex flex-1 flex-col p-4">
        <h3 class="text-xl font-bold">{{ movie.title }}</h3>
        <p class="mt-1 text-sm text-muted">{{ meta(movie) }}</p>
        <p class="mt-3"><span aria-hidden="true" class="text-star">★</span> Įvertinimas: <strong>{{ movie.rating ?? '—' }}</strong> / 10</p>
        <div class="mt-auto flex gap-3 pt-5 *:flex-1">
          <slot :movie="movie">
            <RouterLink :to="`/filmai/${movie.id}`" class="btn btn-primary">Peržiūrėti</RouterLink>
          </slot>
        </div>
      </div>
    </article>
  </div>
  <p class="mt-6 text-sm text-muted">Rodomi demonstraciniai filmų įrašai.</p>
</template>


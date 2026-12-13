<script setup lang="ts">
import MoviePoster from './MoviePoster.vue'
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
  <div class="mb-5 mt-10 flex items-baseline justify-between gap-3">
    <h2 class="text-2xl font-bold">{{ heading }}</h2>
    <span class="text-sm text-muted">{{ count }}</span>
  </div>
  <div class="grid grid-cols-2 gap-x-5 gap-y-8 md:grid-cols-3 lg:grid-cols-4">
    <article v-for="movie in items" :key="movie.id" class="flex flex-col">
      <RouterLink :to="`/filmai/${movie.id}`" class="relative block hover:opacity-90">
        <MoviePoster :movie="movie" />
        <span class="absolute left-2 top-2 rounded-sm bg-white px-2 py-0.5 text-sm font-semibold text-ink"><span class="text-star">★</span> {{ movie.rating ?? '—' }}</span>
      </RouterLink>
      <h3 class="mt-3 text-lg font-bold">{{ movie.title }}</h3>
      <p class="text-sm text-muted">{{ meta(movie) }}</p>
      <div class="mt-auto flex flex-wrap gap-2 pt-3 *:flex-1">
        <slot :movie="movie" />
      </div>
    </article>
  </div>
  <p v-if="!items.length" class="card p-10 text-center text-muted">Filmų nerasta.</p>
</template>

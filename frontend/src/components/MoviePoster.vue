<script setup lang="ts">
import type { Movie } from '../data/movies'

defineProps<{ movie: Movie }>()
const tones = ['bg-red-900', 'bg-amber-800', 'bg-teal-900', 'bg-orange-900', 'bg-stone-700', 'bg-rose-950']
</script>

<template>
  <div class="relative flex aspect-[2/3] flex-col justify-end overflow-hidden rounded-md p-4 text-white" :class="tones[Number(movie.id) % tones.length]">
    <img v-if="movie.posterUrl" :src="movie.posterUrl" :alt="`Filmo „${movie.title}“ plakatas`" class="absolute inset-0 size-full object-cover" />
    <div aria-hidden="true" class="absolute -right-1/4 -top-10 aspect-square w-4/5 rounded-full border-[1.5rem] border-white/10" />
    <div class="relative rounded bg-black/55 p-2">
      <span class="block font-display text-2xl font-bold leading-tight">{{ movie.title }}</span>
      <span class="mt-1 block text-sm text-white/80">{{ movie.year }}</span>
    </div>
  </div>
</template>

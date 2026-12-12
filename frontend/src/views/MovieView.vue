<script setup lang="ts">
import { computed } from 'vue'
import PageTitle from '../components/PageTitle.vue'
import { findMovie, favorites, meta } from '../data/movies'

const props = defineProps<{ id: string }>()
const movie = computed(() => findMovie(props.id)!)
</script>

<template>
  <PageTitle title="Filmo informacijos langas" />
  <div class="grid gap-8 md:grid-cols-[17rem_1fr]">
    <div class="poster aspect-[2/3] self-start">Filmo plakatas</div>
    <div>
      <div class="flex flex-wrap justify-between gap-4">
        <div>
          <h2 class="text-4xl font-bold">{{ movie.title }}</h2>
          <p class="text-muted">{{ meta(movie) }}</p>
        </div>
        <p class="card px-5 py-3 text-center"><b class="block text-3xl"><span aria-hidden="true" class="text-star">★ </span>{{ movie.rating ?? '—' }} / 10</b><span class="text-muted">Bendras įvertinimas</span></p>
      </div>
      <h3 class="mb-2 mt-6 text-xl font-bold">Filmo aprašymas</h3>
      <p class="text-muted">Čia pateikiamas trumpas filmo aprašymas, siužeto santrauka ir pagrindinė informacija.</p>
      <p class="mb-1 mt-6">Režisierius: vardas ir pavardė</p>
      <p>Aktoriai: aktorius 1, aktorius 2, aktorius 3</p>
      <div class="mt-8 grid grid-cols-[repeat(auto-fit,minmax(11rem,1fr))] gap-3">
        <RouterLink :to="`/filmai/${id}/vertinti`" class="btn btn-primary">Įvertinti filmą</RouterLink>
        <RouterLink :to="`/filmai/${id}/komentuoti`" class="btn">Komentuoti</RouterLink>
        <button class="btn" :disabled="favorites.has(movie.id)" @click="favorites.add(movie.id)">
          {{ favorites.has(movie.id) ? 'Mėgstamuose' : 'Į mėgstamus' }}
        </button>
        <RouterLink :to="`/filmai/${id}/rekomenduoti`" class="btn">Rekomenduoti</RouterLink>
      </div>
    </div>
  </div>
  <h2 class="mb-4 mt-12 text-2xl font-bold">Komentarai ir vertinimai</h2>
  <article class="card p-5">
    <div class="flex justify-between gap-4 font-semibold"><span>Vartotojo vardas</span><span class="text-accent">— / 10</span></div>
    <p class="mt-3 text-muted">Čia bus rodomas vartotojo komentaras apie filmą.</p>
  </article>
</template>


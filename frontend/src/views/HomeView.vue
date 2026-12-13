<script setup lang="ts">
import { computed } from 'vue'
import MoviePoster from '../components/MoviePoster.vue'
import { movies } from '../data/movies'
import { isLoggedIn } from '../data/auth'

const posters = computed(() => movies.slice(0, 3))
const tilts = ['-rotate-6 translate-y-4', 'z-10 -mx-6', 'rotate-6 translate-y-4']
</script>

<template>
  <section class="mt-8 grid items-center gap-10 overflow-hidden rounded-md bg-night p-8 text-cream sm:p-14 lg:grid-cols-2">
    <div>
      <h1 class="text-4xl font-bold leading-tight sm:text-6xl">Ką žiūrėsime šį vakarą?</h1>
      <p class="mt-5 max-w-md text-lg text-cream/80">Atraskite filmą, įvertinkite matytą ir pasidalykite nuomone.</p>
      <div class="mt-8 flex flex-wrap gap-3">
        <RouterLink to="/filmai" class="btn btn-primary">Naršyti filmus</RouterLink>
        <RouterLink :to="isLoggedIn ? '/rekomendacijos' : '/registracija'" class="btn !border-cream/40 !bg-transparent hover:!border-cream">
          {{ isLoggedIn ? 'Mano rekomendacijos' : 'Sukurti paskyrą' }}
        </RouterLink>
      </div>
    </div>
    <div class="flex justify-center py-4">
      <RouterLink v-for="(movie, i) in posters" :key="movie.id" :to="`/filmai/${movie.id}`" class="w-2/5 max-w-48" :class="tilts[i]">
        <MoviePoster :movie="movie" class="border-4 border-cream" />
      </RouterLink>
    </div>
  </section>
</template>

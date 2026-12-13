<script setup lang="ts">
import MoviePoster from '../components/MoviePoster.vue'
import { computed, ref } from 'vue'
import { useRouter } from 'vue-router'
import { findMovie, meta } from '../data/movies'
import { useAddFavorite } from '../data/favorites'

const props = defineProps<{ id: string }>()
const movie = computed(() => findMovie(props.id)!)
const error = ref('')
const addFavorite = useAddFavorite(useRouter(), error)
</script>

<template>
  <section class="mt-6 grid items-end gap-8 rounded-md bg-ink p-6 text-white sm:grid-cols-[14rem_1fr] sm:p-10">
    <MoviePoster :movie="movie" class="w-44 sm:w-full" />
    <div>
      <h1 class="text-4xl font-bold sm:text-5xl">{{ movie.title }}</h1>
      <p class="mt-2 text-white/70">{{ meta(movie) }}</p>
      <p class="mt-5 text-3xl font-bold"><span class="text-star">★</span> {{ movie.rating ?? '—' }}<span class="text-base font-normal text-white/70"> / 10</span></p>
      <div class="mt-6 flex flex-wrap gap-3 text-ink">
        <RouterLink :to="`/filmai/${id}/vertinti`" class="btn btn-primary">Įvertinti filmą</RouterLink>
        <button class="btn" @click="addFavorite(movie.id)">Į mėgstamus</button>
        <RouterLink :to="`/filmai/${id}/rekomenduoti`" class="btn">Rekomenduoti</RouterLink>
      </div>
      <p v-if="error" class="mt-4 font-semibold text-star" role="alert">{{ error }}</p>
    </div>
  </section>

  <div class="mt-10 grid gap-10 md:grid-cols-[1fr_18rem]">
    <div>
      <h2 class="text-2xl font-bold">Apie filmą</h2>
      <p class="mt-3 max-w-prose text-lg">Čia pateikiamas trumpas filmo aprašymas, siužeto santrauka ir pagrindinė informacija.</p>
      <div class="mb-4 mt-10 flex items-center justify-between gap-3">
        <h2 class="text-2xl font-bold">Komentarai</h2>
        <RouterLink :to="`/filmai/${id}/komentuoti`" class="btn">Komentuoti</RouterLink>
      </div>
      <article class="card p-5">
        <div class="flex justify-between gap-4 font-semibold"><span>Vartotojo vardas</span><span class="text-muted">— / 10</span></div>
        <p class="mt-2 text-muted">Čia bus rodomas vartotojo komentaras apie filmą.</p>
      </article>
    </div>
    <dl class="self-start border-t-4 border-ink pt-4 [&_dd]:mb-4 [&_dt]:text-sm [&_dt]:text-muted">
      <dt>Režisierius</dt><dd>Vardas ir pavardė</dd>
      <dt>Aktoriai</dt><dd>Aktorius 1, aktorius 2, aktorius 3</dd>
    </dl>
  </div>
</template>

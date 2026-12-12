<script setup lang="ts">
import { computed } from 'vue'
import PageTitle from '../components/PageTitle.vue'
import MovieGrid from '../components/MovieGrid.vue'
import { movies, favorites } from '../data/movies'

const items = computed(() => movies.filter((m) => favorites.has(m.id)))
</script>

<template>
  <PageTitle title="Mėgstamų filmų langas" />
  <div class="flex flex-wrap items-center justify-between gap-4">
    <h2 class="text-xl font-bold">Jūsų išsaugoti filmai</h2>
    <RouterLink to="/paieska" class="btn btn-primary">Ieškoti daugiau filmų</RouterLink>
  </div>
  <MovieGrid v-slot="{ movie }" heading="Mėgstamų filmų sąrašas" :items="items">
    <RouterLink :to="`/filmai/${movie.id}`" class="btn">Peržiūrėti</RouterLink>
    <RouterLink :to="`/megstami/${movie.id}/pasalinti`" class="btn">Pašalinti</RouterLink>
  </MovieGrid>
</template>


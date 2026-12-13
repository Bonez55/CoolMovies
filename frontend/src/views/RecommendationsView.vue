<script setup lang="ts">
import { computed } from 'vue'
import PageTitle from '../components/PageTitle.vue'
import MovieGrid from '../components/MovieGrid.vue'
import { movies } from '../data/movies'

const picks = computed(() => movies.slice(0, 3))
</script>

<template>
  <PageTitle title="Rekomendacijos" />

  <div class="mb-6 flex flex-wrap items-center justify-between gap-3">
    <h2 class="text-xl font-bold">Filmai, kuriuos galite atrasti toliau</h2>
    <span class="text-muted">Pagal jūsų pomėgius</span>
  </div>

  <MovieGrid heading="Filmų pasirinkimas" :items="picks" />
</template>


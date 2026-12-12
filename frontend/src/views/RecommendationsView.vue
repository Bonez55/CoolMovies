<script setup lang="ts">
import PageTitle from '../components/PageTitle.vue'
import MovieGrid from '../components/MovieGrid.vue'
import { movies } from '../data/movies'

const picks = movies.slice(0, 3)
</script>

<template>
  <PageTitle title="Rekomendacijų langas" />

  <div class="section-head">
    <h2>Filmai, kuriuos galite atrasti toliau</h2>
    <span>Pagal jūsų pomėgius</span>
  </div>

  <MovieGrid heading="Filmų pasirinkimas" :items="picks" />
</template>

<style scoped>
.section-head { display: flex; flex-wrap: wrap; align-items: center; justify-content: space-between; gap: 8px; }
h2 { font-size: 22px; }
span { color: var(--muted); }
</style>

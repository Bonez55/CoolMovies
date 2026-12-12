<script setup lang="ts">
import { computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import PageTitle from '../components/PageTitle.vue'
import MovieGrid from '../components/MovieGrid.vue'
import { movies, genres } from '../data/movies'

const route = useRoute()
const router = useRouter()
const genre = computed({
  get: () => route.query.zanras as string | undefined,
  set: (zanras) => router.push({ query: { zanras } }),
})
// Sample movies have no genre yet, so they match every filter
const shown = computed(() => movies.filter((m) => !genre.value || !m.genre || m.genre === genre.value))
</script>

<template>
  <PageTitle :title="genre ? 'Žanro filtro langas' : 'Filmų sąrašo langas'" />
  <div class="toolbar">
    <template v-if="genre">
      <label class="genre">Pasirinktas žanras:
        <select v-model="genre"><option v-for="g in genres" :key="g">{{ g }}</option></select>
      </label>
      <span class="hint">Rodomi pasirinkto žanro filmai</span>
      <RouterLink to="/filmai" class="btn end">Visi filmai</RouterLink>
    </template>
    <template v-else>
      <button class="btn" @click="genre = genres[0]">Filtruoti pagal žanrą</button>
      <RouterLink to="/filmai/palyginti" class="btn btn-primary end">Palyginti filmus</RouterLink>
    </template>
  </div>
  <MovieGrid heading="Filmų pasirinkimas" :items="shown" />
</template>

<style scoped>
.toolbar { display: flex; flex-wrap: wrap; align-items: center; gap: 24px 32px; }
.toolbar .btn { min-width: 240px; }
.end { margin-left: auto; }
.genre { display: flex; align-items: center; gap: 6px; min-width: min(415px, 100%); height: 48px; padding: 0 17px; background: #fff; border: 1px solid var(--border); }
select { flex: 1; border: 0; background: transparent; font: inherit; color: inherit; }
.hint { color: var(--muted); }
</style>

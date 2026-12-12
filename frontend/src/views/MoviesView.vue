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
  <div class="flex flex-wrap items-center gap-4">
    <template v-if="genre">
      <label class="flex items-center gap-2 font-semibold">Pasirinktas žanras:
        <select v-model="genre" class="input !w-auto font-normal"><option v-for="g in genres" :key="g">{{ g }}</option></select>
      </label>
      <span class="text-muted">Rodomi pasirinkto žanro filmai</span>
      <RouterLink to="/filmai" class="btn sm:ml-auto">Visi filmai</RouterLink>
    </template>
    <template v-else>
      <button class="btn" @click="genre = genres[0]">Filtruoti pagal žanrą</button>
      <RouterLink to="/filmai/palyginti" class="btn btn-primary sm:ml-auto">Palyginti filmus</RouterLink>
    </template>
  </div>
  <MovieGrid heading="Filmų pasirinkimas" :items="shown" />
</template>


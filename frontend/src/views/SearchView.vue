<script setup lang="ts">
import { computed, ref, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import PageTitle from '../components/PageTitle.vue'
import MovieGrid from '../components/MovieGrid.vue'
import { movies } from '../data/movies'
import { useAddFavorite } from '../data/favorites'

const route = useRoute()
const router = useRouter()
const error = ref('')
const addFavorite = useAddFavorite(router, error)
const term = computed(() => String(route.query.q ?? ''))
const query = ref('')
watch(term, (value) => (query.value = value), { immediate: true })
const results = computed(() => {
  const q = term.value.trim().toLocaleLowerCase()
  if (!q) return []
  return movies.filter((m) =>
    m.title.toLocaleLowerCase().includes(q) ||
    m.description?.toLocaleLowerCase().includes(q) ||
    m.genre?.toLocaleLowerCase().includes(q) ||
    m.actors?.some((actor) => actor.toLocaleLowerCase().includes(q)),
  )
})
const search = () => router.push({ query: { q: query.value.trim() || undefined } })
</script>

<template>
  <PageTitle title="Paieška" />
  <form class="flex flex-wrap gap-3" role="search" @submit.prevent="search">
    <input class="input !w-auto flex-1 basis-72" v-model="query" type="search" aria-label="Paieška" placeholder="Filmo pavadinimas, žanras, aktorius arba aprašymo raktažodis" />
    <button class="btn btn-primary sm:min-w-40">Ieškoti</button>
  </form>
  <p v-if="error" class="mt-4 font-semibold text-red-700" role="alert">{{ error }}</p>
  <MovieGrid v-slot="{ movie }" heading="Paieškos rezultatai" :items="results">
    <button type="button" class="btn" @click="addFavorite(movie.id)">Į mėgstamus</button>
  </MovieGrid>
</template>


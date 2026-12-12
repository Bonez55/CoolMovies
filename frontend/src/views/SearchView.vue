<script setup lang="ts">
import { computed, ref, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import PageTitle from '../components/PageTitle.vue'
import MovieGrid from '../components/MovieGrid.vue'
import { movies } from '../data/movies'

const route = useRoute()
const router = useRouter()
const term = computed(() => String(route.query.q ?? ''))
const query = ref('')
watch(term, (value) => (query.value = value), { immediate: true })
// Title only for now; actors and keywords need the API
const results = computed(() => movies.filter((m) => m.title.toLowerCase().includes(term.value.toLowerCase())))
const search = () => router.push({ query: { q: query.value.trim() || undefined } })
</script>

<template>
  <PageTitle title="Paieškos langas" />
  <form role="search" @submit.prevent="search">
    <input v-model="query" type="search" aria-label="Paieška" placeholder="Įveskite filmo pavadinimą, aktorių arba raktažodį" />
    <button class="btn btn-primary">Ieškoti</button>
  </form>
  <MovieGrid heading="Paieškos rezultatai" :items="results" />
</template>

<style scoped>
form { display: flex; flex-wrap: wrap; gap: 24px; }
input { flex: 1 1 280px; height: 48px; padding: 0 17px; background: #fff; border: 1px solid var(--border); font: inherit; }
button { min-width: 232px; }
</style>

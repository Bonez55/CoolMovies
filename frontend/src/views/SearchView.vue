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
  <form class="flex flex-wrap gap-3" role="search" @submit.prevent="search">
    <input class="input !w-auto flex-1 basis-72" v-model="query" type="search" aria-label="Paieška" placeholder="Įveskite filmo pavadinimą, aktorių arba raktažodį" />
    <button class="btn btn-primary sm:min-w-40">Ieškoti</button>
  </form>
  <MovieGrid heading="Paieškos rezultatai" :items="results" />
</template>


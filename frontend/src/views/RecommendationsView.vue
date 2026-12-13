<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { useRouter } from 'vue-router'
import PageTitle from '../components/PageTitle.vue'
import MovieGrid from '../components/MovieGrid.vue'
import { isLoggedIn } from '../data/auth'
import { getRecommendations, type Movie } from '../data/movies'

// «boundary» „Rekomendacijų langas"
const router = useRouter()
const picks = ref<Movie[] | null>(null)
const error = ref('')

onMounted(async () => {
  try {
    picks.value = await getRecommendations()
  } catch (e) {
    if (!isLoggedIn.value) router.push('/prisijungimas')
    else error.value = (e as Error).message
  }
})
</script>

<template>
  <PageTitle title="Rekomendacijos" />

  <div class="mb-6 flex flex-wrap items-center justify-between gap-3">
    <h2 class="text-xl font-bold">Filmai, kuriuos galite atrasti toliau</h2>
    <span class="text-muted">Pagal jūsų pomėgius</span>
  </div>

  <p v-if="error" class="mt-6 font-semibold text-red-700" role="alert">{{ error }}</p>
  <p v-else-if="!picks" class="mt-6 text-muted">Kraunama...</p>
  <MovieGrid v-else heading="Filmų pasirinkimas" :items="picks" />
</template>


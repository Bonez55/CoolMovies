<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { useRouter } from 'vue-router'
import PageTitle from '../components/PageTitle.vue'
import MovieGrid from '../components/MovieGrid.vue'
import { isLoggedIn } from '../data/auth'
import { loadFavorites } from '../data/favorites'
import type { Movie } from '../data/movies'

const router = useRouter()
const items = ref<Movie[] | null>(null)
const error = ref('')

onMounted(async () => {
  try {
    items.value = await loadFavorites()
  } catch (e) {
    if (!isLoggedIn.value) router.push('/prisijungimas')
    else error.value = (e as Error).message
  }
})
</script>

<template>
  <PageTitle title="Mėgstami filmai" />
  <div class="flex flex-wrap items-center justify-between gap-4">
    <h2 class="text-xl font-bold">Jūsų išsaugoti filmai</h2>
    <RouterLink to="/paieska" class="btn btn-primary">Ieškoti daugiau filmų</RouterLink>
  </div>
  <p v-if="error" class="mt-6 font-semibold text-red-700" role="alert">{{ error }}</p>
  <p v-else-if="!items" class="mt-6 text-muted">Kraunama...</p>
  <MovieGrid v-else v-slot="{ movie }" heading="Mėgstamų filmų sąrašas" :items="items">
    <RouterLink :to="`/filmai/${movie.id}`" class="btn">Peržiūrėti</RouterLink>
    <RouterLink :to="`/megstami/${movie.id}/pasalinti`" class="btn">Pašalinti</RouterLink>
  </MovieGrid>
</template>

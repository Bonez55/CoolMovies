<script setup lang="ts">
import MoviePoster from '../components/MoviePoster.vue'
import { computed, onMounted, ref, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { findMovie, meta } from '../data/movies'
import { useAddFavorite } from '../data/favorites'
import { getComments, type Comment } from '../data/reviews'

const props = defineProps<{ id: string }>()
const router = useRouter()
const movie = computed(() => findMovie(props.id)!)
const error = ref('')
const addFavorite = useAddFavorite(router, error)

// Shown once after writing a comment or rating; the query is dropped so that a reload does not repeat it
const route = useRoute()
const notice = ref(
  route.query.komentaras === 'pridetas' ? 'Komentaras sėkmingai pridėtas.'
    : route.query.vertinimas === 'issaugotas' ? 'Įvertinimas sėkmingai išsaugotas.' : '',
)
onMounted(() => { if (notice.value) router.replace({ path: route.path }) })

const comments = ref<Comment[]>([])
watch(() => props.id, async (id) => {
  comments.value = []
  try {
    comments.value = await getComments(Number(id))
  } catch (e) {
    console.error('Nepavyko įkelti komentarų:', e)
  }
}, { immediate: true })
</script>

<template>
  <section class="mt-6 grid items-end gap-8 rounded-md bg-ink p-6 text-white sm:grid-cols-[14rem_1fr] sm:p-10">
    <MoviePoster :movie="movie" class="w-44 sm:w-full" />
    <div>
      <h1 class="text-4xl font-bold sm:text-5xl">{{ movie.title }}</h1>
      <p class="mt-2 text-white/70">{{ meta(movie) }}</p>
      <p class="mt-5 text-3xl font-bold"><span class="text-star">★</span> {{ movie.rating ?? '—' }}<span class="text-base font-normal text-white/70"> / 10</span></p>
      <div class="mt-6 flex flex-wrap gap-3 text-ink">
        <RouterLink :to="`/filmai/${id}/vertinti`" class="btn btn-primary">Įvertinti filmą</RouterLink>
        <button class="btn" @click="addFavorite(movie.id)">Į mėgstamus</button>
        <RouterLink :to="`/filmai/${id}/rekomenduoti`" class="btn">Rekomenduoti</RouterLink>
      </div>
      <p v-if="error" class="mt-4 font-semibold text-star" role="alert">{{ error }}</p>
      <p v-else-if="notice" class="mt-4 font-semibold text-star" role="status">{{ notice }}</p>
    </div>
  </section>

  <div class="mt-10 grid gap-10 md:grid-cols-[1fr_18rem]">
    <div>
      <h2 class="text-2xl font-bold">Apie filmą</h2>
      <p class="mt-3 max-w-prose text-lg">{{ movie.description ?? 'Filmo aprašymas dar nepateiktas.' }}</p>
      <div class="mb-4 mt-10 flex items-center justify-between gap-3">
        <h2 class="text-2xl font-bold">Komentarai</h2>
        <RouterLink :to="`/filmai/${id}/komentuoti`" class="btn">Komentuoti</RouterLink>
      </div>
      <div class="grid gap-4">
        <article v-for="c in comments" :key="c.id" class="card p-5">
          <div class="flex justify-between gap-4 font-semibold"><span>{{ c.username }}</span><span class="text-muted">{{ c.rating ?? '—' }} / 10</span></div>
          <p class="mt-2 text-muted">{{ c.text }}</p>
        </article>
        <p v-if="!comments.length" class="text-muted">Komentarų dar nėra.</p>
      </div>
    </div>
    <dl class="self-start border-t-4 border-ink pt-4 [&_dd]:mb-4 [&_dt]:text-sm [&_dt]:text-muted">
      <dt>Režisierius</dt><dd>—</dd>
      <dt>Aktoriai</dt><dd>{{ movie.actors?.length ? movie.actors.join(', ') : '—' }}</dd>
    </dl>
  </div>
</template>

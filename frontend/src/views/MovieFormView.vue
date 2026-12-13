<script setup lang="ts">
import { computed, ref, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import PageTitle from '../components/PageTitle.vue'
import SideLayout from '../components/SideLayout.vue'
import { findMovie } from '../data/movies'
import { addComment, getMyRating, saveRating } from '../data/reviews'

const props = defineProps<{ id: string; mode: 'rate' | 'comment' }>()
const config = {
  rate: { title: 'Vertinimo langas', submit: 'Išsaugoti įvertinimą' },
  comment: { title: 'Komentavimo langas', submit: 'Skelbti komentarą' },
}
const current = computed(() => config[props.mode])
const movie = computed(() => findMovie(props.id)!)
const rating = ref('')
const text = ref('')
const message = ref('')

const router = useRouter()
const route = useRoute()
// Saving one form opens the other as an offer that can be skipped: comment -> rating, rating -> comment.
// The query says what was just saved; a form opened as an offer does not offer again.
const commentAdded = { komentaras: 'pridetas' }
const ratingSaved = { vertinimas: 'issaugotas' }
const offer = computed(() => {
  if (props.mode === 'rate' && route.query.komentaras === 'pridetas') {
    return { text: 'Komentaras išsaugotas. Ar norite įvertinti filmą?', done: commentAdded }
  }
  if (props.mode === 'comment' && route.query.vertinimas === 'issaugotas') {
    return { text: 'Įvertinimas išsaugotas. Ar norite pakomentuoti filmą?', done: ratingSaved }
  }
  return null
})
const back = computed(() => ({ path: `/filmai/${props.id}`, query: offer.value?.done ?? {} }))
const busy = ref(false)

// Show the user's current rating so it can be changed
watch(() => props.mode, async (mode) => {
  if (mode !== 'rate') return
  try {
    const score = await getMyRating(Number(props.id))
    if (score !== null && !rating.value) rating.value = String(score)
  } catch { /* the form still works without it */ }
}, { immediate: true })

async function submit() {
  if (busy.value) return
  message.value = ''
  busy.value = true
  const film = `/filmai/${props.id}`
  const offered = offer.value !== null
  try {
    // replace: the Back button must not reopen a form that was already sent
    if (props.mode === 'rate') {
      await saveRating(Number(props.id), Number(rating.value))
      router.replace(offered ? back.value : { path: `${film}/komentuoti`, query: ratingSaved })
    } else {
      await addComment(Number(props.id), text.value.trim())
      text.value = ''
      router.replace({ path: offered ? film : `${film}/vertinti`, query: commentAdded })
    }
  } catch (e) {
    message.value = (e as Error).message
  } finally {
    busy.value = false
  }
}
</script>

<template>
  <PageTitle :title="current.title" />
  <SideLayout :heading="movie.title" :slogan="['Pasidalinkite', 'savo nuomone.']">
    <form @submit.prevent="submit">
      <p v-if="offer" class="mb-5 font-semibold" role="status">{{ offer.text }}</p>
      <template v-if="mode === 'rate'">
        <label class="mb-5 block text-sm font-semibold">Jūsų įvertinimas
          <select class="input mt-1.5 font-normal" v-model="rating" required>
            <option value="" disabled>Pasirinkite įvertinimą nuo 1 iki 10</option>
            <option v-for="n in 10" :key="n" :value="String(n)">{{ n }}</option>
          </select>
        </label>
        <p class="mt-3 text-sm text-muted">1 – nepatiko · 10 – puikus filmas</p>
      </template>
      <template v-else>
        <label class="mb-5 block text-sm font-semibold">Jūsų komentaras
          <textarea class="input mt-1.5 font-normal !h-auto py-3" v-model="text" required rows="8"
            placeholder="Pasidalinkite mintimis apie filmą..." />
        </label>
      </template>
      <div class="mt-8 flex flex-wrap gap-3">
        <button class="btn btn-primary">{{ current.submit }}</button>
        <RouterLink :to="back" class="btn">{{ offer ? 'Praleisti' : 'Atšaukti' }}</RouterLink>
      </div>
      <p v-if="message" class="mt-3 text-sm text-muted" role="status">{{ message }}</p>
    </form>
    <template #note>Demonstracinė forma.<br />Įvesties laukai pateikti kaip maketas.</template>
  </SideLayout>
</template>


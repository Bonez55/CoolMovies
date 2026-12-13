<script setup lang="ts">
import { computed, onMounted, ref } from 'vue'
import { useRouter } from 'vue-router'
import PageTitle from '../components/PageTitle.vue'
import SideLayout from '../components/SideLayout.vue'
import { findMovie } from '../data/movies'
import { addComment, getMyRating, saveRating } from '../data/reviews'

const props = defineProps<{ id: string; mode: 'rate' | 'comment' | 'recommend' }>()
const config = {
  rate: { title: 'Vertinimo langas', submit: 'Išsaugoti įvertinimą' },
  comment: { title: 'Komentavimo langas', submit: 'Skelbti komentarą' },
  recommend: { title: 'Filmo rekomendavimo forma', submit: 'Siųsti rekomendaciją' },
}
const current = computed(() => config[props.mode])
const movie = computed(() => findMovie(props.id)!)
const rating = ref('')
const email = ref('')
const text = ref('')
const message = ref('')

const router = useRouter()
const busy = ref(false)

// Show the user's current rating so it can be changed
onMounted(async () => {
  if (props.mode !== 'rate') return
  try {
    const score = await getMyRating(Number(props.id))
    if (score !== null && !rating.value) rating.value = String(score)
  } catch { /* the form still works without it */ }
})

async function submit() {
  if (busy.value) return
  message.value = ''
  if (props.mode === 'recommend') {
    // TODO: send the recommendation to the Spring Boot API
    message.value = 'Forma dar neprijungta prie serverio.'
    return
  }
  busy.value = true
  try {
    if (props.mode === 'rate') await saveRating(Number(props.id), Number(rating.value))
    else await addComment(Number(props.id), text.value.trim())
    router.push(`/filmai/${props.id}`)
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
        <label class="mb-5 block text-sm font-semibold" v-if="mode === 'recommend'">Gavėjo el. paštas
          <input class="input mt-1.5 font-normal" v-model="email" type="email" required placeholder="vardas@pavyzdys.lt" />
        </label>
        <label class="mb-5 block text-sm font-semibold">{{ mode === 'comment' ? 'Jūsų komentaras' : 'Žinutė' }}
          <textarea class="input mt-1.5 font-normal !h-auto py-3" v-model="text" required :rows="mode === 'comment' ? 8 : 7"
            :placeholder="mode === 'comment' ? 'Pasidalinkite mintimis apie filmą...' : 'Parašykite rekomendaciją...'" />
        </label>
      </template>
      <div class="mt-8 flex flex-wrap gap-3">
        <button class="btn btn-primary">{{ current.submit }}</button>
        <RouterLink :to="`/filmai/${id}`" class="btn">Atšaukti</RouterLink>
      </div>
      <p v-if="message" class="mt-3 text-sm text-muted" role="status">{{ message }}</p>
    </form>
    <template #note>Demonstracinė forma.<br />Įvesties laukai pateikti kaip maketas.</template>
  </SideLayout>
</template>


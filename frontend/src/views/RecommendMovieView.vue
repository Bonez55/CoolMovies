<script setup lang="ts">
import { computed, ref } from 'vue'
import { useRouter } from 'vue-router'
import PageTitle from '../components/PageTitle.vue'
import SideLayout from '../components/SideLayout.vue'
import { authRequest, isLoggedIn } from '../data/auth'
import { findMovie } from '../data/movies'

// «boundary» „Rekomendavimo forma"
const props = defineProps<{ id: string }>()
const router = useRouter()
const movie = computed(() => findMovie(props.id)!)
const email = ref('')
const text = ref('')
const error = ref('')
const success = ref('')
const sending = ref(false)

async function submit() {
  error.value = success.value = ''
  sending.value = true
  try {
    const data = await authRequest('/api/friend-recommendations', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ movieId: movie.value.id, friendEmail: email.value, message: text.value }),
    })
    success.value = data.message
    email.value = text.value = ''
  } catch (e) {
    if (!isLoggedIn.value) router.push('/prisijungimas')
    else error.value = (e as Error).message
  } finally {
    sending.value = false
  }
}
</script>

<template>
  <PageTitle title="Filmo rekomendavimo forma" />
  <SideLayout :heading="movie.title" :slogan="['Pasidalinkite', 'geru filmu.']">
    <form @submit.prevent="submit">
      <label class="mb-5 block text-sm font-semibold">Gavėjo el. paštas
        <input class="input mt-1.5 font-normal" v-model="email" type="email" required maxlength="255" placeholder="vardas@pavyzdys.lt" />
      </label>
      <label class="mb-5 block text-sm font-semibold">Žinutė (neprivaloma)
        <textarea class="input mt-1.5 font-normal !h-auto py-3" v-model="text" rows="7" maxlength="255" placeholder="Parašykite rekomendaciją..." />
      </label>
      <div class="mt-8 flex flex-wrap gap-3">
        <button class="btn btn-primary" :disabled="sending">{{ sending ? 'Siunčiama...' : 'Siųsti rekomendaciją' }}</button>
        <RouterLink :to="`/filmai/${id}`" class="btn">{{ success ? 'Grįžti į filmą' : 'Atšaukti' }}</RouterLink>
      </div>
      <p v-if="error" class="mt-4 font-semibold text-red-700" role="alert">{{ error }}</p>
      <p v-if="success" class="mt-4 font-semibold text-green-700" role="status">{{ success }}</p>
    </form>
    <template #note>Draugas gaus laišką su jūsų rekomendacija.</template>
  </SideLayout>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { useRouter } from 'vue-router'
import AdminTitle from '../components/AdminTitle.vue'
import { approveComment, formatDate, getModComment, isPending, movieTitle, type ModComment } from '../data/moderation'

const props = defineProps<{ id: string }>()
const router = useRouter()

const comment = ref<ModComment | null>(null)
const loading = ref(true)
const busy = ref(false)
const error = ref('')

onMounted(async () => {
  try {
    comment.value = await getModComment(Number(props.id))
  } catch (e) {
    error.value = (e as Error).message
  } finally {
    loading.value = false
  }
})

async function approve() {
  if (busy.value || !comment.value) return
  error.value = ''
  busy.value = true
  try {
    await approveComment(comment.value.id)
    await router.push('/moderavimas/komentarai')
  } catch (e) {
    error.value = (e as Error).message
  } finally {
    busy.value = false
  }
}
</script>

<template>
  <AdminTitle title="Nepatvirtinto komentaro tvirtinimo forma" />

  <p v-if="loading" class="text-muted">Kraunama...</p>
  <form v-else-if="comment" class="card max-w-2xl p-6" @submit.prevent="approve">
    <dl class="mb-5 grid gap-x-6 gap-y-3 sm:grid-cols-[auto_1fr] [&_dt]:font-semibold [&_dd]:text-muted">
      <dt>Vartotojas</dt><dd>{{ comment.username }}</dd>
      <dt>Filmas</dt><dd>{{ movieTitle(comment) }}</dd>
      <dt>Pateikta</dt><dd>{{ formatDate(comment.createdAt) }}</dd>
      <dt>Būsena</dt><dd>{{ isPending(comment) ? 'Laukia patvirtinimo' : 'Jau išnagrinėtas' }}</dd>
    </dl>
    <p class="label">Komentaras</p>
    <p class="mb-2 whitespace-pre-line rounded-sm border border-line bg-paper p-4">{{ comment.text }}</p>

    <p v-if="error" class="mt-4 font-semibold text-red-700" role="alert">{{ error }}</p>
    <div class="form-actions">
      <button type="submit" class="btn btn-primary" :disabled="busy || !isPending(comment)">Patvirtinti komentarą</button>
      <button type="button" class="btn" :disabled="busy" @click="router.back()">Atšaukti</button>
    </div>
  </form>
  <p v-else class="font-semibold text-red-700" role="alert">{{ error }}</p>
</template>

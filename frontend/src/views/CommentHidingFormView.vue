<script setup lang="ts">
import { computed, onMounted, ref } from 'vue'
import { useRouter } from 'vue-router'
import AdminTitle from '../components/AdminTitle.vue'
import { formatDate, getModComment, hideComment, isHidden, movieTitle, unhideComment, type ModComment } from '../data/moderation'

const props = defineProps<{ id: string }>()
const router = useRouter()

const comment = ref<ModComment | null>(null)
const loading = ref(true)
const busy = ref(false)
const error = ref('')
const hidden = computed(() => !!comment.value && isHidden(comment.value))

onMounted(async () => {
  try {
    comment.value = await getModComment(Number(props.id))
  } catch (e) {
    error.value = (e as Error).message
  } finally {
    loading.value = false
  }
})

async function submit() {
  if (busy.value || !comment.value) return
  error.value = ''
  busy.value = true
  try {
    if (hidden.value) await unhideComment(comment.value.id)
    else await hideComment(comment.value.id)
    await router.push('/moderavimas/komentarai')
  } catch (e) {
    error.value = (e as Error).message
  } finally {
    busy.value = false
  }
}
</script>

<template>
  <AdminTitle title="Netinkamo komentaro slėpimo forma" />

  <p v-if="loading" class="text-muted">Kraunama...</p>
  <form v-else-if="comment" class="card max-w-2xl p-6" @submit.prevent="submit">
    <dl class="mb-5 grid gap-x-6 gap-y-3 sm:grid-cols-[auto_1fr] [&_dt]:font-semibold [&_dd]:text-muted">
      <dt>Vartotojas</dt><dd>{{ comment.username }}</dd>
      <dt>Filmas</dt><dd>{{ movieTitle(comment) }}</dd>
      <dt>Pateikta</dt><dd>{{ formatDate(comment.createdAt) }}</dd>
      <dt v-if="comment.reason">Pažymėjimo priežastis</dt><dd v-if="comment.reason">{{ comment.reason }}</dd>
      <dt>Būsena</dt><dd>{{ hidden ? 'Paslėptas' : 'Matomas' }}</dd>
    </dl>
    <p class="label">Komentaras</p>
    <p class="mb-2 whitespace-pre-line rounded-sm border border-line bg-paper p-4">{{ comment.text }}</p>

    <p v-if="error" class="mt-4 font-semibold text-red-700" role="alert">{{ error }}</p>
    <div class="form-actions">
      <button type="submit" class="btn btn-primary" :disabled="busy">{{ hidden ? 'Rodyti komentarą' : 'Paslėpti komentarą' }}</button>
      <button type="button" class="btn" :disabled="busy" @click="router.back()">Atšaukti</button>
    </div>
    <p v-if="!hidden" class="mt-4 text-sm text-muted">Paslėpti komentarai nebus rodomi filmo puslapyje.</p>
  </form>
  <p v-else class="font-semibold text-red-700" role="alert">{{ error }}</p>
</template>

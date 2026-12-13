<script setup lang="ts">
import { onMounted, ref } from 'vue'
import AdminTitle from '../components/AdminTitle.vue'
import { formatDate, loadPendingComments, movieTitle, type ModComment } from '../data/moderation'

const comments = ref<ModComment[]>([])
const loading = ref(true)
const error = ref('')

onMounted(async () => {
  try {
    comments.value = await loadPendingComments()
  } catch (e) {
    error.value = (e as Error).message
  } finally {
    loading.value = false
  }
})
</script>

<template>
  <AdminTitle title="Komentarų moderavimo langas" />

  <div class="mb-5 flex flex-wrap items-baseline justify-between gap-2 border-b border-line pb-3 text-muted [&_h2]:text-ink">
    <h2 class="text-xl font-bold">Peržiūros laukiantys komentarai</h2>
    <span v-if="!loading && !error">Iš viso: {{ comments.length }}</span>
  </div>

  <p v-if="error" class="mb-4 font-semibold text-red-700" role="alert">{{ error }}</p>
  <p v-else-if="loading" class="text-muted">Kraunama...</p>

  <template v-else>
    <article class="card mb-4 flex flex-wrap items-center justify-between gap-4 p-5" v-for="c in comments" :key="c.id">
      <div class="min-w-0 flex-1">
        <h3 class="font-bold">{{ c.username }} · {{ movieTitle(c) }}</h3>
        <p class="mt-1 text-sm text-muted">{{ formatDate(c.createdAt) }}</p>
        <p class="mt-2 text-muted">{{ c.text }}</p>
      </div>
      <RouterLink :to="`/moderavimas/komentarai/${c.id}/tvirtinimas`" class="btn btn-primary">Peržiūrėti ir tvirtinti</RouterLink>
    </article>
    <p v-if="!comments.length" class="card p-8 text-center text-muted">Peržiūros laukiančių komentarų nėra.</p>
  </template>
</template>

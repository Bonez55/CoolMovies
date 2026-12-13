<script setup lang="ts">
import { computed, ref, watch } from 'vue'
import AdminTitle from '../components/AdminTitle.vue'
import FormField from '../components/FormField.vue'
import { movies } from '../data/movies'
import { updateMovieDescription } from '../data/moderation'

const MAX = 255 // same limit as the movie form

const search = ref('')
const selectedId = ref<number | undefined>(movies[0]?.id)
const draft = ref('')
const busy = ref(false)
const error = ref('')
const notice = ref('')

const visible = computed(() => {
  const q = search.value.trim().toLowerCase()
  return movies.filter((m) => m.title.toLowerCase().includes(q))
})
const selected = computed(() => movies.find((m) => m.id === selectedId.value))

watch(selected, (m) => { draft.value = m?.description ?? ''; error.value = notice.value = '' }, { immediate: true })

const status = (description?: string) => (description?.trim() ? 'užpildytas' : 'neužpildytas')
const cancel = () => (draft.value = selected.value?.description ?? '')

async function save() {
  const m = selected.value
  if (!m || busy.value) return
  error.value = notice.value = ''
  busy.value = true
  try {
    await updateMovieDescription(m.id, draft.value.trim())
    notice.value = 'Aprašymas išsaugotas.'
  } catch (e) {
    error.value = (e as Error).message
  } finally {
    busy.value = false
  }
}
</script>

<template>
  <AdminTitle title="Filmų aprašymų tvarkymo langas" />

  <h2 class="mb-6 text-xl font-bold">Filmų aprašymai</h2>

  <p v-if="!movies.length" class="card p-5 text-muted">Kataloge nėra filmų.</p>
  <div v-else class="grid items-start gap-6 lg:grid-cols-[22rem_minmax(0,1fr)]">
    <div class="side">
      <input class="input" v-model="search" type="search" placeholder="Ieškoti filmo pagal pavadinimą" aria-label="Filmo paieška" />
      <ul class="card mt-4 max-h-[32rem] divide-y divide-line overflow-y-auto">
        <li v-for="m in visible" :key="m.id">
          <button type="button" class="block w-full cursor-pointer border-l-4 px-4 py-3 text-left" :class="m.id === selectedId ? 'border-accent bg-accent/10' : 'border-transparent hover:bg-paper'" @click="selectedId = m.id">
            <span class="block font-semibold">{{ m.title }}</span>
            <span class="block text-sm text-muted">Aprašymas: {{ status(m.description) }}</span>
          </button>
        </li>
        <li v-if="!visible.length" class="px-4 py-3 text-muted">Filmų nerasta.</li>
      </ul>
    </div>

    <form v-if="selected" class="card p-6" @submit.prevent="save">
      <div class="mb-5 flex flex-wrap items-baseline justify-between gap-2 text-muted [&_h3]:text-ink">
        <h3 class="text-xl font-bold">Filmo aprašymas</h3>
        <span>{{ selected.title }}</span>
      </div>

      <FormField label="Pavadinimas" :model-value="selected.title" readonly />

      <div class="field">
        <label for="desc" class="label">Aprašymas</label>
        <textarea class="input !h-52 py-3" id="desc" v-model="draft" :maxlength="MAX" placeholder="Čia redaguojamas filmo aprašymo tekstas..." />
        <p class="mt-2 text-right text-sm text-muted">{{ draft.length }} / {{ MAX }}</p>
      </div>

      <p v-if="error" class="mt-2 font-semibold text-red-700" role="alert">{{ error }}</p>
      <p v-if="notice" class="mt-2 font-semibold text-green-700" role="status">{{ notice }}</p>
      <div class="form-actions">
        <button type="submit" class="btn btn-primary" :disabled="busy">Išsaugoti aprašymą</button>
        <button type="button" class="btn" :disabled="busy" @click="cancel">Atšaukti</button>
      </div>
    </form>
  </div>
</template>

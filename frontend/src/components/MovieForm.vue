<script setup lang="ts">
import { reactive, watch } from 'vue'
import type { GenreOption, MovieInput } from '../data/catalogAdmin'
import FormField from './FormField.vue'

const props = defineProps<{
  submitLabel: string
  namePlaceholder: string
  genres: GenreOption[]
  initial?: MovieInput
}>()
const emit = defineEmits<{ submit: [form: MovieInput]; cancel: [] }>()

const form = reactive({
  title: '',
  releaseYear: '',
  description: '',
  posterUrl: '',
  genreIds: [] as number[],
})
const validationError = reactive({ text: '' })

watch(() => props.initial, (initial) => {
  form.title = initial?.title ?? ''
  form.releaseYear = initial ? String(initial.releaseYear) : ''
  form.description = initial?.description ?? ''
  form.posterUrl = initial?.posterUrl ?? ''
  form.genreIds = initial ? [...initial.genreIds] : []
}, { immediate: true })

function submit() {
  validationError.text = ''
  const releaseYear = Number(form.releaseYear)
  if (!Number.isInteger(releaseYear) || releaseYear < 1888 || releaseYear > new Date().getFullYear() + 5) {
    validationError.text = 'Įveskite tinkamus filmo išleidimo metus.'
    return
  }
  if (!form.genreIds.length) {
    validationError.text = 'Pasirinkite bent vieną žanrą.'
    return
  }
  emit('submit', {
    title: form.title.trim(),
    releaseYear,
    description: form.description.trim(),
    posterUrl: form.posterUrl.trim(),
    genreIds: [...form.genreIds],
  })
}
</script>

<template>
  <div class="grid items-start gap-8 lg:grid-cols-[minmax(0,1fr)_22rem]">
    <form class="card p-6" @submit.prevent="submit">
      <FormField v-model="form.title" label="Filmo pavadinimas" :placeholder="namePlaceholder" maxlength="255" />
      <FormField v-model="form.releaseYear" label="Išleidimo metai" type="number" min="1888" :max="new Date().getFullYear() + 5" />

      <fieldset class="mb-5">
        <legend class="label">Žanrai</legend>
        <p v-if="!genres.length" class="text-sm text-muted">Žanrų nėra. Pirmiausia pridėkite žanrą.</p>
        <div class="grid gap-2 sm:grid-cols-2">
          <label v-for="genre in genres" :key="genre.id" class="flex items-center gap-2">
            <input v-model="form.genreIds" type="checkbox" class="size-4 accent-accent" :value="genre.id" />
            {{ genre.name }}
          </label>
        </div>
      </fieldset>

      <FormField v-model="form.posterUrl" label="Plakato URL" type="url" maxlength="255" placeholder="https://..." :required="false" />
      <label for="description" class="label">Aprašymas</label>
      <textarea id="description" v-model="form.description" rows="6" maxlength="255" placeholder="Įveskite trumpą filmo aprašymą..." class="input !h-auto py-3" />
      <p v-if="validationError.text" class="mt-4 font-semibold text-red-700" role="alert">{{ validationError.text }}</p>
      <div class="form-actions">
        <button type="submit" class="btn btn-primary sm:min-w-56" :disabled="!genres.length">{{ submitLabel }}</button>
        <button type="button" class="btn" @click="emit('cancel')">Atšaukti</button>
      </div>
    </form>
    <aside>
      <img v-if="form.posterUrl" :src="form.posterUrl" alt="Filmo plakato peržiūra" class="aspect-[2/3] w-full rounded-md object-cover" />
      <div v-else class="poster aspect-[2/3]">Filmo plakatas</div>
      <h2 class="mt-5 text-xl font-bold">Plakato peržiūra</h2>
    </aside>
  </div>
</template>

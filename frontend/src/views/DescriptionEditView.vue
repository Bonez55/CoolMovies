<script setup lang="ts">
import { computed, reactive, ref, watch } from 'vue'
import AdminTitle from '../components/AdminTitle.vue'
import FormField from '../components/FormField.vue'
import { movies } from '../data/movies'

const MAX = 500
const list = movies.slice(0, 5)

// demo: 1st, 3rd and 5th movie already have a description
const saved = reactive<Record<string, string>>(
  Object.fromEntries(list.map((m, i) => [m.id, i % 2 === 0 ? 'Pavyzdinis filmo aprašymas.' : ''])),
)

const search = ref('')
const selectedId = ref<string>(String(list[0]?.id ?? ''))
const draft = ref('')

const visible = computed(() => {
  const q = search.value.trim().toLowerCase()
  return list.filter((m) => m.title.toLowerCase().includes(q))
})
const selected = computed(() => list.find((m) => String(m.id) === selectedId.value))

watch(selectedId, (id) => (draft.value = saved[id] ?? ''), { immediate: true })

const status = (id: string | number) => (saved[id] ? 'užpildytas' : 'neužpildytas')
const cancel = () => (draft.value = saved[selectedId.value] ?? '')
function save() {
  saved[selectedId.value] = draft.value.trim()
  console.log('Aprašymas (demo):', selectedId.value, saved[selectedId.value])
}
</script>

<template>
  <AdminTitle title="Filmų aprašų tvarkymo langas" />

  <h2 class="mb-6 text-xl font-bold">Filmų aprašymai</h2>

  <div class="grid items-start gap-6 lg:grid-cols-[22rem_minmax(0,1fr)]">
    <div class="side">
      <input class="input" v-model="search" type="search" placeholder="Ieškoti filmo pagal pavadinimą" aria-label="Filmo paieška" />
      <ul class="card mt-4 divide-y divide-line overflow-hidden">
        <li v-for="m in visible" :key="m.id">
          <button type="button" class="block w-full cursor-pointer border-l-4 px-4 py-3 text-left" :class="String(m.id) === selectedId ? 'border-accent bg-accent/10' : 'border-transparent hover:bg-paper'" @click="selectedId = String(m.id)">
            <span class="block font-semibold">{{ m.title }}</span>
            <span class="block text-sm text-muted">Aprašymas: {{ status(m.id) }}</span>
          </button>
        </li>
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

      <div class="form-actions">
        <button type="submit" class="btn btn-primary">Išsaugoti aprašymą</button>
        <button type="button" class="btn" @click="cancel">Atšaukti</button>
      </div>
    </form>
  </div>
</template>


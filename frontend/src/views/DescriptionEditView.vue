<script setup lang="ts">
import { computed, reactive, ref, watch } from 'vue'
import AdminTitle from '../../components/AdminTitle.vue'
import FormField from '../../components/FormField.vue'
import { movies } from '../../data/movies'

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

  <h2>Filmų aprašymai</h2>

  <div class="layout">
    <div class="side">
      <input v-model="search" type="search" placeholder="Ieškoti filmo pagal pavadinimą" aria-label="Filmo paieška" />
      <ul>
        <li v-for="m in visible" :key="m.id">
          <button type="button" :class="{ active: String(m.id) === selectedId }" @click="selectedId = String(m.id)">
            <span class="name">{{ m.title }}</span>
            <span class="state">Aprašymas: {{ status(m.id) }}</span>
          </button>
        </li>
      </ul>
    </div>

    <form v-if="selected" class="card" @submit.prevent="save">
      <div class="card-head">
        <h3>Filmo aprašymas</h3>
        <span>{{ selected.title }}</span>
      </div>

      <FormField label="Pavadinimas" :model-value="selected.title" readonly />

      <div class="field">
        <label for="desc">Aprašymas</label>
        <textarea id="desc" v-model="draft" :maxlength="MAX" placeholder="Čia redaguojamas filmo aprašymo tekstas..." />
        <p class="counter">{{ draft.length }} / {{ MAX }}</p>
      </div>

      <div class="form-actions">
        <button type="submit" class="btn btn-primary">Išsaugoti aprašymą</button>
        <button type="button" class="btn" @click="cancel">Atšaukti</button>
      </div>
    </form>
  </div>
</template>

<style scoped>
h2 { font-size: 22px; margin-bottom: 40px; }
.layout { display: grid; grid-template-columns: minmax(0, 368px) minmax(0, 1fr); gap: 26px; align-items: start; }

.side input { width: 100%; height: 48px; padding: 0 16px; border: 1px solid var(--border); background: #fff; color: var(--text); font: inherit; }
.side input::placeholder { color: var(--muted); }
ul { list-style: none; margin-top: 16px; background: #fff; border: 1px solid var(--border); }
li + li { border-top: 2px solid var(--panel); }
li button {
  display: block; width: 100%; padding: 14px 31px 14px 31px; border: 1px solid transparent; background: transparent;
  text-align: left; font: inherit; color: var(--text); cursor: pointer;
}
li button:hover { background: var(--bg); }
li button.active { background: #eaf0fd; border-color: var(--blue); }
.name { display: block; }
.state { display: block; color: var(--muted); font-size: 13px; margin-top: 4px; }

.card { background: #fff; border: 1px solid var(--border); padding: 20px 24px 40px; }
.card-head { display: flex; flex-wrap: wrap; align-items: center; justify-content: space-between; gap: 8px; margin-bottom: 28px; }
h3 { font-size: 22px; font-weight: 400; }
.card-head span, .counter { color: var(--muted); font-size: 13px; }
.field label { display: block; color: var(--muted); font-size: 12px; margin-bottom: 8px; }
textarea {
  display: block; width: 100%; min-height: 211px; padding: 20px 17px; border: 1px solid var(--border);
  background: var(--panel); color: var(--text); font: inherit; resize: vertical;
}
textarea::placeholder { color: var(--muted); }
.counter { text-align: right; margin-top: 12px; }

.form-actions { margin-top: 36px; }
.form-actions .btn-primary { min-width: 187px; }
.form-actions .btn:last-child { min-width: 118px; }

@media (max-width: 900px) { .layout { grid-template-columns: 1fr; } }
</style>

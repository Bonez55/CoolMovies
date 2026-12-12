<script setup lang="ts">
import { computed, reactive, ref } from 'vue'
import AdminTitle from '../components/AdminTitle.vue'

type Decision = 'approved' | 'removed'

const items = [1, 2, 3].map((n) => ({
  id: n,
  author: 'Vartotojo vardas',
  movie: `Filmo pavadinimas ${n}`,
  text: 'Pavyzdinis vartotojo komentaras apie filmą.',
  age: 'Pateikta prieš 2 val.',
}))

const initialSelection = [1, 2]
const decisions = reactive<Record<number, Decision>>({})
const selected = ref<number[]>([...initialSelection])

const visible = computed(() => items.filter((i) => !decisions[i.id]))
const chosen = computed(() => selected.value.filter((id) => visible.value.some((i) => i.id === id)))
const allChosen = computed(() => visible.value.length > 0 && chosen.value.length === visible.value.length)
const someChosen = computed(() => chosen.value.length > 0 && !allChosen.value)

const count = computed(() => {
  const n = visible.value.length
  const d = n % 10, h = n % 100
  const word = d === 0 || (h > 10 && h < 20) ? 'naujų komentarų' : d === 1 ? 'naujas komentaras' : 'nauji komentarai'
  return `${n} ${word}`
})

function toggleAll(e: Event) {
  selected.value = (e.target as HTMLInputElement).checked ? visible.value.map((i) => i.id) : []
}
function decide(ids: number[], decision: Decision) {
  ids.forEach((id) => (decisions[id] = decision))
  selected.value = selected.value.filter((id) => !ids.includes(id))
}
function reset() {
  Object.keys(decisions).forEach((k) => delete decisions[Number(k)])
  selected.value = [...initialSelection]
}
function save() {
  console.log('Sprendimai (demo):', { ...decisions })
}
</script>

<template>
  <AdminTitle title="Komentarų tvirtinimo langas" />

  <div class="mb-5 flex flex-wrap items-baseline justify-between gap-2 border-b border-line pb-3 text-muted [&_h2]:text-ink">
    <h2 class="text-xl font-bold">Laukiantys patvirtinimo</h2>
    <span>{{ count }}</span>
  </div>

  <div class="card mb-4 flex flex-wrap items-center gap-4 bg-panel p-4">
    <label class="flex cursor-pointer items-center gap-3 font-semibold">
      <input type="checkbox" class="size-4 accent-accent" :checked="allChosen" :indeterminate.prop="someChosen" @change="toggleAll" />
      Pasirinkti visus
    </label>
    <span class="text-muted">Pasirinkta: {{ chosen.length }}</span>
    <div class="flex flex-wrap gap-3 lg:ml-auto">
      <button type="button" class="btn btn-primary" :disabled="!chosen.length" @click="decide(chosen, 'approved')">Patvirtinti pasirinktus</button>
      <button type="button" class="btn" :disabled="!chosen.length" @click="decide(chosen, 'removed')">Atmesti</button>
    </div>
  </div>

  <article class="card mb-4 grid grid-cols-[auto_1fr] items-center gap-4 p-5 lg:grid-cols-[auto_1fr_auto_auto]" v-for="c in visible" :key="c.id">
    <input v-model="selected" type="checkbox" class="size-4 accent-accent" :value="c.id" :aria-label="`Pasirinkti: ${c.movie}`" />
    <div>
      <h3 class="font-bold">{{ c.author }} · {{ c.movie }}</h3>
      <p class="mt-2 text-muted">{{ c.text }}</p>
    </div>
    <span class="col-span-full text-sm text-muted lg:col-span-1">{{ c.age }}</span>
    <div class="col-span-full flex flex-wrap gap-3 lg:col-span-1">
      <button type="button" class="btn btn-primary" @click="decide([c.id], 'approved')">Patvirtinti</button>
      <button type="button" class="btn" @click="decide([c.id], 'removed')">Pašalinti</button>
    </div>
  </article>

  <p v-if="!visible.length" class="card p-8 text-center text-muted">Laukiančių komentarų nėra.</p>

  <div class="form-actions">
    <button type="button" class="btn btn-primary" @click="save">Išsaugoti pakeitimus</button>
    <button type="button" class="btn" @click="reset">Atšaukti</button>
  </div>
</template>


<script setup lang="ts">
import { computed, reactive, ref } from 'vue'
import AdminTitle from '../../components/AdminTitle.vue'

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

  <div class="section-head">
    <h2>Laukiantys patvirtinimo</h2>
    <span>{{ count }}</span>
  </div>

  <div class="bar">
    <label class="check all">
      <input type="checkbox" :checked="allChosen" :indeterminate.prop="someChosen" @change="toggleAll" />
      Pasirinkti visus
    </label>
    <span class="muted">Pasirinkta: {{ chosen.length }}</span>
    <div class="actions">
      <button type="button" class="btn btn-primary bulk" :disabled="!chosen.length" @click="decide(chosen, 'approved')">Patvirtinti pasirinktus</button>
      <button type="button" class="btn reject" :disabled="!chosen.length" @click="decide(chosen, 'removed')">Atmesti</button>
    </div>
  </div>

  <article v-for="c in visible" :key="c.id">
    <input v-model="selected" type="checkbox" :value="c.id" :aria-label="`Pasirinkti: ${c.movie}`" />
    <div>
      <h3>{{ c.author }} · {{ c.movie }}</h3>
      <p>{{ c.text }}</p>
    </div>
    <span class="age">{{ c.age }}</span>
    <div class="actions">
      <button type="button" class="btn btn-primary" @click="decide([c.id], 'approved')">Patvirtinti</button>
      <button type="button" class="btn remove" @click="decide([c.id], 'removed')">Pašalinti</button>
    </div>
  </article>

  <p v-if="!visible.length" class="empty">Laukiančių komentarų nėra.</p>

  <div class="form-actions">
    <button type="button" class="btn btn-primary" @click="save">Išsaugoti pakeitimus</button>
    <button type="button" class="btn" @click="reset">Atšaukti</button>
  </div>
</template>

<style scoped>
.section-head { display: flex; flex-wrap: wrap; align-items: center; justify-content: space-between; gap: 8px; margin-bottom: 36px; }
h2 { font-size: 22px; }
.section-head span, .empty, .muted, .age { color: var(--muted); font-size: 13px; }

.bar, article { display: grid; align-items: center; gap: 24px; background: #fff; border: 1px solid var(--border); }
.bar { grid-template-columns: auto 1fr auto; padding: 19px 24px; margin-bottom: 20px; }
article { grid-template-columns: 18px 1fr 190px auto; padding: 22px 24px 26px; margin-bottom: 20px; }
.check { display: inline-flex; align-items: center; gap: 16px; cursor: pointer; }
.check.all { min-width: 330px; }
input[type='checkbox'] { width: 18px; height: 18px; accent-color: var(--blue); cursor: pointer; }
h3 { font-size: 16px; font-weight: 400; }
article p { color: var(--muted); margin-top: 22px; }

.actions { display: flex; gap: 16px; }
.bulk { min-width: 209px; }
.reject { min-width: 124px; background: var(--bg); }
article .btn-primary { min-width: 161px; }
.remove { min-width: 171px; background: var(--bg); }
.btn:disabled { opacity: .5; cursor: not-allowed; }

.form-actions { margin-top: 40px; }
.form-actions .btn-primary { min-width: 187px; }
.form-actions .btn:last-child { min-width: 119px; }

@media (max-width: 1100px) {
  .bar, article { grid-template-columns: auto 1fr; }
  .bar .actions, article .actions, .age { grid-column: 1 / -1; }
  .check.all { min-width: 0; }
}
</style>

<script setup lang="ts">
import { reactive } from 'vue'
import FormField from './FormField.vue'

defineProps<{ submitLabel: string; namePlaceholder: string }>()
const emit = defineEmits<{ submit: [form: typeof form]; cancel: [] }>()

const genres = ['Pavyzdinis žanras 1', 'Pavyzdinis žanras 2', 'Pavyzdinis žanras 3', 'Pavyzdinis žanras 4']
const form = reactive({ title: '', genre: '', year: '', duration: '', director: '', description: '' })
</script>

<template>
  <div class="layout">
    <form class="card" @submit.prevent="emit('submit', form)">
      <FormField v-model="form.title" label="Filmo pavadinimas" :placeholder="namePlaceholder" />

      <div class="two">
        <div class="field">
          <label for="genre">Žanras</label>
          <select id="genre" v-model="form.genre" required>
            <option value="" disabled>Pasirinkite žanrą</option>
            <option v-for="g in genres" :key="g" :value="g">{{ g }}</option>
          </select>
        </div>
        <FormField v-model="form.year" label="Išleidimo metai" type="number" placeholder="Įveskite metus" />
        <FormField v-model="form.duration" label="Trukmė" type="number" placeholder="Trukmė minutėmis" />
        <FormField v-model="form.director" label="Režisierius" placeholder="Vardas ir pavardė" />
      </div>

      <div class="field">
        <label for="description">Aprašymas</label>
        <textarea id="description" v-model="form.description" rows="6" placeholder="Įveskite trumpą filmo aprašymą..." />
      </div>

      <!-- layout, gap and the tinted last button come from forms.css -->
      <div class="form-actions">
        <button type="submit" class="btn btn-primary">{{ submitLabel }}</button>
        <button type="button" class="btn" @click="emit('cancel')">Atšaukti</button>
      </div>
    </form>

    <aside>
      <div class="poster">Filmo plakatas</div>
      <h2>Filmo medijos maketas</h2>
      <p>Čia bus pateikiamas filmo plakatas.</p>
    </aside>
  </div>
</template>

<style scoped>
.layout { display: grid; grid-template-columns: minmax(0, 1fr) minmax(0, 406px); gap: 48px; align-items: start; }
.card { background: #fff; border: 1px solid var(--border); padding: 24px 23px 40px; }
.two { display: grid; grid-template-columns: repeat(2, minmax(0, 1fr)); gap: 0 24px; }
.field { margin-bottom: 18px; }
label { display: block; color: var(--muted); font-size: 12px; margin-bottom: 8px; }
select, textarea { width: 100%; padding: 0 16px; border: 1px solid var(--border); background: #fff; color: var(--text); font: inherit; }
select { height: 48px; }
textarea { display: block; padding: 16px; resize: vertical; min-height: 139px; }
textarea::placeholder { color: var(--muted); }

/* the mock has a wider primary button than forms.css gives it */
.form-actions .btn-primary { min-width: 267px; }
.form-actions .btn:last-child { min-width: 160px; }

.poster {
  display: grid; place-items: center; aspect-ratio: 650 / 573; background: var(--panel); border: 1px solid var(--border);
  color: var(--muted); font-size: 11px; text-transform: uppercase;
}
h2 { font-size: 20px; margin-top: 30px; }
aside p { color: var(--muted); margin-top: 16px; }

@media (max-width: 900px) {
  .layout { grid-template-columns: 1fr; gap: 32px; }
  .two { grid-template-columns: 1fr; }
}
</style>

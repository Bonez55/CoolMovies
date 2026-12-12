<script setup lang="ts">
import { computed, ref } from 'vue'
import PageTitle from '../components/PageTitle.vue'
import SideLayout from '../components/SideLayout.vue'
import { findMovie } from '../data/movies'

const props = defineProps<{ id: string; mode: 'rate' | 'comment' | 'recommend' }>()
const config = {
  rate: { title: 'Vertinimo langas', submit: 'Išsaugoti įvertinimą' },
  comment: { title: 'Komentavimo langas', submit: 'Skelbti komentarą' },
  recommend: { title: 'Filmo rekomendavimo forma', submit: 'Siųsti rekomendaciją' },
}
const current = computed(() => config[props.mode])
const movie = computed(() => findMovie(props.id)!)
const rating = ref('')
const email = ref('')
const text = ref('')
const message = ref('')

function submit() {
  // TODO: send the value for this mode to the Spring Boot API
  message.value = 'Forma dar neprijungta prie serverio.'
}
</script>

<template>
  <PageTitle :title="current.title" />
  <SideLayout :heading="movie.title" :slogan="['Pasidalinkite', 'savo nuomone.']">
    <form @submit.prevent="submit">
      <template v-if="mode === 'rate'">
        <label>Jūsų įvertinimas
          <select v-model="rating" required>
            <option value="" disabled>Pasirinkite įvertinimą nuo 1 iki 10</option>
            <option v-for="n in 10" :key="n" :value="String(n)">{{ n }}</option>
          </select>
        </label>
        <p class="hint">1 – nepatiko · 10 – puikus filmas</p>
      </template>
      <template v-else>
        <label v-if="mode === 'recommend'">Gavėjo el. paštas
          <input v-model="email" type="email" required placeholder="vardas@pavyzdys.lt" />
        </label>
        <label>{{ mode === 'comment' ? 'Jūsų komentaras' : 'Žinutė' }}
          <textarea v-model="text" required :rows="mode === 'comment' ? 8 : 7"
            :placeholder="mode === 'comment' ? 'Pasidalinkite mintimis apie filmą...' : 'Parašykite rekomendaciją...'" />
        </label>
      </template>
      <div class="actions">
        <button class="btn btn-primary">{{ current.submit }}</button>
        <RouterLink :to="`/filmai/${id}`" class="btn">Atšaukti</RouterLink>
      </div>
      <p v-if="message" class="hint" role="status">{{ message }}</p>
    </form>
    <template #note>Demonstracinė forma.<br />Įvesties laukai pateikti kaip maketas.</template>
  </SideLayout>
</template>

<style scoped>
label { display: block; color: var(--muted); font-size: 12px; margin-bottom: 36px; }
input, select, textarea { display: block; width: 100%; margin-top: 10px; padding: 12px 15px; background: #fff; border: 1px solid var(--border); font: 15px/1.5 inherit; font-family: inherit; color: var(--text); }
textarea { resize: vertical; }
.hint { color: var(--muted); font-size: 14px; }
.actions { display: flex; flex-wrap: wrap; gap: 16px; margin: 56px 0 0; }
.actions button { min-width: 279px; }
.actions a { min-width: 167px; }
</style>

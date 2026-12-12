<script setup lang="ts">
import { reactive } from 'vue'
import { useRouter } from 'vue-router'
import AdminTitle from '../../components/AdminTitle.vue'
import { movies } from '../../data/movies'

const router = useRouter()
const form = reactive({ movieId: '', description: '' })

function save() {
  console.log('Aprašymas (demo):', { ...form })
}
</script>

<template>
  <AdminTitle title="Filmų aprašymų tvarkymo langas" />

  <select v-model="form.movieId" class="picker" aria-label="Filmas">
    <option value="" disabled>Pasirinkite filmą: filmo pavadinimas</option>
    <option v-for="m in movies" :key="m.id" :value="m.id">{{ m.title }}</option>
  </select>

  <form class="card" @submit.prevent="save">
    <h2>Filmo aprašymas</h2>
    <textarea
      v-model="form.description"
      rows="10"
      placeholder="Čia pateikiamas redaguojamo filmo aprašymo tekstas..."
      aria-label="Filmo aprašymas"
    />
    <div class="form-actions">
      <button type="submit" class="btn btn-primary">Išsaugoti aprašymą</button>
      <button type="button" class="btn" @click="router.back()">Atšaukti</button>
    </div>
  </form>
</template>

<style scoped>
.picker { width: 100%; height: 48px; padding: 0 16px; border: 1px solid var(--border); background: #fff; color: var(--muted); font: inherit; }
.card { background: #fff; border: 1px solid var(--border); padding: 24px 23px 28px; margin-top: 40px; }
h2 { font-size: 24px; margin-bottom: 28px; }
textarea {
  display: block; width: 100%; min-height: 225px; padding: 20px 17px; border: 1px solid var(--border);
  background: var(--bg); color: var(--text); font: inherit; resize: vertical;
}
textarea::placeholder { color: var(--muted); }
.form-actions .btn-primary { min-width: 280px; }
.form-actions .btn:last-child { min-width: 167px; }
</style>

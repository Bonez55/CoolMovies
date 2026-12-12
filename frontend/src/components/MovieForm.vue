<script setup lang="ts">
import { reactive } from 'vue'
import FormField from './FormField.vue'

defineProps<{ submitLabel: string; namePlaceholder: string }>()
const emit = defineEmits<{ submit: [form: typeof form]; cancel: [] }>()

const genres = ['Pavyzdinis žanras 1', 'Pavyzdinis žanras 2', 'Pavyzdinis žanras 3', 'Pavyzdinis žanras 4']
const form = reactive({ title: '', genre: '', year: '', duration: '', director: '', description: '' })
</script>

<template>
  <div class="grid items-start gap-8 lg:grid-cols-[minmax(0,1fr)_22rem]">
    <form class="card p-6" @submit.prevent="emit('submit', form)">
      <FormField v-model="form.title" label="Filmo pavadinimas" :placeholder="namePlaceholder" />
      <div class="grid gap-x-5 sm:grid-cols-2">
        <div class="mb-5">
          <label for="genre" class="label">Žanras</label>
          <select id="genre" v-model="form.genre" required class="input">
            <option value="" disabled>Pasirinkite žanrą</option>
            <option v-for="g in genres" :key="g" :value="g">{{ g }}</option>
          </select>
        </div>
        <FormField v-model="form.year" label="Išleidimo metai" type="number" placeholder="Įveskite metus" />
        <FormField v-model="form.duration" label="Trukmė" type="number" placeholder="Trukmė minutėmis" />
        <FormField v-model="form.director" label="Režisierius" placeholder="Vardas ir pavardė" />
      </div>
      <label for="description" class="label">Aprašymas</label>
      <textarea id="description" v-model="form.description" rows="6" placeholder="Įveskite trumpą filmo aprašymą..." class="input !h-auto py-3" />
      <div class="form-actions">
        <button type="submit" class="btn btn-primary sm:min-w-56">{{ submitLabel }}</button>
        <button type="button" class="btn" @click="emit('cancel')">Atšaukti</button>
      </div>
    </form>
    <aside>
      <div class="poster aspect-[2/3]">Filmo plakatas</div>
      <h2 class="mt-5 text-xl font-bold">Filmo medijos maketas</h2>
      <p class="mt-2 text-muted">Čia bus pateikiamas filmo plakatas.</p>
    </aside>
  </div>
</template>


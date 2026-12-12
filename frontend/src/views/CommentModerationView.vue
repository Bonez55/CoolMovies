<script setup lang="ts">
import { ref } from 'vue'
import AdminTitle from '../components/AdminTitle.vue'

const comments = ref([1, 2, 3].map((n) => ({
  id: n,
  author: 'Vartotojo vardas',
  movie: `Filmo pavadinimas ${n}`,
  text: 'Pavyzdinis vartotojo komentaras apie filmą.',
})))

function resolve(id: number, approved: boolean) {
  console.log(approved ? 'Patvirtinta' : 'Pašalinta', id)
  comments.value = comments.value.filter((c) => c.id !== id)
}
</script>

<template>
  <AdminTitle title="Komentarų moderavimo langas" />

  <div class="mb-5 flex flex-wrap items-baseline justify-between gap-2 border-b border-line pb-3 text-muted [&_h2]:text-ink">
    <h2 class="text-xl font-bold">Peržiūros laukiantys komentarai</h2>
    <span>Demonstraciniai įrašai</span>
  </div>

  <article class="card mb-4 flex flex-wrap items-center justify-between gap-4 p-5" v-for="c in comments" :key="c.id">
    <div>
      <h3 class="font-bold">{{ c.author }} · {{ c.movie }}</h3>
      <p class="mt-2 text-muted">{{ c.text }}</p>
    </div>
    <div class="flex gap-3">
      <button type="button" class="btn btn-primary" @click="resolve(c.id, true)">Patvirtinti</button>
      <button type="button" class="btn" @click="resolve(c.id, false)">Pašalinti</button>
    </div>
  </article>

  <p v-if="!comments.length" class="card p-8 text-center text-muted">Peržiūros laukiančių komentarų nėra.</p>
</template>


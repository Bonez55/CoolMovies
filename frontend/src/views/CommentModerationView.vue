<script setup lang="ts">
import { ref } from 'vue'
import AdminTitle from '../../components/AdminTitle.vue'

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

  <div class="section-head">
    <h2>Peržiūros laukiantys komentarai</h2>
    <span>Demonstraciniai įrašai</span>
  </div>

  <article v-for="c in comments" :key="c.id">
    <div>
      <h3>{{ c.author }} · {{ c.movie }}</h3>
      <p>{{ c.text }}</p>
    </div>
    <div class="actions">
      <button type="button" class="btn btn-primary" @click="resolve(c.id, true)">Patvirtinti</button>
      <button type="button" class="btn" @click="resolve(c.id, false)">Pašalinti</button>
    </div>
  </article>

  <p v-if="!comments.length" class="empty">Peržiūros laukiančių komentarų nėra.</p>
</template>

<style scoped>
.section-head { display: flex; flex-wrap: wrap; align-items: center; justify-content: space-between; gap: 8px; margin-bottom: 32px; }
h2 { font-size: 22px; }
.section-head span, .empty { color: var(--muted); font-size: 13px; }
article {
  display: flex; flex-wrap: wrap; align-items: center; justify-content: space-between; gap: 16px;
  background: #fff; border: 1px solid var(--border); padding: 22px 23px 28px; margin-bottom: 20px;
}
h3 { font-size: 16px; font-weight: 400; }
article p { color: var(--muted); margin-top: 24px; }
.actions { display: flex; gap: 16px; }
.actions .btn-primary { min-width: 161px; }
.actions .btn:not(.btn-primary) { min-width: 171px; background: var(--bg); }
</style>

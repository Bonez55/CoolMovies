<script setup lang="ts">
import { reactive } from 'vue'
import PageTitle from '../components/PageTitle.vue'
import DataTable from '../components/DataTable.vue'
import RatingPicker from '../components/RatingPicker.vue'
import CommentPicker from '../components/CommentPicker.vue'
import { movies } from '../data/movies'

// demo: one row per comment state shown in the mock (sample / preset / preset / empty)
const comments = ['Pavyzdinio komentaro tekstas...', 'Puikus filmas!', 'Verta pažiūrėti.', '']
const rows = reactive(
  movies.slice(0, 4).map((m, i) => ({
    id: m.id,
    title: m.title,
    rating: (m.rating ?? null) as number | null,
    comment: comments[i] ?? '',
  })),
)
</script>

<template>
  <PageTitle title="Mano komentarų ir vertinimų langas" />

  <div class="section-head">
    <h2>Jūsų veikla vienoje vietoje</h2>
    <RouterLink to="/filmai" class="btn btn-primary">Rasti filmą</RouterLink>
  </div>

  <DataTable plain>
    <thead>
      <tr>
        <th>Filmas</th>
        <th>Mano įvertinimas</th>
        <th>Komentaras</th>
        <th>Veiksmai</th>
      </tr>
    </thead>
    <tbody>
      <tr v-for="r in rows" :key="r.id">
        <td class="title">{{ r.title }}</td>
        <td><RatingPicker v-model="r.rating" /></td>
        <td><CommentPicker v-model="r.comment" /></td>
        <td><RouterLink :to="`/filmai/${r.id}`" class="btn">Peržiūrėti</RouterLink></td>
      </tr>
    </tbody>
  </DataTable>
</template>

<style scoped>
.section-head { display: flex; flex-wrap: wrap; align-items: center; justify-content: space-between; gap: 16px; margin-bottom: 36px; }
h2 { font-size: 22px; }
.section-head .btn { min-width: 200px; }
.title { font-size: 18px; }
td .btn { background: var(--bg); }
</style>

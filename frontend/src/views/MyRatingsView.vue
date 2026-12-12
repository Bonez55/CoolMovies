<script setup lang="ts">
import PageTitle from '../components/PageTitle.vue'
import DataTable from '../components/DataTable.vue'
import { movies } from '../data/movies'

const rows = movies.slice(0, 4)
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
      <tr v-for="movie in rows" :key="movie.id">
        <td class="title">{{ movie.title }}</td>
        <td><RouterLink :to="`/filmai/${movie.id}`" class="link">{{ movie.rating ?? '—' }} / 10</RouterLink></td>
        <td><RouterLink :to="`/filmai/${movie.id}`" class="link">Pavyzdinio komentaro tekstas...</RouterLink></td>
        <td><RouterLink :to="`/filmai/${movie.id}`" class="btn">Peržiūrėti</RouterLink></td>
      </tr>
    </tbody>
  </DataTable>
</template>

<style scoped>
.section-head { display: flex; flex-wrap: wrap; align-items: center; justify-content: space-between; gap: 16px; margin-bottom: 36px; }
h2 { font-size: 22px; }
.section-head .btn { min-width: 200px; }
.title { font-size: 18px; }
.link { color: var(--blue); text-decoration: underline; }
td .btn { background: var(--bg); }
</style>

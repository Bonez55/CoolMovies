<script setup lang="ts">
import AdminTitle from '../../components/AdminTitle.vue'

const areas = [
  { no: '01', title: 'Pridėti filmą', text: 'Naujo filmo duomenų forma.', to: '/administravimas/filmai/naujas' },
  { no: '02', title: 'Redaguoti filmą', text: 'Esamo filmo informacijos maketas.', to: '/administravimas/filmai/redaguoti' },
  { no: '03', title: 'Valdyti žanrus', text: 'Filmų žanrų sąrašas ir įvestis.', to: '/administravimas/zanrai' },
  { no: '04', title: 'Valdyti vaidmenis', text: 'Vartotojų ir jų vaidmenų lentelė.', to: '/administravimas/vaidmenys' },
]
</script>

<template>
  <AdminTitle title="Administravimo langas" />

  <h2>Pasirinkite valdymo sritį</h2>
  <div class="grid">
    <article v-for="a in areas" :key="a.no">
      <span class="no">{{ a.no }}</span>
      <h3>{{ a.title }}</h3>
      <p>{{ a.text }}</p>
      <RouterLink :to="a.to" class="btn btn-primary">Atidaryti</RouterLink>
    </article>
  </div>
</template>

<style scoped>
h2 { font-size: 22px; margin-bottom: 40px; }
.grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(min(420px, 100%), 1fr)); gap: 24px; }
article { display: flex; flex-direction: column; background: #fff; border: 1px solid var(--border); padding: 22px 23px 22px; min-height: 205px; }
.no { color: var(--blue); font-size: 13px; }
h3 { font-size: 24px; font-weight: 400; margin-top: 10px; }
p { color: var(--muted); margin-top: 8px; }
.btn { align-self: flex-end; margin-top: auto; min-width: 187px; }
</style>

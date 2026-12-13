<script setup lang="ts">
import AdminTitle from '../components/AdminTitle.vue'

const areas = [
  { no: '01', title: 'Pridėti filmą', text: 'Naujo filmo duomenų forma.', to: '/administravimas/filmai/naujas' },
  { no: '02', title: 'Redaguoti filmą', text: 'Redaguoti filmo katalogo duomenis.', to: '/administravimas/filmai/redaguoti' },
  { no: '03', title: 'Archyvuoti filmą', text: 'Pašalinti filmą iš viešo katalogo.', to: '/administravimas/filmai/trinti' },
  { no: '04', title: 'Valdyti žanrus', text: 'Filmų žanrų sąrašas ir įvestis.', to: '/administravimas/zanrai' },
  { no: '05', title: 'Valdyti vaidmenis', text: 'Vartotojų ir jų vaidmenų lentelė.', to: '/administravimas/vaidmenys' },
  { no: '06', title: 'Valdyti aktorius', text: 'Aktorių sąrašas, nauji įrašai ir jų koregavimas.', to: '/administravimas/aktoriai' },
  { no: '07', title: 'Tvarkyti filmų aprašymus', text: 'Filmų aprašymų peržiūra ir redagavimas.', to: '/administravimas/aprasymai' },
  { no: '08', title: 'Populiarumo ataskaita', text: 'Populiariausių filmų ataskaita PDF arba CSV formatu.', to: '/administravimas/ataskaitos' },
  { no: '09', title: 'Moderavimas', text: 'Komentarų tvirtinimas ir netinkamų komentarų slėpimas.', to: '/moderavimas' },
]
</script>

<template>
  <AdminTitle title="Administravimo langas" />

  <h2 class="mb-6 text-xl font-bold">Pasirinkite valdymo sritį</h2>
  <div class="grid gap-5 md:grid-cols-2">
    <article class="card flex flex-col p-6 hover:border-ink" v-for="a in areas" :key="a.no">
      <h3 class="text-xl font-bold">{{ a.title }}</h3>
      <p class="mb-6 mt-2 text-muted">{{ a.text }}</p>
      <RouterLink :to="a.to" class="btn btn-primary mt-auto self-end sm:min-w-40">Atidaryti</RouterLink>
    </article>
  </div>
</template>


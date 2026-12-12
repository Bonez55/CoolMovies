<script setup lang="ts">
const quickLinks = [
  { to: '/filmai', label: 'Filmų sąrašas' },
  { to: '/paieska', label: 'Paieška' },
  { to: '/megstami', label: 'Mėgstami filmai' },
  // TODO: show these two only to the matching user roles
  { to: '/administravimas', label: 'Administravimas' },
  { to: '/moderavimas', label: 'Moderavimas' },
]
</script>

<template>
  <p class="eyebrow mt-10">Filmų erdvė</p>
  <h1 class="page-title">Pagrindinis langas</h1>

  <div class="grid gap-8 lg:grid-cols-[2fr_1fr]">
    <section class="rounded-md bg-ink p-6 text-white sm:p-10">
      <p class="text-sm text-white/70">Filmo vieta</p>
      <h2 class="mt-10 text-4xl font-bold">Filmo pavadinimas</h2>
      <p class="mt-2 text-white/70">Žanras · Metai · Trukmė</p>
      <RouterLink to="/filmai" class="btn btn-primary mt-8 hover:!bg-white hover:!text-ink">Peržiūrėti filmus</RouterLink>
    </section>

    <section>
      <h2 class="text-2xl font-bold">Jūsų kino erdvė</h2>
      <p class="mb-6 mt-3 text-muted">Atraskite filmus, dalinkitės vertinimais ir išsaugokite mėgstamiausius.</p>
      <div class="grid gap-3 sm:grid-cols-2">
        <RouterLink to="/profilis" class="btn">Redaguoti profilį</RouterLink>
        <RouterLink to="/rekomendacijos" class="btn">Rekomendacijos</RouterLink>
        <RouterLink to="/mano-vertinimai" class="btn sm:col-span-2">Mano komentarai ir vertinimai</RouterLink>
      </div>
    </section>
  </div>

  <h2 class="mb-4 mt-12 text-xl font-bold">Greitoji prieiga</h2>
  <nav class="grid grid-cols-[repeat(auto-fit,minmax(12rem,1fr))] gap-3" aria-label="Greitoji prieiga">
    <RouterLink v-for="link in quickLinks" :key="link.to" :to="link.to" class="btn">{{ link.label }}</RouterLink>
  </nav>
  <p class="mt-8 text-muted">Atrinkite pagal žanrą. Palyginkite. Raskite kitą filmą vakarui.</p>
</template>


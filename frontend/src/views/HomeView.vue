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
  <p class="eyebrow">Filmų erdvė</p>
  <h1 class="page-title">Pagrindinis langas</h1>

  <div class="top">
    <section class="hero">
      <p class="label">Filmo vieta</p>
      <h2>Filmo pavadinimas</h2>
      <p class="meta">Žanras · Metai · Trukmė</p>
      <RouterLink to="/filmai" class="btn btn-primary">Peržiūrėti filmus</RouterLink>
    </section>

    <section>
      <h2 class="space-title">Jūsų kino erdvė</h2>
      <p class="intro">Atraskite filmus, dalinkitės vertinimais ir išsaugokite mėgstamiausius.</p>
      <div class="account">
        <RouterLink to="/profilis" class="btn">Redaguoti profilį</RouterLink>
        <RouterLink to="/rekomendacijos" class="btn">Rekomendacijos</RouterLink>
        <RouterLink to="/mano-vertinimai" class="btn wide">Mano komentarai ir vertinimai</RouterLink>
      </div>
    </section>
  </div>

  <h2 class="quick-title">Greitoji prieiga</h2>
  <nav class="quick" aria-label="Greitoji prieiga">
    <RouterLink v-for="link in quickLinks" :key="link.to" :to="link.to" class="btn">{{ link.label }}</RouterLink>
  </nav>
  <p class="tagline">Atrinkite pagal žanrą. Palyginkite. Raskite kitą filmą vakarui.</p>
</template>

<style scoped>
.top { display: grid; grid-template-columns: minmax(0, 791px) minmax(0, 1fr); gap: 48px; }
.hero { background: var(--panel); border: 1px solid var(--border); padding: 25px 27px 31px; }
.hero .label { color: var(--muted); font-size: 11px; text-transform: uppercase; }
.hero h2 { font-size: 36px; margin: 54px 0 12px; }
.meta { color: var(--muted); }
.hero .btn { margin-top: 41px; min-width: 190px; }
.space-title { font-size: 26px; }
.intro { max-width: 300px; margin: 18px 0 37px; color: var(--muted); font-size: 16px; }
.account { display: grid; grid-template-columns: 1fr 1fr; gap: 16px; }
.wide { grid-column: 1 / -1; }
.quick-title { font-size: 22px; margin: 48px 0 22px; }
.quick { display: grid; grid-template-columns: repeat(auto-fit, minmax(200px, 1fr)); gap: 24px; }
.tagline { margin-top: 45px; color: var(--muted); font-size: 16px; }

@media (max-width: 1000px) {
  .top { grid-template-columns: 1fr; }
}
</style>
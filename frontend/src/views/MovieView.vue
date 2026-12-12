<script setup lang="ts">
import { computed } from 'vue'
import PageTitle from '../components/PageTitle.vue'
import { findMovie, favorites, meta } from '../data/movies'

const props = defineProps<{ id: string }>()
const movie = computed(() => findMovie(props.id)!)
</script>

<template>
  <PageTitle title="Filmo informacijos langas" />
  <div class="info">
    <div class="poster">Filmo plakatas</div>
    <div>
      <div class="top">
        <div>
          <h2 class="name">{{ movie.title }}</h2>
          <p class="muted">{{ meta(movie) }}</p>
        </div>
        <p class="score"><b>{{ movie.rating ?? '—' }} / 10</b><span class="muted">Bendras įvertinimas</span></p>
      </div>
      <h3>Filmo aprašymas</h3>
      <p class="muted">Čia pateikiamas trumpas filmo aprašymas, siužeto santrauka ir pagrindinė informacija.</p>
      <p class="line">Režisierius: vardas ir pavardė</p>
      <p>Aktoriai: aktorius 1, aktorius 2, aktorius 3</p>
      <div class="actions">
        <RouterLink :to="`/filmai/${id}/vertinti`" class="btn btn-primary">Įvertinti filmą</RouterLink>
        <RouterLink :to="`/filmai/${id}/komentuoti`" class="btn">Komentuoti</RouterLink>
        <button class="btn" :disabled="favorites.has(movie.id)" @click="favorites.add(movie.id)">
          {{ favorites.has(movie.id) ? 'Mėgstamuose' : 'Į mėgstamus' }}
        </button>
        <RouterLink :to="`/filmai/${id}/rekomenduoti`" class="btn">Rekomenduoti</RouterLink>
      </div>
    </div>
  </div>
  <h2 class="reviews">Komentarai ir vertinimai</h2>
  <article>
    <div class="top"><span>Vartotojo vardas</span><span class="blue">— / 10</span></div>
    <p class="muted">Čia bus rodomas vartotojo komentaras apie filmą.</p>
  </article>
</template>

<style scoped>
.info { display: grid; grid-template-columns: 279px 1fr; gap: 48px; }
.poster { display: grid; place-items: center; min-height: 363px; background: var(--panel); border: 1px solid var(--border); color: var(--muted); font-size: 11px; text-transform: uppercase; }
.top { display: flex; flex-wrap: wrap; justify-content: space-between; gap: 16px; }
.name { font-size: 36px; }
.muted { color: var(--muted); }
.score { text-align: center; margin-right: 80px; }
.score b { display: block; font-size: 36px; font-weight: 400; }
h3 { font-size: 20px; font-weight: 400; margin: 28px 0 8px; }
.line { margin: 28px 0 10px; }
.actions { display: grid; grid-template-columns: repeat(auto-fit, minmax(180px, 1fr)); gap: 16px; margin-top: 36px; }
.reviews { font-size: 26px; margin: 56px 0 16px; }
article { background: #fff; border: 1px solid var(--border); padding: 17px 23px 36px; }
article p { margin-top: 14px; }
.blue { color: var(--blue); margin-right: 50px; }
@media (max-width: 800px) {
  .info { grid-template-columns: 1fr; }
  .score, .blue { margin-right: 0; }
}
</style>

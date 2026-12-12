<script setup lang="ts">
import { computed } from 'vue'
import { meta, type Movie } from '../data/movies'

const props = defineProps<{ heading: string; items: Movie[] }>()
const count = computed(() => {
  const n = props.items.length
  const d = n % 10, h = n % 100
  const word = d === 0 || (h > 10 && h < 20) ? 'filmų' : d === 1 ? 'filmas' : 'filmai'
  return `${n} ${word}`
})
</script>

<template>
  <div class="head">
    <h2>{{ heading }}</h2>
    <span>{{ count }} · Pavyzdiniai duomenys</span>
  </div>
  <div class="grid">
    <article v-for="movie in items" :key="movie.id">
      <div class="poster">Filmo plakatas</div>
      <div class="body">
        <h3>{{ movie.title }}</h3>
        <p class="meta">{{ meta(movie) }}</p>
        <p>Įvertinimas: {{ movie.rating ?? '—' }} / 10</p>
        <div class="actions">
          <slot :movie="movie">
            <RouterLink :to="`/filmai/${movie.id}`" class="btn btn-primary">Peržiūrėti</RouterLink>
          </slot>
        </div>
      </div>
    </article>
  </div>
  <p class="foot">Rodomi demonstraciniai filmų įrašai.</p>
</template>

<style scoped>
.head { display: flex; flex-wrap: wrap; justify-content: space-between; gap: 8px; margin: 45px 0 20px; }
h2 { font-size: 16px; }
.head span, .foot, .meta { color: var(--muted); font-size: 13px; }
.grid { display: grid; grid-template-columns: repeat(auto-fill, minmax(min(300px, 100%), 1fr)); gap: 24px; }
article { background: #fff; border: 1px solid var(--border); padding: 15px 15px 22px; }
.poster {
  display: grid; place-items: center; height: 170px; background: var(--panel); border: 1px solid var(--border);
  color: var(--muted); font-size: 11px; text-transform: uppercase;
}
.body { padding: 20px 4px 0; }
h3 { font-size: 24px; font-weight: 400; }
.body p { margin-top: 6px; }
.actions { display: flex; gap: 16px; margin-top: 28px; }
.actions :deep(.btn), .actions :slotted(.btn) { flex: 1; }
.foot { margin-top: 30px; }
</style>

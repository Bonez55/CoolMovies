<script setup lang="ts">
import { onMounted, ref } from 'vue'
import AdminTitle from '../components/AdminTitle.vue'
import { loadFlaggedComments, loadPendingComments, isHidden } from '../data/moderation'

const pending = ref<number | null>(null)
const flagged = ref<number | null>(null)

// Counts are a convenience: the hub still works if they cannot be loaded
onMounted(async () => {
  const [p, f] = await Promise.allSettled([loadPendingComments(), loadFlaggedComments()])
  if (p.status === 'fulfilled') pending.value = p.value.length
  if (f.status === 'fulfilled') flagged.value = f.value.filter((c) => !isHidden(c)).length
})
</script>

<template>
  <AdminTitle title="Moderavimo langas" />

  <h2 class="mb-6 text-xl font-bold">Pasirinkite moderavimo sritį</h2>
  <div class="grid gap-5 md:grid-cols-2">
    <article class="card flex flex-col p-6 hover:border-ink">
      <h3 class="text-xl font-bold">Populiarumo ataskaita</h3>
      <p class="mb-6 mt-2 text-muted">Populiariausių filmų ataskaita PDF arba CSV formatu.</p>
      <RouterLink to="/moderavimas/ataskaitos" class="btn btn-primary mt-auto self-end sm:min-w-40">Atidaryti</RouterLink>
    </article>
    <article class="card flex flex-col p-6 hover:border-ink">
      <h3 class="text-xl font-bold">Valdyti aktorius</h3>
      <p class="mb-6 mt-2 text-muted">Aktorių sąrašas, nauji įrašai ir jų koregavimas.</p>
      <RouterLink to="/moderavimas/aktoriai" class="btn btn-primary mt-auto self-end sm:min-w-40">Atidaryti</RouterLink>
    </article>
    <article class="card flex flex-col p-6 hover:border-ink">
      <h3 class="text-xl font-bold">Tvarkyti filmų aprašymus</h3>
      <p class="mb-6 mt-2 text-muted">Filmų aprašymų peržiūra ir redagavimas.</p>
      <RouterLink to="/moderavimas/aprasymai" class="btn btn-primary mt-auto self-end sm:min-w-40">Atidaryti</RouterLink>
    </article>
    <article class="card flex flex-col p-6 hover:border-ink">
      <h3 class="text-xl font-bold">Nepatvirtinti komentarai</h3>
      <p class="mb-6 mt-2 text-muted">Naujų komentarų peržiūra, tvirtinimas arba atmetimas.<span v-if="pending !== null"> Laukia: {{ pending }}.</span></p>
      <RouterLink to="/moderavimas/komentarai" class="btn btn-primary mt-auto self-end sm:min-w-40">Atidaryti</RouterLink>
    </article>
    <article class="card flex flex-col p-6 hover:border-ink">
      <h3 class="text-xl font-bold">Netinkami komentarai</h3>
      <p class="mb-6 mt-2 text-muted">Pažymėtų komentarų sąrašas ir jų slėpimas.<span v-if="flagged !== null"> Nepaslėpta: {{ flagged }}.</span></p>
      <RouterLink to="/moderavimas/netinkami" class="btn btn-primary mt-auto self-end sm:min-w-40">Atidaryti</RouterLink>
    </article>
  </div>
</template>

<script setup lang="ts">
import { useRouter } from 'vue-router'
import PageTitle from '../components/PageTitle.vue'
import SideLayout from '../components/SideLayout.vue'
import { favorites } from '../data/movies'

const props = defineProps<{ id: string }>()
const router = useRouter()
function remove() {
  favorites.delete(Number(props.id))
  router.push('/megstami')
}
</script>

<template>
  <PageTitle title="Patvirtinimo langas" />
  <SideLayout heading="Pašalinti iš mėgstamų?" :slogan="['Jūsų sąrašas.', 'Jūsų pasirinkimas.']">
    <p>Ar tikrai norite pašalinti šį filmą iš mėgstamų filmų sąrašo?</p>
    <p class="small">Šį filmą vėliau galėsite pridėti iš naujo.</p>
    <div class="actions">
      <button class="btn btn-primary" @click="remove">Taip, pašalinti</button>
      <RouterLink to="/megstami" class="btn">Atšaukti</RouterLink>
    </div>
    <template #note>Tvarkykite mėgstamus filmus vienoje vietoje.</template>
  </SideLayout>
</template>

<style scoped>
p { color: var(--muted); }
.small { margin-top: 40px; font-size: 14px; }
.actions { display: flex; flex-wrap: wrap; gap: 16px; margin-top: 56px; }
.btn-primary { min-width: 279px; }
.actions a { min-width: 167px; }
</style>

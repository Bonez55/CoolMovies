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
    <p class="text-muted">Ar tikrai norite pašalinti šį filmą iš mėgstamų filmų sąrašo?</p>
    <p class="mt-6 text-sm text-muted">Šį filmą vėliau galėsite pridėti iš naujo.</p>
    <div class="mt-8 flex flex-wrap gap-3">
      <button class="btn btn-primary" @click="remove">Taip, pašalinti</button>
      <RouterLink to="/megstami" class="btn">Atšaukti</RouterLink>
    </div>
    <template #note>Tvarkykite mėgstamus filmus vienoje vietoje.</template>
  </SideLayout>
</template>


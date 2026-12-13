<script setup lang="ts">
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import PageTitle from '../components/PageTitle.vue'
import SideLayout from '../components/SideLayout.vue'
import { isLoggedIn } from '../data/auth'
import { removeFavorite } from '../data/favorites'
import { findMovie } from '../data/movies'

const props = defineProps<{ id: string }>()
const router = useRouter()
const error = ref('')

async function remove() {
  try {
    await removeFavorite(Number(props.id))
    router.push('/megstami')
  } catch (e) {
    if (!isLoggedIn.value) router.push('/prisijungimas')
    else error.value = (e as Error).message
  }
}
</script>

<template>
  <PageTitle title="Patvirtinimo langas" />
  <SideLayout heading="Pašalinti iš mėgstamų?" :slogan="['Jūsų sąrašas.', 'Jūsų pasirinkimas.']">
    <p class="text-muted">Ar tikrai norite pašalinti filmą „{{ findMovie(props.id)?.title }}“ iš mėgstamų filmų sąrašo?</p>
    <p class="mt-6 text-sm text-muted">Šį filmą vėliau galėsite pridėti iš naujo.</p>
    <div class="mt-8 flex flex-wrap gap-3">
      <button class="btn btn-primary" @click="remove">Taip, pašalinti</button>
      <RouterLink to="/megstami" class="btn">Atšaukti</RouterLink>
    </div>
    <p v-if="error" class="mt-4 font-semibold text-red-700" role="alert">{{ error }}</p>
    <template #note>Tvarkykite mėgstamus filmus vienoje vietoje.</template>
  </SideLayout>
</template>


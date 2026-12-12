<script setup lang="ts">
import { useRouter } from 'vue-router'
import AdminTitle from '../../components/AdminTitle.vue'
import MovieForm from '../../components/MovieForm.vue'

const router = useRouter()
function save(form: unknown) {
  console.log('Atnaujintas filmas (demo):', form)
  router.push('/administravimas')
}
</script>

<template>
  <AdminTitle title="Filmo redagavimo forma" />
  <MovieForm
    submit-label="Išsaugoti pakeitimus"
    name-placeholder="Filmo pavadinimas"
    @submit="save"
    @cancel="router.back()"
  />
</template>

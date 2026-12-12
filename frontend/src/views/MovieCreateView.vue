<script setup lang="ts">
import { useRouter } from 'vue-router'
import AdminTitle from '../../components/AdminTitle.vue'
import MovieForm from '../../components/MovieForm.vue'

const router = useRouter()
function save(form: unknown) {
  console.log('Naujas filmas (demo):', form)
  router.push('/administravimas')
}
</script>

<template>
  <AdminTitle title="Filmo pridėjimo forma" />
  <MovieForm
    submit-label="Pridėti filmą"
    name-placeholder="Įveskite filmo pavadinimą"
    @submit="save"
    @cancel="router.back()"
  />
</template>
